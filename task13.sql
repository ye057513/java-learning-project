CREATE DATABASE LEARNING;
use LEARNING;
CREATE TABLE student_score (
                               id INT PRIMARY KEY AUTO_INCREMENT,
                               name VARCHAR(20) NOT NULL,
                               age INT,
                               score DECIMAL(5,2)
);
insert into student_score (name, age, score) values ('张三', 18, 80);
insert into student_score (name, age, score) values ('李四', 19, 90);
insert into student_score (name, age, score) values ('王五', 20, 85);
insert into student_score (name, age, score) values ('赵六', 21, 95);
insert into student_score (name, age, score) values ('王二', 22, 88);
select * from student_score;
update student_score set score = 90 where name = '张三';
select * from student_score;
delete from student_score where score<60;
select * from student_score;
select * from student_score where student_score.score>=70 and student_score.score<=90;
select * from student_score where student_score.name like '%张%';
select * from student_score order by student_score.score desc;

use LEARNING;
create table course (
    id int primary key auto_increment,
    student_id int,
    course_name varchar(20),
    score decimal(5,2)
);
insert into course (student_id, course_name, score) values (1, '数学', 90);
insert into course (student_id, course_name, score) values (1, '英语', 85);
insert into course (student_id, course_name, score) values (1, '物理', 95);
insert into course (student_id, course_name, score) values (2, '数学', 88);
insert into course (student_id, course_name, score) values (2, '英语', 92);
insert into course (student_id, course_name, score) values (2, '物理', 88);
insert into course (student_id, course_name, score) values (3, '数学', 92);
insert into course (student_id, course_name, score) values (3, '英语', 88);
insert into course (student_id, course_name, score) values (3, '物理', 95);
select * from student_score inner join course on student_score.id = course.student_id;
select count(*) from student_score;
select AVG(score) from student_score;
SELECT SUM(score) from student_score;
SELECT MAX(score) from student_score;
SELECT MIN(score) from student_score;
SELECT age,AVG(score) as count,count(*) as num from student_score GROUP BY age;
SELECT AVG(score) AS avg_score from student_score WHERE score>(SELECT AVG(score) FROM student_score);
create INDEX idx_age_score ON student_score(name);
Start Transaction ;

