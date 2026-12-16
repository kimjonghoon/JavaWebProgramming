Java Web Programming Samples
============================

## A Bulletin Board Program with 
* Spring MVC
* Spring-Security
* MyBatis-Spring
* Bean Validation
* i18n

## Database Design (Oracle)

	GRANT CONNECT,RESOURCE,UNLIMITED TABLESPACE TO java IDENTIFIED BY school;
	ALTER USER java DEFAULT TABLESPACE USERS;
	ALTER USER java TEMPORARY TABLESPACE TEMP;

	GRANT CTXAPP TO JAVA;
	GRANT EXECUTE ON CTXSYS.CTX_DDL TO JAVA;
	
	CONNECT java/school
	
	create table member (
	    email varchar2(60) PRIMARY KEY,
	    passwd varchar2(200) NOT NULL,
	    name varchar2(20) NOT NULL,
	    mobile varchar2(20)
	);
	
	create table board (
	    boardcd varchar2(20),
	    boardnm varchar2(40) NOT NULL,
	    boardnm_ko varchar2(40),
	    constraint PK_BOARD PRIMARY KEY(boardcd)
	);
	
	create table article (
	    articleno number,
	    boardcd varchar2(20),
	    title varchar2(200) NOT NULL,
	    content clob NOT NULL,
	    email varchar2(60),
	    hit number,
	    regdate date,
	    constraint PK_ARTICLE PRIMARY KEY(articleno),
	    constraint FK_ARTICLE FOREIGN KEY(boardcd) REFERENCES board(boardcd)
	);
	
	create sequence SEQ_ARTICLE
	increment by 1
	start with 1;
	
	create table comments (
	    commentno number,
	    articleno number,
	    email varchar2(60),
	    memo varchar2(4000) NOT NULL,
	    regdate date, 
	    constraint PK_COMMENTS PRIMARY KEY(commentno)
	);
	
	create sequence SEQ_COMMENTS
	    increment by 1
	    start with 1;
	
	create table attachfile (
	    attachfileno number,
	    filename varchar2(50) NOT NULL,
	    filetype varchar2(30),
	    filesize number,
	    articleno number,
	    email varchar2(60),
	    constraint PK_ATTACHFILE PRIMARY KEY(attachfileno)
	);
	
	create sequence SEQ_ATTACHFILE
	increment by 1
	start with 1;
	
	CREATE TABLE authorities (
	  email VARCHAR2(60) NOT NULL,
	  authority VARCHAR2(20) NOT NULL,
	  CONSTRAINT fk_authorities FOREIGN KEY(email) REFERENCES member(email)
	);
	
	CREATE UNIQUE INDEX ix_authorities ON authorities(email, authority); 
	
	-- for test records
	insert into board values ('chat', 'Chat', '자유게시판');
	
	commit;
	
	create table views (
	  no number,
	  articleNo number,
	  ip varchar(60),
	  yearMonthDayHour char(10),
	  constraint PK_VIEWS PRIMARY KEY(no),
	  constraint UNIQUE_VIEWS UNIQUE(articleNo, ip, yearMonthDayHour)
	);

	create sequence SEQ_VIEWS
	increment by 1
	start with 1;
	

	CREATE INDEX IDX_ARTICLE_BOARD_NO ON ARTICLE (BOARDCD, ARTICLENO DESC);
	CREATE INDEX IDX_ATTACHFILE_ARTICLENO ON ATTACHFILE (ARTICLENO);
	CREATE INDEX IDX_COMMENTS_ARTICLENO ON COMMENTS (ARTICLENO);
	CREATE INDEX IDX_VIEWS_ARTICLENO ON VIEWS (ARTICLENO);

	BEGIN
	CTX_DDL.CREATE_PREFERENCE('my_world_lexer', 'WORLD_LEXER');
	END;
	/

	CREATE INDEX IDX_ARTICLE_CONTENT_TXT ON ARTICLE(CONTENT)
	INDEXTYPE IS CTXSYS.CONTEXT
	PARAMETERS ('LEXER my_world_lexer SYNC (ON COMMIT)');

## Database Design (MySQL)

	create user 'java'@'%' identified by 'school';
	grant all privileges on *.* to 'java'@'%';
	
	create database javaskool;
	exit;
	
	mysql --user=java --password javaskool
	
	create table member (
	    email varchar(60) PRIMARY KEY,
	    passwd varchar(200) NOT NULL,
	    name varchar(20) NOT NULL,
	    mobile varchar(20)
	);
	
	create table authorities (
	    email VARCHAR(60) NOT NULL,
	    authority VARCHAR(20) NOT NULL,
	    CONSTRAINT fk_authorities FOREIGN KEY(email) REFERENCES member(email)
	);
	
	CREATE UNIQUE INDEX ix_authorities ON authorities(email,authority); 
	
	create table board (
	    boardcd varchar(20),
	    boardnm varchar(40) NOT NULL,
	    boardnm_ko varchar(40) NOT NULL,
	    constraint PK_BOARD PRIMARY KEY(boardcd)
	);
	
	create table article (
	    articleno int NOT NULL AUTO_INCREMENT,
	    boardcd varchar(20),
	    title varchar(200) NOT NULL,
	    content text NOT NULL,
	    email varchar(60),
	    hit bigint,
	    regdate datetime,
	    constraint PK_ARTICLE PRIMARY KEY(articleno),
	    constraint FK_ARTICLE FOREIGN KEY(boardcd) REFERENCES board(boardcd)
	);
	
	create table comments (
	    commentno int NOT NULL AUTO_INCREMENT,
	    articleno int,
	    email varchar(60),
	    memo varchar(4000) NOT NULL,
	    regdate datetime,
	    constraint PK_COMMENTS PRIMARY KEY(commentno)
	);
	
	create table attachfile (
	    attachfileno int NOT NULL AUTO_INCREMENT,
	    filename varchar(255) NOT NULL,
	    filetype varchar(255),
	    filesize bigint,
	    articleno int,
	    email varchar(60),
	    filekey varchar(255),
	    creation datetime,
	    constraint PK_ATTACHFILE PRIMARY KEY(attachfileno)
	);
	
	create table views (
	  no int primary key AUTO_INCREMENT,
	  articleNo int,
	  ip varchar(60),
	  yearMonthDayHour char(10),
	  unique key (articleNo, ip, yearMonthDayHour)
	);
	
	insert into board values ('chat','Chat','자유게시판');
	commit;

	CREATE INDEX idx_article_board_no ON article (boardcd, articleno DESC);
	CREATE INDEX idx_comments_article_no ON comments (articleno, commentno DESC);
	CREATE INDEX idx_attachfile_articleno ON attachfile (articleno);
	--for MySQL
	CREATE FULLTEXT INDEX idx_article_ft_search ON article (title, content) WITH PARSER ngram; 
	--for MariaDB
	--CREATE FULLTEXT INDEX idx_article_ft_search ON article (title, content);


## Have to do
### 1.Modify the **UPLOAD_PATH** in WebContants.java
(e.g. /var/lib/tomcat11/logs/upload/ => C:\Users\john\data\)

On Linux, the following additional work is required.

> sudo chmod u=rwX,g=rwXs,o=rX /var/lib/tomcat11/logs/upload/

### 2.Modify the **fileName** in log4j.xml
(e.g. /var/lib/tomcat11/logs/A1.log => C:\Users\john\logs\A1.log)
> &lt;File name="A1" fileName="**C:\Users\john\logs\A1.log**" append="false"&gt;

On Linux, the following additional work is required.
#### 1 Change ownership to the directory where log files are to be created.

> sudo chown -R tomcat:tomcat logs/

#### 2 You may also need the following:

> sudo chmod 644 A1.log

## How to run

### 1. (Current Settings)
Edit ROOT.xml.(Context file of Tomcat's root application)

> **mvn clean compile war:inplace**

Start Tomcat and visit http://localhost:8080

### 2.
if you want use jetty plugin, run $ **mvn clean jetty:run**. 

## for Admin Test
After sign up, add admin role as following.

	insert into authorities values ('User Email','ROLE_ADMIN');	
