CREATE TABLE IF NOT EXISTS `student` (
  `StudentID` varchar(20) NOT NULL PRIMARY KEY,
  `Password` varchar(50) NOT NULL,
  `StudentName` varchar(50) NOT NULL,
  `StudentClassID` varchar(20),
  `Sex` varchar(10),
  `Birthday` date,
  `Telephone` varchar(20),
  `Email` varchar(50),
  `Address` varchar(200)
);

CREATE TABLE IF NOT EXISTS `teacher` (
  `TeacherID` varchar(20) NOT NULL PRIMARY KEY,
  `Password` varchar(50) NOT NULL,
  `TeacherName` varchar(50) NOT NULL,
  `Sex` varchar(10),
  `WorkDate` date,
  `Telephone` varchar(20),
  `Email` varchar(50),
  `Address` varchar(200),
  `TeacherTitle` varchar(50)
);

CREATE TABLE IF NOT EXISTS `course` (
  `CourseID` varchar(20) NOT NULL PRIMARY KEY,
  `CourseType` varchar(20),
  `CourseName` varchar(100) NOT NULL,
  `Info` text,
  `Credits` int(11),
  `Time` int(11),
  `BeginDate` datetime,
  `EndDate` datetime,
  `TeacherID` varchar(20)
);

CREATE TABLE IF NOT EXISTS `class` (
  `ClassID` varchar(20) NOT NULL PRIMARY KEY,
  `ClassName` varchar(50) NOT NULL,
  `ClassStudentNum` int(11) DEFAULT 0
);

CREATE TABLE IF NOT EXISTS `notice` (
  `NoticeID` int(11) NOT NULL AUTO_INCREMENT PRIMARY KEY,
  `NoticeTitle` varchar(100) NOT NULL,
  `NoticeContent` text NOT NULL,
  `NoticeTime` datetime DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE IF NOT EXISTS `selectcourse` (
  `SelectCourseStudentID` varchar(20) NOT NULL,
  `SelectCourseID` varchar(20) NOT NULL,
  `Score1` double DEFAULT NULL,
  `Score2` double DEFAULT NULL,
  `SumScore` double DEFAULT NULL,
  PRIMARY KEY (`SelectCourseStudentID`, `SelectCourseID`)
);

INSERT INTO `class` (`ClassID`, `ClassName`, `ClassStudentNum`) VALUES ('class001', 'CS Class 1', 0);
INSERT INTO `class` (`ClassID`, `ClassName`, `ClassStudentNum`) VALUES ('class002', 'SE Class 2', 0);

INSERT INTO `teacher` (`TeacherID`, `Password`, `TeacherName`, `Sex`, `TeacherTitle`) VALUES ('t001', 'zutt001', 'Professor Zhang', 'Male', 'Professor');
INSERT INTO `teacher` (`TeacherID`, `Password`, `TeacherName`, `Sex`, `TeacherTitle`) VALUES ('t002', 'zutt002', 'Teacher Li', 'Female', 'Lecturer');

INSERT INTO `student` (`StudentID`, `Password`, `StudentName`, `StudentClassID`, `Sex`) VALUES ('s001', 'zuts001', 'Zhang San', 'class001', 'Male');
INSERT INTO `student` (`StudentID`, `Password`, `StudentName`, `StudentClassID`, `Sex`) VALUES ('s002', 'zuts002', 'Li Si', 'class001', 'Female');
INSERT INTO `student` (`StudentID`, `Password`, `StudentName`, `StudentClassID`, `Sex`) VALUES ('s003', 'zuts003', 'Wang Wu', 'class002', 'Male');

INSERT INTO `course` (`CourseID`, `CourseName`, `Info`, `Credits`, `BeginDate`, `EndDate`, `TeacherID`) VALUES ('c001', 'Java Programming', 'Learn Java', 3, '2024-09-01 08:00:00', '2024-12-20 18:00:00', 't001');
INSERT INTO `course` (`CourseID`, `CourseName`, `Info`, `Credits`, `BeginDate`, `EndDate`, `TeacherID`) VALUES ('c002', 'Data Structure', 'Learn data structures', 4, '2024-09-01 08:00:00', '2024-12-20 18:00:00', 't002');

INSERT INTO `notice` (`NoticeTitle`, `NoticeContent`) VALUES ('Welcome', 'Welcome to Student Management System!');