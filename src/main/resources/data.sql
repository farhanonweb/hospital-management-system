INSERT INTO patient (name, gender, birth_date, email, blood_group)
VALUES
('MS Dhoni', 'MALE', '1990-05-10', 'msdhoni.mahi@example.com', 'O_POSITIVE'),
('Virat Kohli', 'MALE', '1988-11-05', 'virat.kohli@example.com', 'A_POSITIVE'),
('Rohit Sharma', 'MALE', '1987-04-30', 'rohit.sharma@example.com', 'B_POSITIVE'),
('Hardik Pandya', 'MALE', '1993-10-11', 'hardik.pandya@example.com', 'AB_POSITIVE'),
('KL Rahul', 'MALE', '1992-04-18', 'kl.rahul@example.com', 'O_NEGATIVE');


INSERT INTO doctor (name, specialization, email)
VALUES
    ('Dr. Rakesh Mehta', 'Cardiology', 'rakesh.mehta@example.com'),
    ('Dr. Sneha Kapoor', 'Dermatology', 'sneha.kapoor@example.com'),
    ('Dr. Arjun Nair', 'Orthopedics', 'arjun.nair@example.com')
ON CONFLICT (email) DO NOTHING;


INSERT INTO appointment (appointment_time, reason, doctor_id, patient_id)
VALUES
  ('2025-07-01 10:30:00', 'General Checkup', 1, 2),
  ('2025-07-02 11:00:00', 'Skin Rash', 2, 2),
  ('2025-07-03 09:45:00', 'Knee Pain', 3, 3),
  ('2025-07-04 14:00:00', 'Follow-up Visit', 1, 1),
  ('2025-07-05 16:15:00', 'Consultation', 1, 4),
  ('2025-07-06 08:30:00', 'Allergy Treatment', 2, 5);
