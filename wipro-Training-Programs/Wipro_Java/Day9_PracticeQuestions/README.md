# SQL Assignment – Attempt #1
**Date:** November 04, 5:16 PM  
**Total Marks:** 3  

---

## Question 1 – Scheduling Errors
Write a query which displays the year in ascending order and, for each semester, finds how many professors are involved in delivering the session for the courses 1 to 10.  

**Output Columns:**  
`year | semester | no_of_professor`  
(no_of_professor = total number of professors)

---

## Question 2 – Product Details
The e-commerce company wants to find products with different categories like furniture, laptop, and mobile.  

**Instructions:**  
Display the products that fall under the category **‘furniture’, ‘laptop’, ‘mobile’** (use the membership operator `IN`) and have prices **less than 50000**.

---

## Question 3 – Employment Salary Analysis
A multinational company wants to identify top-performing employees in each department.

**Task:**  
Retrieve the names of employees who earn a higher salary than the average salary in their respective departments.  

**Expected Output Columns:**  
`FirstName | LastName | DepartmentName | Salary`  

**Tables:**  
- **Employees** (EmployeeID, FirstName, LastName, DepartmentID, Salary)  
- **Departments** (DepartmentID, DepartmentName)
