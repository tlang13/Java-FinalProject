ALTER TABLE workshop ADD COLUMN start_time DATETIME NULL;

UPDATE workshop SET start_time = '2026-10-05 10:00:00' WHERE title = 'Essential GitHub';
UPDATE workshop SET start_time = '2027-03-09 10:00:00' WHERE title = 'Using Discord for Communication';
UPDATE workshop SET start_time = '2027-03-23 13:00:00' WHERE title = 'Web Development Team Tools';
UPDATE workshop SET start_time = '2027-03-25 10:30:00' WHERE title = 'AI for Teams';
UPDATE workshop SET start_time = '2027-04-13 15:00:00' WHERE title = 'Tools for Teams';
UPDATE workshop SET start_time = '2026-11-02 13:00:00' WHERE title = 'Master Java Techniques';
UPDATE workshop SET start_time = '2027-03-16 14:00:00' WHERE title = 'Python for Master Programmers';
UPDATE workshop SET start_time = '2027-04-06 09:00:00' WHERE title = 'Database Design for Dummies';
UPDATE workshop SET start_time = '2027-03-11 09:30:00' WHERE title = 'Self-Care for Busy Professionals';

ALTER TABLE workshop MODIFY COLUMN start_time DATETIME NOT NULL;