# Oracle ADF – Student & Teacher Task Flows

An **Oracle ADF** application that shows how to build a modular UI with **bounded task flows** and **page fragments**: one region switches between a student flow and a teacher flow, each with its own form and display fragments.

![Oracle ADF](https://img.shields.io/badge/Oracle_ADF-F80000?logo=oracle&logoColor=white) ![Java](https://img.shields.io/badge/Java-007396?logo=openjdk&logoColor=white)

## Highlights
- `main` task flow with a landing fragment that routes to `student-tf` or `teacher-tf`
- Fragments: `studentForm`, `dispStudent`, `teacherForm`, `dispTeacher`, `landing`
- Backing bean and managed bean passing data between fragments (pageFlowScope)
- `Home.jspx` hosting the dynamic region

## Run
Open `StudentTeacherApp.jws` in JDeveloper and run `Home.jspx`.
