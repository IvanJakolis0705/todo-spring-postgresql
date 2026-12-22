# todo-spring-postgresql
TODO web app (Spring Boot + PostgreSQL)


- git

git clone https://github.com/IvanJakolis0705/todo-spring-postgresql.git
git status
git add .
git commit -m "Initial ToDo SpringBoot+PostgreSQL app"
git push


- install the tools

# Java JDK 21
# PostgreSQL
# VS Code


- create the database

# In the Postgres.app window, double-click the database icon labeled 'postgres'
# A Terminal window will pop open automatically connected to PostgreSQL
# enter below SQL command
CREATE DATABASE tododb;


- generate the Spring Boot project

https://www.google.com/url?sa=i&source=web&rct=j&url=CAESUAHEIkXX9s8BATe4f25FTtujv5lhSryeqZkfOVFw471LUkBx6Oc4vGlPpfnSQ_a2kdDocHbWI37G94SliRcbV3C51GfqSkMDWE9RcyuKne25&uoh=2&ved=2ahUKEwjm-vzlsOeYAxVxS_EDHYc_JpsQy_kOegYIAggcEAA&opi=89978449&cd&psig=AOvVaw0tj0pD_G7hiIM04np9Dj0L&ust=1798041528376000


- connect the app to PostgreSQL

# edit src/main/resources/application.properties


- create the Java files

# add files to src/main/java/com/example/todo
# Todo.java - Defines what a task looks like in the database
# TodoRepository.java - Handles saving, finding, and deleting in Postgres
# TodoController.java - Handles button clicks from the webpage


- create the HTML webpage

# add index.html to src/main/resources/templates


- run and test your app

# inside todo folder run command
./mvnw spring-boot:run

# open http://localhost:8080 in your browser

# check tododb in PostgreSQL app
SELECT * FROM todos;
