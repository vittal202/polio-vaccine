-- Field Workers
INSERT INTO field_workers (worker_id, full_name, phone, assigned_area, district, status, avatar_initials) VALUES
('FW-1001', 'Aisha Khan', '9876543210', 'Village Alpha', 'Central', 'ACTIVE', 'AK'),
('FW-1002', 'Rahul Sharma', '9876543211', 'Village Beta', 'North', 'ACTIVE', 'RS'),
('FW-1003', 'Priya Patel', '9876543212', 'Village Gamma', 'South', 'ACTIVE', 'PP');

-- Children
INSERT INTO children (child_id, full_name, date_of_birth, gender, parent_name, parent_phone, village, district, state, doses_received, last_vaccine_date, field_worker_id, status, created_date) VALUES
('CHD-0001', 'Aryan Singh', '2023-01-15', 'MALE', 'Vikram Singh', '9876543220', 'Village Alpha', 'Central', 'StateA', 2, '2023-11-10', 1, 'VACCINATED', '2023-01-20'),
('CHD-0002', 'Sara Ali', '2022-05-20', 'FEMALE', 'Ahmed Ali', '9876543221', 'Village Beta', 'North', 'StateA', 1, '2022-12-05', 2, 'PENDING', '2022-05-25'),
('CHD-0003', 'Kiran Das', '2024-02-10', 'MALE', 'Ramesh Das', '9876543222', 'Village Gamma', 'South', 'StateA', 0, NULL, 3, 'MISSED', '2024-02-15'),
('CHD-0004', 'Neha Gupta', '2023-08-30', 'FEMALE', 'Suresh Gupta', '9876543223', 'Village Alpha', 'Central', 'StateA', 3, '2024-01-15', 1, 'VACCINATED', '2023-09-05'),
('CHD-0005', 'Rohan Kumar', '2024-01-05', 'MALE', 'Rajesh Kumar', '9876543224', 'Village Beta', 'North', 'StateA', 0, NULL, 2, 'PENDING', '2024-01-10');

-- Vaccination Drives
INSERT INTO vaccination_drives (drive_name, drive_date, location, district, village, assigned_worker_id, target_children, vaccinated_count, status) VALUES
('Polio Ravivar Jan 2024', '2024-01-14', 'Primary Health Center', 'Central', 'Village Alpha', 1, 50, 48, 'COMPLETED'),
('Upcoming Drive Aug 2026', '2026-08-25', 'Community Hall', 'North', 'Village Beta', 2, 40, 0, 'SCHEDULED'),
('Special Mop-up Round', '2026-09-10', 'Panchayat Bhavan', 'South', 'Village Gamma', 3, 20, 0, 'SCHEDULED');

-- Vaccination Records
INSERT INTO vaccination_records (child_id, dose_number, vaccination_date, batch_number, administered_by, location, status, vaccine_type) VALUES
(1, 1, '2023-05-15', 'B-101', 1, 'Primary Health Center', 'COMPLETED', 'OPV'),
(1, 2, '2023-11-10', 'B-105', 1, 'Primary Health Center', 'COMPLETED', 'OPV'),
(2, 1, '2022-12-05', 'B-098', 2, 'Community Hall', 'COMPLETED', 'OPV'),
(4, 1, '2023-10-15', 'B-103', 1, 'Primary Health Center', 'COMPLETED', 'OPV'),
(4, 2, '2023-12-15', 'B-108', 1, 'Primary Health Center', 'COMPLETED', 'OPV'),
(4, 3, '2024-01-15', 'B-112', 1, 'Primary Health Center', 'COMPLETED', 'OPV');
