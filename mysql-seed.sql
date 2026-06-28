-- ============================================================
-- PolioTrack — MySQL Seed Data
-- Run this in XAMPP phpMyAdmin AFTER the app has started once
-- (Hibernate creates the tables on first boot via ddl-auto=update)
-- ============================================================

USE poliotrack;

-- ── Field Workers ──────────────────────────────────────────
INSERT INTO field_workers (worker_id, full_name, phone, assigned_area, district, status, avatar_initials)
VALUES
  ('FW-1001', 'Aisha Khan',   '9876543210', 'Village Alpha', 'Central', 'ACTIVE', 'AK'),
  ('FW-1002', 'Rahul Sharma', '9876543211', 'Village Beta',  'North',   'ACTIVE', 'RS'),
  ('FW-1003', 'Priya Patel',  '9876543212', 'Village Gamma', 'South',   'ACTIVE', 'PP');

-- ── Children (5 original + 95 Karnataka Rural = 100 total) ─
INSERT INTO children
  (child_id, full_name, date_of_birth, gender, parent_name, parent_phone,
   village, district, state, doses_received, last_vaccine_date,
   field_worker_id, status, created_date)
VALUES
  -- Original 5
  ('CHD-0001', 'Aryan Singh',  '2023-01-15', 'MALE',   'Vikram Singh',  '9876543220', 'Village Alpha', 'Central', 'State A', 2, '2023-11-10', 1, 'VACCINATED', '2023-01-20'),
  ('CHD-0002', 'Sara Ali',     '2022-05-20', 'FEMALE', 'Ahmed Ali',     '9876543221', 'Village Beta',  'North',   'State A', 1, '2022-12-05', 2, 'PENDING',    '2022-05-25'),
  ('CHD-0003', 'Kiran Das',    '2024-02-10', 'MALE',   'Ramesh Das',    '9876543222', 'Village Gamma', 'South',   'State A', 0, NULL,         3, 'MISSED',     '2024-02-15'),
  ('CHD-0004', 'Neha Gupta',   '2023-08-30', 'FEMALE', 'Suresh Gupta',  '9876543223', 'Village Alpha', 'Central', 'State A', 3, '2024-01-15', 1, 'VACCINATED', '2023-09-05'),
  ('CHD-0005', 'Rohan Kumar',  '2024-01-05', 'MALE',   'Rajesh Kumar',  '9876543224', 'Village Beta',  'North',   'State A', 0, NULL,         2, 'PENDING',    '2024-01-10'),

  -- ── Nanjangud, Mysuru (10) ──────────────────────────────
  ('CHD-0006', 'Ravi Narayana',      '2023-03-10', 'MALE',   'Narayana Swamy',    '9845100001', 'Nanjangud', 'Mysuru',      'Karnataka', 2, '2024-02-10', 1, 'VACCINATED', '2023-03-15'),
  ('CHD-0007', 'Lakshmi Devi',       '2022-07-18', 'FEMALE', 'Siddappa Gowda',    '9845100002', 'Nanjangud', 'Mysuru',      'Karnataka', 3, '2024-05-20', 1, 'VACCINATED', '2022-07-20'),
  ('CHD-0008', 'Mahesh Boraiah',     '2024-01-22', 'MALE',   'Boraiah Nanjappa',  '9845100003', 'Nanjangud', 'Mysuru',      'Karnataka', 1, '2024-06-10', 1, 'VACCINATED', '2024-01-25'),
  ('CHD-0009', 'Kavitha Rangaiah',   '2023-09-05', 'FEMALE', 'Rangaiah Gowda',    '9845100004', 'Nanjangud', 'Mysuru',      'Karnataka', 0, NULL,         1, 'PENDING',    '2023-09-10'),
  ('CHD-0010', 'Ganesh Rudraiah',    '2022-11-14', 'MALE',   'Rudraiah Swamy',    '9845100005', 'Nanjangud', 'Mysuru',      'Karnataka', 0, NULL,         1, 'MISSED',     '2022-11-20'),
  ('CHD-0011', 'Sumitra Puttaswamy', '2023-06-01', 'FEMALE', 'Puttaswamy N',      '9845100006', 'Nanjangud', 'Mysuru',      'Karnataka', 2, '2024-01-15', 1, 'VACCINATED', '2023-06-05'),
  ('CHD-0012', 'Suresh Muniaiah',    '2024-03-20', 'MALE',   'Muniswamy Gowda',   '9845100007', 'Nanjangud', 'Mysuru',      'Karnataka', 1, '2024-07-05', 1, 'VACCINATED', '2024-03-22'),
  ('CHD-0013', 'Geetha Krishnappa',  '2022-12-30', 'FEMALE', 'Krishnappa Raju',   '9845100008', 'Nanjangud', 'Mysuru',      'Karnataka', 0, NULL,         1, 'MISSED',     '2023-01-02'),
  ('CHD-0014', 'Basavaraj Eranna',   '2023-05-17', 'MALE',   'Eranna Nayak',      '9845100009', 'Nanjangud', 'Mysuru',      'Karnataka', 2, '2024-03-12', 1, 'VACCINATED', '2023-05-20'),
  ('CHD-0015', 'Pushpa Lingappa',    '2024-05-08', 'FEMALE', 'Lingappa Gowda',    '9845100010', 'Nanjangud', 'Mysuru',      'Karnataka', 0, NULL,         1, 'PENDING',    '2024-05-10'),

  -- ── Hunsur, Mysuru (10) ─────────────────────────────────
  ('CHD-0016', 'Manjunath Swamy',    '2023-02-14', 'MALE',   'Sannaiah Gowda',    '9845200001', 'Hunsur',    'Mysuru',      'Karnataka', 3, '2024-06-18', 2, 'VACCINATED', '2023-02-16'),
  ('CHD-0017', 'Rekha Muniswamy',    '2022-08-22', 'FEMALE', 'Muniswamy Gowda',   '9845200002', 'Hunsur',    'Mysuru',      'Karnataka', 2, '2023-12-10', 2, 'VACCINATED', '2022-08-25'),
  ('CHD-0018', 'Shivakumar Nagaraj', '2024-02-02', 'MALE',   'Nagarajaiah T',     '9845200003', 'Hunsur',    'Mysuru',      'Karnataka', 0, NULL,         2, 'PENDING',    '2024-02-05'),
  ('CHD-0019', 'Anitha Ramaiah',     '2023-07-30', 'FEMALE', 'Ramaiah Nanjappa',  '9845200004', 'Hunsur',    'Mysuru',      'Karnataka', 1, '2024-01-22', 2, 'VACCINATED', '2023-08-01'),
  ('CHD-0020', 'Venkatesh Gowda',    '2022-10-11', 'MALE',   'Govindaiah Swamy',  '9845200005', 'Hunsur',    'Mysuru',      'Karnataka', 0, NULL,         2, 'MISSED',     '2022-10-15'),
  ('CHD-0021', 'Shantha Boraiah',    '2023-04-25', 'FEMALE', 'Boraiah Gowda',     '9845200006', 'Hunsur',    'Mysuru',      'Karnataka', 2, '2024-02-28', 2, 'VACCINATED', '2023-04-27'),
  ('CHD-0022', 'Lokesh Siddaiah',    '2024-01-10', 'MALE',   'Siddaiah Raju',     '9845200007', 'Hunsur',    'Mysuru',      'Karnataka', 1, '2024-05-30', 2, 'VACCINATED', '2024-01-12'),
  ('CHD-0023', 'Meena Thimmaiah',    '2023-11-03', 'FEMALE', 'Thimmaiah Gowda',   '9845200008', 'Hunsur',    'Mysuru',      'Karnataka', 0, NULL,         2, 'PENDING',    '2023-11-06'),
  ('CHD-0024', 'Prakash Yellappa',   '2022-09-19', 'MALE',   'Yellappa Nayak',    '9845200009', 'Hunsur',    'Mysuru',      'Karnataka', 0, NULL,         2, 'MISSED',     '2022-09-22'),
  ('CHD-0025', 'Usha Narasimha',     '2023-08-08', 'FEMALE', 'Narasimhaiah M',    '9845200010', 'Hunsur',    'Mysuru',      'Karnataka', 2, '2024-04-15', 2, 'VACCINATED', '2023-08-10'),

  -- ── Krishnarajapet, Mandya (10) ─────────────────────────
  ('CHD-0026', 'Rajkumar Channaiah', '2023-01-20', 'MALE',   'Channaiah Gowda',   '9845300001', 'Krishnarajapet', 'Mandya',  'Karnataka', 3, '2024-07-01', 3, 'VACCINATED', '2023-01-22'),
  ('CHD-0027', 'Vimala Byrappa',     '2022-06-14', 'FEMALE', 'Byrappa Swamy',     '9845300002', 'Krishnarajapet', 'Mandya',  'Karnataka', 1, '2023-10-05', 3, 'VACCINATED', '2022-06-16'),
  ('CHD-0028', 'Nagesh Hanumappa',   '2024-04-05', 'MALE',   'Hanumappa Raju',    '9845300003', 'Krishnarajapet', 'Mandya',  'Karnataka', 0, NULL,         3, 'PENDING',    '2024-04-08'),
  ('CHD-0029', 'Yashoda Mahadeva',   '2023-10-12', 'FEMALE', 'Mahadeva Gowda',    '9845300004', 'Krishnarajapet', 'Mandya',  'Karnataka', 1, '2024-03-20', 3, 'VACCINATED', '2023-10-15'),
  ('CHD-0030', 'Ashok Ningappa',     '2022-12-05', 'MALE',   'Ningappa Nayak',    '9845300005', 'Krishnarajapet', 'Mandya',  'Karnataka', 0, NULL,         3, 'MISSED',     '2022-12-08'),
  ('CHD-0031', 'Asha Mallappa',      '2023-05-28', 'FEMALE', 'Mallappa Gowda',    '9845300006', 'Krishnarajapet', 'Mandya',  'Karnataka', 2, '2024-05-10', 3, 'VACCINATED', '2023-05-30'),
  ('CHD-0032', 'Dayanand Ramappa',   '2024-02-18', 'MALE',   'Ramappa Swamy',     '9845300007', 'Krishnarajapet', 'Mandya',  'Karnataka', 1, '2024-06-25', 3, 'VACCINATED', '2024-02-20'),
  ('CHD-0033', 'Bhavani Govindappa', '2023-08-22', 'FEMALE', 'Govindappa Raju',   '9845300008', 'Krishnarajapet', 'Mandya',  'Karnataka', 0, NULL,         3, 'PENDING',    '2023-08-25'),
  ('CHD-0034', 'Girish Nagaraj',     '2022-11-01', 'MALE',   'Nagaraj Swamy',     '9845300009', 'Krishnarajapet', 'Mandya',  'Karnataka', 0, NULL,         3, 'MISSED',     '2022-11-04'),
  ('CHD-0035', 'Chandrika Puttaiah', '2023-03-17', 'FEMALE', 'Puttaiah Gowda',    '9845300010', 'Krishnarajapet', 'Mandya',  'Karnataka', 2, '2024-01-30', 3, 'VACCINATED', '2023-03-20'),

  -- ── Pandavapura, Mandya (10) ────────────────────────────
  ('CHD-0036', 'Harish Siddappa',    '2023-06-09', 'MALE',   'Siddappa Raju',     '9845400001', 'Pandavapura',   'Mandya',  'Karnataka', 2, '2024-04-22', 1, 'VACCINATED', '2023-06-12'),
  ('CHD-0037', 'Deepa Krishnappa',   '2022-09-25', 'FEMALE', 'Krishnappa Nayak',  '9845400002', 'Pandavapura',   'Mandya',  'Karnataka', 3, '2024-06-30', 1, 'VACCINATED', '2022-09-28'),
  ('CHD-0038', 'Jeevan Boraiah',     '2024-03-14', 'MALE',   'Boraiah Swamy',     '9845400003', 'Pandavapura',   'Mandya',  'Karnataka', 0, NULL,         1, 'PENDING',    '2024-03-16'),
  ('CHD-0039', 'Eswari Thimmaiah',   '2023-11-20', 'FEMALE', 'Thimmaiah Raju',    '9845400004', 'Pandavapura',   'Mandya',  'Karnataka', 1, '2024-04-05', 1, 'VACCINATED', '2023-11-22'),
  ('CHD-0040', 'Pavankumar Nanjunda','2022-07-07', 'MALE',   'Narasimhaiah G',    '9845400005', 'Pandavapura',   'Mandya',  'Karnataka', 0, NULL,         1, 'MISSED',     '2022-07-10'),
  ('CHD-0041', 'Parvathi Rangaiah',  '2023-04-03', 'FEMALE', 'Rangaiah Swamy',    '9845400006', 'Pandavapura',   'Mandya',  'Karnataka', 2, '2024-02-15', 1, 'VACCINATED', '2023-04-05'),
  ('CHD-0042', 'Channakeshava S',    '2024-01-28', 'MALE',   'Swamygowda M',      '9845400007', 'Pandavapura',   'Mandya',  'Karnataka', 1, '2024-07-10', 1, 'VACCINATED', '2024-01-30'),
  ('CHD-0043', 'Sharadha Eranna',    '2023-09-14', 'FEMALE', 'Eranna Nayak',      '9845400008', 'Pandavapura',   'Mandya',  'Karnataka', 0, NULL,         1, 'PENDING',    '2023-09-16'),
  ('CHD-0044', 'Veeresh Muniaiah',   '2022-10-30', 'MALE',   'Muniaiah Gowda',    '9845400009', 'Pandavapura',   'Mandya',  'Karnataka', 0, NULL,         1, 'MISSED',     '2022-11-02'),
  ('CHD-0045', 'Nirmala Lingappa',   '2023-07-22', 'FEMALE', 'Lingappa Raju',     '9845400010', 'Pandavapura',   'Mandya',  'Karnataka', 2, '2024-03-28', 1, 'VACCINATED', '2023-07-25'),

  -- ── Lingsugur, Raichur (10) ─────────────────────────────
  ('CHD-0046', 'Srinivas Erappa',    '2023-02-06', 'MALE',   'Erappa Nayak',      '9845500001', 'Lingsugur',     'Raichur', 'Karnataka', 2, '2024-01-18', 2, 'VACCINATED', '2023-02-08'),
  ('CHD-0047', 'Kalpana Shivappa',   '2022-08-10', 'FEMALE', 'Shivappa Reddy',    '9845500002', 'Lingsugur',     'Raichur', 'Karnataka', 1, '2023-11-22', 2, 'VACCINATED', '2022-08-12'),
  ('CHD-0048', 'Mallesh Ramappa',    '2024-05-01', 'MALE',   'Ramappa Nayak',     '9845500003', 'Lingsugur',     'Raichur', 'Karnataka', 0, NULL,         2, 'PENDING',    '2024-05-04'),
  ('CHD-0049', 'Sangeetha Basappa',  '2023-10-18', 'FEMALE', 'Basappa Raju',      '9845500004', 'Lingsugur',     'Raichur', 'Karnataka', 1, '2024-04-08', 2, 'VACCINATED', '2023-10-20'),
  ('CHD-0050', 'Rangaswamy Dundappa','2022-12-22', 'MALE',   'Dundappa Nayak',    '9845500005', 'Lingsugur',     'Raichur', 'Karnataka', 0, NULL,         2, 'MISSED',     '2022-12-25'),
  ('CHD-0051', 'Vijayalakshmi K',    '2023-05-15', 'FEMALE', 'Kalappa Reddy',     '9845500006', 'Lingsugur',     'Raichur', 'Karnataka', 2, '2024-05-02', 2, 'VACCINATED', '2023-05-18'),
  ('CHD-0052', 'Ningappa Siddappa',  '2024-02-25', 'MALE',   'Siddappa Nayak',    '9845500007', 'Lingsugur',     'Raichur', 'Karnataka', 1, '2024-06-14', 2, 'VACCINATED', '2024-02-28'),
  ('CHD-0053', 'Bharathi Eranna',    '2023-08-30', 'FEMALE', 'Eranna Raju',       '9845500008', 'Lingsugur',     'Raichur', 'Karnataka', 0, NULL,         2, 'PENDING',    '2023-09-02'),
  ('CHD-0054', 'Siddappa Govindappa','2022-11-07', 'MALE',   'Govindappa Swamy',  '9845500009', 'Lingsugur',     'Raichur', 'Karnataka', 0, NULL,         2, 'MISSED',     '2022-11-10'),
  ('CHD-0055', 'Geethanjali Ramaiah','2023-04-12', 'FEMALE', 'Ramaiah Nayak',     '9845500010', 'Lingsugur',     'Raichur', 'Karnataka', 3, '2024-07-05', 2, 'VACCINATED', '2023-04-14'),

  -- ── Manvi, Raichur (10) ─────────────────────────────────
  ('CHD-0056', 'Nagaraj Basavaraj',  '2023-01-28', 'MALE',   'Basavaraj Nayak',   '9845600001', 'Manvi',         'Raichur', 'Karnataka', 2, '2024-01-05', 3, 'VACCINATED', '2023-01-30'),
  ('CHD-0057', 'Renuka Erappa',      '2022-06-20', 'FEMALE', 'Erappa Reddy',      '9845600002', 'Manvi',         'Raichur', 'Karnataka', 3, '2024-05-15', 3, 'VACCINATED', '2022-06-22'),
  ('CHD-0058', 'Hanumesh Mallappa',  '2024-04-12', 'MALE',   'Mallappa Swamy',    '9845600003', 'Manvi',         'Raichur', 'Karnataka', 0, NULL,         3, 'PENDING',    '2024-04-15'),
  ('CHD-0059', 'Shakunthala Ningappa','2023-10-05','FEMALE', 'Ningappa Nayak',    '9845600004', 'Manvi',         'Raichur', 'Karnataka', 1, '2024-03-14', 3, 'VACCINATED', '2023-10-08'),
  ('CHD-0060', 'Somesh Ramaiah',     '2022-12-14', 'MALE',   'Ramaiah Reddy',     '9845600005', 'Manvi',         'Raichur', 'Karnataka', 0, NULL,         3, 'MISSED',     '2022-12-17'),
  ('CHD-0061', 'Padmavathi Siddappa','2023-06-18', 'FEMALE', 'Siddappa Gowda',    '9845600006', 'Manvi',         'Raichur', 'Karnataka', 2, '2024-04-30', 3, 'VACCINATED', '2023-06-20'),
  ('CHD-0062', 'Gireesh Kalappa',    '2024-01-15', 'MALE',   'Kalappa Nayak',     '9845600007', 'Manvi',         'Raichur', 'Karnataka', 1, '2024-05-22', 3, 'VACCINATED', '2024-01-18'),
  ('CHD-0063', 'Savithri Basappa',   '2023-09-02', 'FEMALE', 'Basappa Raju',      '9845600008', 'Manvi',         'Raichur', 'Karnataka', 0, NULL,         3, 'PENDING',    '2023-09-05'),
  ('CHD-0064', 'Thippeswamy Ramappa','2022-10-22', 'MALE',   'Ramappa Nayak',     '9845600009', 'Manvi',         'Raichur', 'Karnataka', 0, NULL,         3, 'MISSED',     '2022-10-25'),
  ('CHD-0065', 'Nalini Govindappa',  '2023-07-14', 'FEMALE', 'Govindappa Reddy',  '9845600010', 'Manvi',         'Raichur', 'Karnataka', 2, '2024-03-10', 3, 'VACCINATED', '2023-07-16'),

  -- ── Sedam, Kalaburagi (5) ───────────────────────────────
  ('CHD-0066', 'Basappa Eranna',     '2023-03-08', 'MALE',   'Eranna Nayak',      '9845700001', 'Sedam',         'Kalaburagi','Karnataka',2, '2024-02-20', 1, 'VACCINATED', '2023-03-10'),
  ('CHD-0067', 'Hemavathi Siddaiah', '2022-07-28', 'FEMALE', 'Siddaiah Gowda',    '9845700002', 'Sedam',         'Kalaburagi','Karnataka',0, NULL,         1, 'MISSED',     '2022-07-30'),
  ('CHD-0068', 'Dundappa Shivappa',  '2024-03-22', 'MALE',   'Shivappa Reddy',    '9845700003', 'Sedam',         'Kalaburagi','Karnataka',0, NULL,         1, 'PENDING',    '2024-03-25'),
  ('CHD-0069', 'Rathnamma Lingappa', '2023-11-10', 'FEMALE', 'Lingappa Nayak',    '9845700004', 'Sedam',         'Kalaburagi','Karnataka',1, '2024-04-18', 1, 'VACCINATED', '2023-11-12'),
  ('CHD-0070', 'Chennakeshava Muni', '2022-09-05', 'MALE',   'Muniswamy Raju',    '9845700005', 'Sedam',         'Kalaburagi','Karnataka',0, NULL,         1, 'MISSED',     '2022-09-08'),

  -- ── Koppal Town, Koppal (10) ────────────────────────────
  ('CHD-0071', 'Veerabhadra Nayak',  '2023-02-20', 'MALE',   'Nagaraj Nayak',     '9845800001', 'Koppal Town',   'Koppal',  'Karnataka', 3, '2024-07-15', 2, 'VACCINATED', '2023-02-22'),
  ('CHD-0072', 'Soubhagya Eranna',   '2022-08-14', 'FEMALE', 'Eranna Reddy',      '9845800002', 'Koppal Town',   'Koppal',  'Karnataka', 2, '2024-01-28', 2, 'VACCINATED', '2022-08-16'),
  ('CHD-0073', 'Madan Basavaraj',    '2024-05-10', 'MALE',   'Basavaraj Swamy',   '9845800003', 'Koppal Town',   'Koppal',  'Karnataka', 0, NULL,         2, 'PENDING',    '2024-05-12'),
  ('CHD-0074', 'Kamala Ningappa',    '2023-10-25', 'FEMALE', 'Ningappa Nayak',    '9845800004', 'Koppal Town',   'Koppal',  'Karnataka', 1, '2024-04-22', 2, 'VACCINATED', '2023-10-28'),
  ('CHD-0075', 'Prasad Siddappa',    '2022-12-08', 'MALE',   'Siddappa Raju',     '9845800005', 'Koppal Town',   'Koppal',  'Karnataka', 0, NULL,         2, 'MISSED',     '2022-12-10'),
  ('CHD-0076', 'Savitha Kalappa',    '2023-05-22', 'FEMALE', 'Kalappa Nayak',     '9845800006', 'Koppal Town',   'Koppal',  'Karnataka', 2, '2024-05-18', 2, 'VACCINATED', '2023-05-24'),
  ('CHD-0077', 'Umesh Govindappa',   '2024-02-08', 'MALE',   'Govindappa Swamy',  '9845800007', 'Koppal Town',   'Koppal',  'Karnataka', 1, '2024-06-30', 2, 'VACCINATED', '2024-02-10'),
  ('CHD-0078', 'Devaki Ramaiah',     '2023-08-16', 'FEMALE', 'Ramaiah Nayak',     '9845800008', 'Koppal Town',   'Koppal',  'Karnataka', 0, NULL,         2, 'PENDING',    '2023-08-18'),
  ('CHD-0079', 'Devraj Mallappa',    '2022-11-18', 'MALE',   'Mallappa Reddy',    '9845800009', 'Koppal Town',   'Koppal',  'Karnataka', 0, NULL,         2, 'MISSED',     '2022-11-20'),
  ('CHD-0080', 'Radha Boraiah',      '2023-07-06', 'FEMALE', 'Boraiah Gowda',     '9845800010', 'Koppal Town',   'Koppal',  'Karnataka', 2, '2024-03-22', 2, 'VACCINATED', '2023-07-08'),

  -- ── Gangavathi, Koppal (10) ─────────────────────────────
  ('CHD-0081', 'Narasimha Erappa',   '2023-01-14', 'MALE',   'Erappa Nayak',      '9845900001', 'Gangavathi',    'Koppal',  'Karnataka', 2, '2024-01-12', 3, 'VACCINATED', '2023-01-16'),
  ('CHD-0082', 'Kousalya Shivappa',  '2022-07-02', 'FEMALE', 'Shivappa Raju',     '9845900002', 'Gangavathi',    'Koppal',  'Karnataka', 3, '2024-06-05', 3, 'VACCINATED', '2022-07-04'),
  ('CHD-0083', 'Shivaraj Ramappa',   '2024-04-20', 'MALE',   'Ramappa Nayak',     '9845900003', 'Gangavathi',    'Koppal',  'Karnataka', 0, NULL,         3, 'PENDING',    '2024-04-22'),
  ('CHD-0084', 'Ambika Ningappa',    '2023-10-08', 'FEMALE', 'Ningappa Swamy',    '9845900004', 'Gangavathi',    'Koppal',  'Karnataka', 1, '2024-03-30', 3, 'VACCINATED', '2023-10-10'),
  ('CHD-0085', 'Raju Basappa',       '2022-12-18', 'MALE',   'Basappa Nayak',     '9845900005', 'Gangavathi',    'Koppal',  'Karnataka', 0, NULL,         3, 'MISSED',     '2022-12-20'),
  ('CHD-0086', 'Sulochana Siddappa', '2023-05-10', 'FEMALE', 'Siddappa Raju',     '9845900006', 'Gangavathi',    'Koppal',  'Karnataka', 2, '2024-04-12', 3, 'VACCINATED', '2023-05-12'),
  ('CHD-0087', 'Prashanth Kalappa',  '2024-01-22', 'MALE',   'Kalappa Gowda',     '9845900007', 'Gangavathi',    'Koppal',  'Karnataka', 1, '2024-05-08', 3, 'VACCINATED', '2024-01-24'),
  ('CHD-0088', 'Nagaveni Eranna',    '2023-09-18', 'FEMALE', 'Eranna Reddy',      '9845900008', 'Gangavathi',    'Koppal',  'Karnataka', 0, NULL,         3, 'PENDING',    '2023-09-20'),
  ('CHD-0089', 'Kumaraswamy Muni',   '2022-10-14', 'MALE',   'Muniaiah Nayak',    '9845900009', 'Gangavathi',    'Koppal',  'Karnataka', 0, NULL,         3, 'MISSED',     '2022-10-16'),
  ('CHD-0090', 'Thulasi Govindappa', '2023-07-28', 'FEMALE', 'Govindappa Raju',   '9845900010', 'Gangavathi',    'Koppal',  'Karnataka', 2, '2024-06-20', 3, 'VACCINATED', '2023-07-30'),

  -- ── Sira, Tumkur (10) ───────────────────────────────────
  ('CHD-0091', 'Somanath Lingappa',  '2023-03-02', 'MALE',   'Lingappa Nayak',    '9846000001', 'Sira',          'Tumkur',  'Karnataka', 3, '2024-07-08', 1, 'VACCINATED', '2023-03-04'),
  ('CHD-0092', 'Saraswathi Eranna',  '2022-09-12', 'FEMALE', 'Eranna Swamy',      '9846000002', 'Sira',          'Tumkur',  'Karnataka', 2, '2024-02-05', 1, 'VACCINATED', '2022-09-14'),
  ('CHD-0093', 'Manjappa Siddaiah',  '2024-03-30', 'MALE',   'Siddaiah Nayak',    '9846000003', 'Sira',          'Tumkur',  'Karnataka', 0, NULL,         1, 'PENDING',    '2024-04-01'),
  ('CHD-0094', 'Kalavathi Ramaiah',  '2023-11-14', 'FEMALE', 'Ramaiah Raju',      '9846000004', 'Sira',          'Tumkur',  'Karnataka', 1, '2024-04-25', 1, 'VACCINATED', '2023-11-16'),
  ('CHD-0095', 'Sudarshan Basappa',  '2022-07-20', 'MALE',   'Basappa Gowda',     '9846000005', 'Sira',          'Tumkur',  'Karnataka', 0, NULL,         1, 'MISSED',     '2022-07-22'),
  ('CHD-0096', 'Mamatha Boraiah',    '2023-06-06', 'FEMALE', 'Boraiah Nayak',     '9846000006', 'Sira',          'Tumkur',  'Karnataka', 2, '2024-05-28', 1, 'VACCINATED', '2023-06-08'),
  ('CHD-0097', 'Prasanna Ningappa',  '2024-02-14', 'MALE',   'Ningappa Swamy',    '9846000007', 'Sira',          'Tumkur',  'Karnataka', 1, '2024-06-18', 1, 'VACCINATED', '2024-02-16'),
  ('CHD-0098', 'Indira Govindappa',  '2023-08-24', 'FEMALE', 'Govindappa Nayak',  '9846000008', 'Sira',          'Tumkur',  'Karnataka', 0, NULL,         1, 'PENDING',    '2023-08-26'),
  ('CHD-0099', 'Divakar Mallappa',   '2022-11-26', 'MALE',   'Mallappa Swamy',    '9846000009', 'Sira',          'Tumkur',  'Karnataka', 0, NULL,         1, 'MISSED',     '2022-11-28'),
  ('CHD-0100', 'Jayalakshmi Siddappa','2023-07-18','FEMALE', 'Siddappa Raju',     '9846000010', 'Sira',          'Tumkur',  'Karnataka', 2, '2024-04-02', 1, 'VACCINATED', '2023-07-20');

-- ── Vaccination Drives ─────────────────────────────────────
INSERT INTO vaccination_drives
  (drive_name, drive_date, location, district, village,
   assigned_worker_id, target_children, vaccinated_count, status)
VALUES
  ('Polio Ravivar Jan 2024',  '2024-01-14', 'Primary Health Center', 'Central',    'Village Alpha', 1, 50, 48, 'COMPLETED'),
  ('Upcoming Drive Aug 2026', '2026-08-25', 'Community Hall',        'North',       'Village Beta',  2, 40,  0, 'SCHEDULED'),
  ('Special Mop-up Round',    '2026-09-10', 'Panchayat Bhavan',      'South',       'Village Gamma', 3, 20,  0, 'SCHEDULED'),
  ('Karnataka Pulse Polio Drive', '2026-07-20', 'PHC Nanjangud',     'Mysuru',      'Nanjangud',     1, 80,  0, 'SCHEDULED'),
  ('Raichur Rural Camp',      '2026-08-05', 'CHC Lingsugur',         'Raichur',     'Lingsugur',     2, 60,  0, 'SCHEDULED');

-- ── Vaccination Records ────────────────────────────────────
INSERT INTO vaccination_records
  (child_id, dose_number, vaccination_date, batch_number,
   administered_by, location, status, vaccine_type)
VALUES
  (1, 1, '2023-05-15', 'B-101', 1, 'Primary Health Center', 'COMPLETED', 'OPV'),
  (1, 2, '2023-11-10', 'B-105', 1, 'Primary Health Center', 'COMPLETED', 'OPV'),
  (2, 1, '2022-12-05', 'B-098', 2, 'Community Hall',        'COMPLETED', 'OPV'),
  (4, 1, '2023-10-15', 'B-103', 1, 'Primary Health Center', 'COMPLETED', 'OPV'),
  (4, 2, '2023-12-15', 'B-108', 1, 'Primary Health Center', 'COMPLETED', 'OPV'),
  (4, 3, '2024-01-15', 'B-112', 1, 'Primary Health Center', 'COMPLETED', 'OPV');
