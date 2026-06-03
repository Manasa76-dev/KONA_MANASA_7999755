
/*create database sukanya;
use sukanya;*/
CREATE TABLE Users (
         user_id INT PRIMARY KEY AUTO_INCREMENT,
         full_name VARCHAR(100) NOT NULL,
         email VARCHAR(100) UNIQUE NOT NULL,
         city VARCHAR(100) NOT NULL,
         registration_date DATE NOT NULL
       );
    /*
--> desc users;
--> INSERT INTO Users
(user_id, full_name, email, city, registration_date)
VALUES
(1, 'Alice Johnson', 'alice@example.com', 'New York', '2024-12-01'),
(2, 'Bob Smith', 'bob@example.com', 'Los Angeles', '2024-12-05'),
(3, 'Charlie Lee', 'charlie@example.com', 'Chicago', '2024-12-10'),
(4, 'Diana King', 'diana@example.com', 'New York', '2025-01-15'),
(5, 'Ethan Hunt', 'ethan@example.com', 'Los Angeles', '2025-02-01');
--> SELECT * FROM Users;


2. Events
------------------

--> CREATE TABLE Events (
    event_id INT PRIMARY KEY AUTO_INCREMENT,
    title VARCHAR(200) NOT NULL,
    description TEXT,
    city VARCHAR(100) NOT NULL,
    start_date DATETIME NOT NULL,
    end_date DATETIME NOT NULL,
    status ENUM('upcoming', 'completed', 'cancelled'),
    organizer_id INT,
    FOREIGN KEY (organizer_id) REFERENCES Users(user_id)
);
--> DESC Events;
--> SHOW CREATE TABLE Events;
-->  INSERT INTO Events
    -> (event_id, title, description, city, start_date, end_date, status, organizer_id)
    -> VALUES
    -> (
    ->     1,
    ->     'Tech Innovators Meetup',
    ->     'A meetup for tech enthusiasts.',
    ->     'New York',
    ->     '2025-06-10 10:00:00',
    ->     '2025-06-10 16:00:00',
    ->     'upcoming',
    ->     1
    -> ),
    -> (
    ->     2,
    ->     'AI & ML Conference',
    ->     'Conference on AI and ML advancements.',
    ->     'Chicago',
    ->     '2025-05-15 09:00:00',
    ->     '2025-05-15 17:00:00',
    ->     'completed',
    ->     3
    -> ),
    -> (
    ->     3,
    ->     'Frontend Development Bootcamp',
    ->     'Hands-on training on frontend tech.',
    ->     'Los Angeles',
    ->     '2025-07-01 10:00:00',
    ->     '2025-07-03 16:00:00',
    ->     'upcoming',
    ->     2
    -> );
--> SELECT * FROM Events;


3. Sessions
----------------------

--> CREATE TABLE Sessions (
    session_id INT PRIMARY KEY AUTO_INCREMENT,
    event_id INT,
    title VARCHAR(200) NOT NULL,
    speaker_name VARCHAR(100) NOT NULL,
    start_time DATETIME NOT NULL,
    end_time DATETIME NOT NULL,
    FOREIGN KEY (event_id) REFERENCES Events(event_id)
);
--> DESC Sessions;
-->  INSERT INTO Sessions
    -> (session_id, event_id, title, speaker_name, start_time, end_time)
    -> VALUES
    -> (
    ->     1,
    ->     1,
    ->     'Opening Keynote',
    ->     'Dr. Tech',
    ->     '2025-06-10 10:00:00',
    ->     '2025-06-10 11:00:00'
    -> ),
    -> (
    ->     2,
    ->     1,
    ->     'Future of Web Dev',
    ->     'Alice Johnson',
    ->     '2025-06-10 11:15:00',
    ->     '2025-06-10 12:30:00'
    -> ),
    -> (
    ->     3,
    ->     2,
    ->     'AI in Healthcare',
    ->     'Charlie Lee',
    ->     '2025-05-15 09:30:00',
    ->     '2025-05-15 11:00:00'
    -> ),
    -> (
    ->     4,
    ->     3,
    ->     'Intro to HTML5',
    ->     'Bob Smith',
    ->     '2025-07-01 10:00:00',
    ->     '2025-07-01 12:00:00'
    -> );
--> SELECT * FROM Sessions;


4. Registrations
--------------------------------

--> CREATE TABLE Registrations (
    registration_id INT PRIMARY KEY AUTO_INCREMENT,
    user_id INT,
    event_id INT,
    registration_date DATE NOT NULL,
    FOREIGN KEY (user_id) REFERENCES Users(user_id),
    FOREIGN KEY (event_id) REFERENCES Events(event_id)
);
--> DESC Registrations;
-->  INSERT INTO Registrations
    -> (registration_id, user_id, event_id, registration_date)
    -> VALUES
    -> (1, 1, 1, '2025-05-01'),
    -> (2, 2, 1, '2025-05-02'),
    -> (3, 3, 2, '2025-04-30'),
    -> (4, 4, 2, '2025-04-28'),
    -> (5, 5, 3, '2025-06-15');
--> SELECT * FROM Registrations;

5. Feedback
----------------------
--> CREATE TABLE Feedback (
    feedback_id INT PRIMARY KEY AUTO_INCREMENT,
    user_id INT,
    event_id INT,
    rating INT CHECK (rating BETWEEN 1 AND 5),
    comments TEXT,
    feedback_date DATE NOT NULL,
    FOREIGN KEY (user_id) REFERENCES Users(user_id),
    FOREIGN KEY (event_id) REFERENCES Events(event_id)
);
-->  INSERT INTO Feedback
    -> (feedback_id, user_id, event_id, rating, comments, feedback_date)
    -> VALUES
    -> (1, 3, 2, 4, 'Great insights!', '2025-05-16'),
    -> (2, 4, 2, 5, 'Very informative.', '2025-05-16'),
    -> (3, 2, 1, 3, 'Could be better.', '2025-06-11');
--> SELECT * FROM Feedback;

6. Resources
------------------------

--> CREATE TABLE Resources (
    ->     resource_id INT PRIMARY KEY AUTO_INCREMENT,
    ->     event_id INT,
    ->     resource_type ENUM('pdf', 'image', 'link'),
    ->     resource_url VARCHAR(255) NOT NULL,
    ->     uploaded_at DATETIME NOT NULL,
    ->     FOREIGN KEY (event_id) REFERENCES Events(event_id)
    -> );
-->  INSERT INTO Resources
    -> (resource_id, event_id, resource_type, resource_url, uploaded_at)
    -> VALUES
    -> (
    ->     1,
    ->     1,
    ->     'pdf',
    ->     'https://portal.com/resources/tech_meetup_agenda.pdf',
    ->     '2025-05-01 10:00:00'
    -> ),
    -> (
    ->     2,
    ->     2,
    ->     'image',
    ->     'https://portal.com/resources/ai_poster.jpg',
    ->     '2025-04-20 09:00:00'
    -> ),
    -> (
    ->     3,
    ->     3,
    ->     'link',
    ->     'https://portal.com/resources/html5_docs',
    ->     '2025-06-25 15:00:00'
    -> );
--> SELECT * FROM Resources; 



EXERCISES
--------------------

q1:
---
SELECT u.full_name, e.title, e.city, e.start_date
FROM Users u
JOIN Registrations r ON u.user_id = r.user_id
JOIN Events e ON r.event_id = e.event_id
WHERE e.status = 'upcoming'
AND u.city = e.city
ORDER BY e.start_date; 

q2:
---
SELECT e.event_id, e.title, AVG(f.rating) AS avg_rating,
       COUNT(f.feedback_id) AS feedback_count
FROM Events e
JOIN Feedback f ON e.event_id = f.event_id
GROUP BY e.event_id, e.title
HAVING COUNT(f.feedback_id) >= 10
ORDER BY avg_rating DESC;

q3:
---
SELECT *
FROM Users
WHERE user_id NOT IN (
    SELECT DISTINCT user_id
    FROM Registrations
    WHERE registration_date >= CURDATE() - INTERVAL 90 DAY
);

q4:
---
SELECT e.title,
       COUNT(s.session_id) AS session_count
FROM Events e
LEFT JOIN Sessions s
ON e.event_id = s.event_id
WHERE TIME(s.start_time) BETWEEN '10:00:00' AND '12:00:00'
GROUP BY e.event_id, e.title;

q5:
---
SELECT u.city,
       COUNT(DISTINCT r.user_id) AS registrations
FROM Users u
JOIN Registrations r
ON u.user_id = r.user_id
GROUP BY u.city
ORDER BY registrations DESC
LIMIT 5;

q6:
---
SELECT e.title,
       COUNT(r.resource_id) AS total_resources
FROM Events e
LEFT JOIN Resources r
ON e.event_id = r.event_id
GROUP BY e.event_id, e.title;

q7:
---
SELECT u.full_name,
       e.title,
       f.rating,
       f.comments
FROM Feedback f
JOIN Users u ON f.user_id = u.user_id
JOIN Events e ON f.event_id = e.event_id
WHERE f.rating < 3;

q8:
---
SELECT e.title,
       COUNT(s.session_id) AS total_sessions
FROM Events e
LEFT JOIN Sessions s
ON e.event_id = s.event_id
WHERE e.status = 'upcoming'
GROUP BY e.event_id, e.title;

q9:
----
SELECT u.full_name,
       e.status,
       COUNT(*) AS event_count
FROM Users u
JOIN Events e
ON u.user_id = e.organizer_id
GROUP BY u.full_name, e.status;

q10:
----
SELECT e.title
FROM Events e
JOIN Registrations r
ON e.event_id = r.event_id
LEFT JOIN Feedback f
ON e.event_id = f.event_id
WHERE f.feedback_id IS NULL
GROUP BY e.event_id, e.title;

q11:
----
SELECT registration_date,
       COUNT(*) AS new_users
FROM Users
WHERE registration_date >= CURDATE() - INTERVAL 7 DAY
GROUP BY registration_date;

q12:
----
SELECT e.title,
       COUNT(s.session_id) AS session_count
FROM Events e
JOIN Sessions s
ON e.event_id = s.event_id
GROUP BY e.event_id, e.title
HAVING COUNT(s.session_id) = (
    SELECT MAX(session_total)
    FROM (
        SELECT COUNT(*) AS session_total
        FROM Sessions
        GROUP BY event_id
    ) t
);

q13:
----
SELECT e.city,
       AVG(f.rating) AS avg_rating
FROM Events e
JOIN Feedback f
ON e.event_id = f.event_id
GROUP BY e.city;

q14:
----
SELECT e.title,
       COUNT(r.registration_id) AS total_registrations
FROM Events e
JOIN Registrations r
ON e.event_id = r.event_id
GROUP BY e.event_id, e.title
ORDER BY total_registrations DESC
LIMIT 3;

q15:
----
SELECT s1.event_id,
       s1.title AS session1,
       s2.title AS session2
FROM Sessions s1
JOIN Sessions s2
ON s1.event_id = s2.event_id
AND s1.session_id < s2.session_id
AND s1.start_time < s2.end_time
AND s1.end_time > s2.start_time;

q16:
----
SELECT *
FROM Users
WHERE registration_date >= CURDATE() - INTERVAL 30 DAY
AND user_id NOT IN (
    SELECT user_id
    FROM Registrations
);

q17:
----
SELECT speaker_name,
       COUNT(*) AS total_sessions
FROM Sessions
GROUP BY speaker_name
HAVING COUNT(*) > 1;

q18:
----
SELECT e.title
FROM Events e
LEFT JOIN Resources r
ON e.event_id = r.event_id
WHERE r.resource_id IS NULL;

q19:
----
SELECT e.title,
       COUNT(DISTINCT r.registration_id) AS registrations,
       AVG(f.rating) AS avg_rating
FROM Events e
LEFT JOIN Registrations r
ON e.event_id = r.event_id
LEFT JOIN Feedback f
ON e.event_id = f.event_id
WHERE e.status = 'completed'
GROUP BY e.event_id, e.title;

q20:
----
SELECT u.full_name,
       COUNT(DISTINCT r.event_id) AS attended_events,
       COUNT(DISTINCT f.feedback_id) AS feedback_submitted
FROM Users u
LEFT JOIN Registrations r
ON u.user_id = r.user_id
LEFT JOIN Feedback f
ON u.user_id = f.user_id
GROUP BY u.user_id, u.full_name;

q21:
----
SELECT u.full_name,
       COUNT(f.feedback_id) AS feedback_count
FROM Users u
JOIN Feedback f
ON u.user_id = f.user_id
GROUP BY u.user_id, u.full_name
ORDER BY feedback_count DESC
LIMIT 5;

q22:
----
SELECT user_id,
       event_id,
       COUNT(*) AS duplicate_count
FROM Registrations
GROUP BY user_id, event_id
HAVING COUNT(*) > 1;

q23:
----
SELECT DATE_FORMAT(registration_date, '%Y-%m') AS month,
       COUNT(*) AS registrations
FROM Registrations
WHERE registration_date >= CURDATE() - INTERVAL 12 MONTH
GROUP BY month
ORDER BY month;

q24:
----
SELECT e.title,
       AVG(
           TIMESTAMPDIFF(
               MINUTE,
               s.start_time,
               s.end_time
           )
       ) AS avg_duration_minutes
FROM Events e
JOIN Sessions s
ON e.event_id = s.event_id
GROUP BY e.event_id, e.title;

q25:
----
SELECT e.title
FROM Events e
LEFT JOIN Sessions s
ON e.event_id = s.event_id
WHERE s.session_id IS NULL;*/
