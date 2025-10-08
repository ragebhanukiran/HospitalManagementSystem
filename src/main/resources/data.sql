-- Clear old data and reset IDs
TRUNCATE TABLE patient RESTART IDENTITY CASCADE;
TRUNCATE TABLE doctor RESTART IDENTITY CASCADE;
TRUNCATE TABLE appointment RESTART IDENTITY CASCADE;

-- Insert your patients
INSERT INTO patient (name, birth_date, email, gender, blood_group)
VALUES
('Alice Smith', '1985-04-12', 'alice.s@example.com', 'Female', 'O_POSITIVE'),
('Bob Johnson', '1992-11-20', 'bobj@example.com', 'Male', 'A_POSITIVE'),
('Charlie Brown', '1978-07-05', 'charlie.b@example.com', 'Male', 'B_POSITIVE'),
('Diana Prince', '1995-02-28', 'diana.p@example.com', 'Female', 'AB_POSITIVE'),
('Edward Norton', '1989-09-15', 'edward.n@example.com', 'Male', 'O_NEGATIVE');

-- Insert your doctors
INSERT INTO doctor (name, specialization, email) VALUES
('Dr. Arjun Reddy', 'Cardiology', 'arjun.reddy@hospital.com'),
('Dr. Meera Sharma', 'Neurology', 'meera.sharma@hospital.com'),
('Dr. Kiran Rao', 'Orthopedics', 'kiran.rao@hospital.com');

-- Insert your appointments
INSERT INTO appointment (appointment_time, reason, patient_id, doctor_id) VALUES
('2025-10-01 09:00:00', 'General Checkup', 1, 1),
('2025-10-02 10:30:00', 'Follow-up', 2, 2),
('2025-10-03 11:15:00', 'Consultation', 3, 3),
('2025-10-04 14:00:00', 'Routine Exam', 1, 2),
('2025-10-05 15:45:00', 'Specialist Visit', 4, 1);
