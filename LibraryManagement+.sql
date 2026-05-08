create database LibraryManagement charset utf8mb4 collate utf8mb4_general_ci;
use LibraryManagement;
create table books(
	id int not null primary key  auto_increment,
    title varchar(255) not null,
    author varchar(100) not null,
    ISBN varchar(13) unique not null,
    category varchar(100),
    quantity int not null check(quantity >= 0) 
);
create table book_copies(     
	id int primary key not null auto_increment,
    book_id int not null,
    copy_number int not null, 
    status enum("available", "borrowed", "lost","damaged") default "available" not null,
    is_active boolean default true not null,
    foreign key (book_id) references books(id) on delete cascade
);

create table users(
	id int primary key not null auto_increment,
    fullname varchar(255) not null,
    email varchar(255) unique not null,
    password_hash varchar(255)  not null,
    user_role enum("admin","borrower") default 'borrower' not null
);
create table borrow (
	id int primary key not null auto_increment,
    copy_id int not null,
    user_id int not null,
    borrow_date datetime default current_timestamp not null,
    return_date datetime default null ,
    foreign key (copy_id) references book_copies(id) on delete cascade,
    foreign key (user_id) references users(id) on delete cascade
);
create table borrow_fees(
	id int primary key not null auto_increment,
    borrow_id int not null,
    user_id int not null,
    amount decimal(5,2) not null,
    paid boolean default false not null,
    created_at datetime default current_timestamp not null,
    paid_at datetime default null,
    foreign key (borrow_id) references borrow(id) on delete cascade,
    foreign key (user_id) references users(id) on delete cascade
);

create table penalty_fees(
	id int primary key not null auto_increment,
    borrow_id int not null,
    user_id int not null,
    fee_type enum('late','lost','damaged') not null,
    amount decimal(10,2) not null,
    paid boolean default false not null,
    created_at datetime default current_timestamp not null,
    paid_at datetime default null,
    foreign key (borrow_id) references borrow(id) on delete cascade,
    foreign key (user_id) references users(id) on delete cascade
);
------------------------------------------------------------
alter table borrow 
add column expected_return_date datetime 
generated always as (date_add(borrow_date, interval 15 day))
stored;
------------------------------------------------------------
create index idx_copy_id_borrow on borrow(copy_id);
create index idx_user_id_borrow on borrow(user_id);
create index idx_book_id_book_copies on book_copies(book_id);
create index idx_borrow_id_pfees on penalty_fees (borrow_id);
create index idx_user_id_pfees on penalty_fees (user_id); 
create index idx_borrow_id_bfees on borrow_fees (borrow_id);
create index idx_user_id_bfees on borrow_fees (user_id);
-------------------------------------------------------------
delimiter //
create trigger trg_before_insert_book_copies 
before insert on book_copies
for each row 
begin
	declare available_quantity int;
    declare current_copies int;
    
	select quantity
    into available_quantity 
    from books 
    where id = new.book_id;
    
    if available_quantity is null then
		signal sqlstate '45000' set message_text = 'Book does not exist .';
    end if;
    
    select count(*) 
    into current_copies
    from book_copies
    where book_id = new.book_id;
    
    if available_quantity > 0 and  current_copies >= available_quantity then 
		signal sqlstate '45000' set message_text = 'Cannot add more copies. Quantity limit reached.';
    end if;    
end //
delimiter ;

-- drop trigger trg_before_insert_borrow;

delimiter //
create trigger trg_before_insert_borrow
before insert on borrow
for each row 
begin
	declare active_copy boolean;
    declare available_copy varchar(10);
    declare unpaid_borrow_fees int;
    declare unpaid_penalty_fees int;
	
    select is_active , status
    into active_copy, available_copy
    from book_copies
    where id = new.copy_id;
    
    if active_copy is null then
		signal sqlstate '45000' set message_text = 'This copy is non-existent !';
	end if;
    
    if active_copy is false then
		signal sqlstate '45000' set message_text = 'this copy is not active .';
	end if;

    if available_copy != 'AVAILABLE' then
		signal sqlstate '45000' set message_text = 'This copy is not available .';
	end if;
    
    select count(*)
    into unpaid_borrow_fees
    from borrow_fees   
    where user_id = new.user_id 
    and paid is false;
    
    if unpaid_borrow_fees > 0 then
		signal sqlstate '45000' set message_text = 'You have unpaid borrow fees. Pay them before borrowing again.';
	end if;
    
    select count(*)
    into unpaid_penalty_fees
    from penalty_fees 
    where user_id = new.user_id
    and paid is false;
    
    if unpaid_penalty_fees > 0 then
		signal sqlstate '45000' set message_text = 'You have unpaid penalty fees. Pay them before borrowing again.';
	end if;
    
    
end //
delimiter ;

-- drop trigger trg_after_insert_borrow;

delimiter //
create trigger trg_after_insert_borrow
after insert on borrow
for each row 
begin
	declare borrow_fee decimal(5,2) default 25.00;
    
    insert into borrow_fees(borrow_id, user_id, amount, paid, paid_at)
    values(new.id, new.user_id, borrow_fee, false, null);
    
    update book_copies
    set status = 'BORROWED'
    where id = new.copy_id;
end //
delimiter ;

-- drop trigger trg1_after_update_borrow_return;

delimiter //
create trigger trg1_after_update_borrow_return
after update on borrow
for each row
begin
	declare copy_status varchar(10);
    declare v_book_id int;
    declare new_copy_number int;
    
    if old.return_date is null and new.return_date is not null then
		select status , book_id
        into copy_status, v_book_id
        from book_copies
        where id = new.copy_id;
        
        if copy_status is null then
			signal sqlstate '45000' set message_text = 'Book copy not found during return handling.';
        end if;
        
        if copy_status = 'LOST' or copy_status = 'DAMAGED' then
			update book_copies 
            set is_active = false
            where id = new.copy_id;
            
			if copy_status = 'LOST'then 
				insert into penalty_fees (borrow_id, user_id,fee_type, amount, paid)
				values (new.id,new.user_id,'LOST', 200.00, false);
			elseif copy_status = 'DAMAGED' then
				insert into penalty_fees(borrow_id, user_id, fee_type, amount, paid) 
				values(new.id, new.user_id, 'DAMAGED', 100.00, false);
			end if;
            
            select coalesce(max(copy_number),0) + 1
            into new_copy_number
            from book_copies
            where book_id = v_book_id;
            
            insert into book_copies (book_id, copy_number, status, is_active)
            values(v_book_id, new_copy_number, 'AVAILABLE', true );
            
            update books
            set quantity = quantity + 1
            where id = v_book_id;
		else 
			update book_copies
            set status = 'AVAILABLE'
            where id = new.copy_id;
		end if;
        
	end if;
end //
delimiter ;

-- DROP TRIGGER TRG2_AFTER_UPDATE_BORROW_RETURN;
DROP TRIGGER IF EXISTS trg2_after_update_borrow_return;

DELIMITER //
CREATE TRIGGER trg2_after_update_borrow_return
AFTER UPDATE ON borrow
FOR EACH ROW
BEGIN
    DECLARE late_days INT;
    DECLARE late_fee DECIMAL(5,2) DEFAULT 5.00;
    DECLARE existing_fee_count INT;

    -- 1. Check if we have a valid return date now
    IF new.return_date IS NOT NULL THEN

        -- 2. Calculate days late
        SET late_days = DATEDIFF(new.return_date, new.expected_return_date);

        -- 3. If it is Late (positive value)
        IF late_days > 0 THEN
            
            -- SAFETY CHECK: Don't charge them twice for the same borrow!
            SELECT COUNT(*) INTO existing_fee_count 
            FROM penalty_fees 
            WHERE borrow_id = new.id AND fee_type = 'LATE';

            -- Only insert if no late fee exists yet
            IF existing_fee_count = 0 THEN
                INSERT INTO penalty_fees (borrow_id, user_id, fee_type, amount, paid)
                VALUES (new.id, new.user_id, 'LATE', late_days * late_fee, false);
            END IF;
            
        END IF;
    END IF;
END //
DELIMITER ;
-- --------------------------------------------------------------------------------------------
-- -------------------------INSERTS-------------------------------------------------

INSERT INTO books (title, author, ISBN, category, quantity) VALUES
('The Great Gatsby', 'F. Scott Fitzgerald', '9780743273565', 'Classic', 5),
('1984', 'George Orwell', '9780451524935', 'Dystopian', 8),
('To Kill a Mockingbird', 'Harper Lee', '9780060935467', 'Classic', 7);

select * from books;

-- ----------------------------------------------------------------------------------

INSERT INTO book_copies (book_id, copy_number, status, is_active) VALUES
(2, 10, "AVAILABLE", true );

select * from book_copies;

ALTER TABLE book_copies
MODIFY status ENUM('AVAILABLE','BORROWED','LOST','DAMAGED')
NOT NULL DEFAULT 'AVAILABLE';

SELECT DISTINCT status FROM book_copies;

-- DESCRIBE book_copies;
-- alter table book_copies
-- drop column active;

-- alter table book_copies
-- drop column copyNumber;



-- ------------------------------------------------------------------
INSERT INTO users(fullname, email, password_hash, user_role) VALUES 
("TestName", "testemail@gmail.com", "abcd123efj", "BORROWER");

select * from users;

-- DESCRIBE users;
-- alter table users
-- drop column password;

-- alter table users
-- drop column userRole;

ALTER TABLE users
MODIFY user_role ENUM('ADMIN','BORROWER')
NOT NULL DEFAULT 'BORROWER';

-- -------------------------------------------------------------------------

DESCRIBE penalty_fees;


ALTER TABLE penalty_fees
MODIFY fee_type ENUM('LATE','LOST','DAMAGED');


-- alter table penalty_fees
-- drop column feeType;

-- alter table penalty_fees
-- drop column createdAt;
 
-- alter table penalty_fees
-- drop column paidAt;

-- ---------------------------------------------------------------

DESCRIBE borrow;
DESCRIBE borrow_fees;

alter table borrow_fees
drop column createdAt;
 
alter table borrow_fees
drop column paidAt;

describe borrows;
drop table borrows;

describe penalty_fees;
select * from penalty_fees;
select * from borrow;
