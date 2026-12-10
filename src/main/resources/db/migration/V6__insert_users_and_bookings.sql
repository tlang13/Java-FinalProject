-- Demo accounts: Passwords are BCrypt hashes; the plain-text logins go in the README only.
INSERT INTO app_user (full_name, email, password_hash, role)
VALUES ('Site Admin',  'site.admin@college.ca',  '$2a$10$KTSWDG6vFSKHkDSgqY9WgOpyXy2PE5qE8lWNvssqoFZ374sl7pL8C', 'ADMIN'),
       ('Emma Clarke', 'emma.clarke@college.ca', '$2a$10$wt1gG/ocVjbSuZ8dgDii9.e./tEmksmmU69F3CVg0ah0Lg5RvrWDC', 'STUDENT'),
       ('Liam Chen',   'liam.chen@college.ca',   '$2a$10$wt1gG/ocVjbSuZ8dgDii9.e./tEmksmmU69F3CVg0ah0Lg5RvrWDC', 'STUDENT');

-- Two-seat upcoming workshop: both students book it below, so it is the "full" workshop
INSERT INTO workshop (title, category, presenter, duration_minutes, capacity, start_time)
VALUES ('Resume Writing Essentials', 'Career', 'James Wilson', 60, 2, '2027-03-18 10:00:00');

-- Past workshop with a booking AND free seats (start time blocks booking and cancelling)
INSERT INTO booking (student_id, workshop_id, booked_at)
SELECT u.id, w.id, '2026-10-20 14:15:00'
FROM app_user u, workshop w
WHERE u.email = 'emma.clarke@college.ca' AND w.title = 'Master Java Techniques';

-- Upcoming workshop with a free seat
INSERT INTO booking (student_id, workshop_id, booked_at)
SELECT u.id, w.id, '2026-11-14 14:22:00'
FROM app_user u, workshop w
WHERE u.email = 'emma.clarke@college.ca' AND w.title = 'Using Discord for Communication';

-- Full upcoming workshop: 2 seats, 2 bookings
INSERT INTO booking (student_id, workshop_id, booked_at)
SELECT u.id, w.id, '2026-11-02 10:14:00'
FROM app_user u, workshop w
WHERE u.email = 'liam.chen@college.ca' AND w.title = 'Resume Writing Essentials';

INSERT INTO booking (student_id, workshop_id, booked_at)
SELECT u.id, w.id, '2026-11-14 14:22:00'
FROM app_user u, workshop w
WHERE u.email = 'emma.clarke@college.ca' AND w.title = 'Resume Writing Essentials';