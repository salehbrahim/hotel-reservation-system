USE HotelReservationDB;
GO

SET XACT_ABORT ON;

IF EXISTS (SELECT 1 FROM Guests)
   OR EXISTS (SELECT 1 FROM Rooms)
   OR EXISTS (SELECT 1 FROM Employees)
   OR EXISTS (SELECT 1 FROM Reservations)
BEGIN
    THROW 50001, 'Seed requires empty tables.', 1;
END;

BEGIN TRANSACTION;

-- Guests

INSERT INTO Guests (guest_id, name, phone, national_id)
VALUES
(1, 'Ahmed Ali', '0910000001', '100001'),
(2, 'Mohamed Salem', '0920000002', '100002'),
(3, 'Omar Khaled', '0910000003', '100003'),
(4, 'Ali Hassan', '0940000004', '100004'),
(5, 'Khaled Ibrahim', '0920000005', '100005'),
(6, 'Mahmoud Adam', '0910000006', '100006'),
(7, 'Fatima Ahmed', '0940000007', '100007'),
(8, 'Sara Mohamed', '0920000008', '100008'),
(9, 'Yousef Omar', '0910000009', '100009'),
(10, 'Abdullah Saleh', '0940000010', '100010');

-- Rooms

INSERT INTO Rooms (room_number, room_type, price_per_night, available)
VALUES
(101, 'Single', 100, 1),
(102, 'Single', 100, 1),
(103, 'Single', 120, 1),
(104, 'Single', 120, 1),
(201, 'Double', 150, 1),
(202, 'Double', 150, 1),
(203, 'Double', 180, 1),
(204, 'Double', 180, 1),
(301, 'Suite', 250, 1),
(302, 'Suite', 300, 1),
(303, 'Suite', 350, 0),
(304, 'Suite', 400, 0);

-- Employees

INSERT INTO Employees
(employee_id, name, phone, username, password_hash, role)
VALUES
(1, 'Ahmed Salem', '0911000001', 'admin', 'TEST_HASH_1', 'Admin'),
(2, 'Mohamed Ali', '0911000002', 'manager1', 'TEST_HASH_2', 'Manager'),
(3, 'Omar Hassan', '0911000003', 'reception1', 'TEST_HASH_3', 'Receptionist'),
(4, 'Sara Khaled', '0911000004', 'reception2', 'TEST_HASH_4', 'Receptionist'),
(5, 'Ali Ibrahim', '0911000005', 'reception3', 'TEST_HASH_5', 'Receptionist'),
(6, 'Yousef Salem', '0911000006', 'manager2', 'TEST_HASH_6', 'Manager');

-- Reservations

INSERT INTO Reservations
(reservation_id, guest_id, room_number, check_in_date, check_out_date, status)
VALUES
(1, 1, 101, '20261215', '20261220', 'Confirmed'),
(2, 2, 102, '20261216', '20261222', 'Confirmed'),
(3, 3, 201, '20261217', '20261225', 'Confirmed'),
(4, 4, 202, '20261218', '20261223', 'Cancelled'),
(5, 5, 301, '20261220', '20261227', 'Confirmed'),
(6, 6, 103, '20261221', '20261225', 'Confirmed'),
(7, 7, 203, '20261222', '20261228', 'Confirmed'),
(8, 8, 302, '20261223', '20261229', 'Cancelled'),
(9, 9, 101, '20261221', '20261226', 'Confirmed'),
(10, 10, 204, '20261225', '20261230', 'Confirmed');

COMMIT TRANSACTION;