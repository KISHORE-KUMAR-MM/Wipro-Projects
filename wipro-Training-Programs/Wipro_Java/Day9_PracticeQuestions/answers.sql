-- Question 1: Scheduling Errors
SELECT 
    year,
    semester,
    COUNT(DISTINCT professor_id) AS no_of_professor
FROM 
    schedule
WHERE 
    course_id BETWEEN 1 AND 10
GROUP BY 
    year, semester
ORDER BY 
    year ASC, semester ASC;


-- Question 2: Product Details
SELECT 
    *
FROM 
    product
WHERE 
    category IN ('furniture', 'laptop', 'mobile')
    AND price < 50000;


-- Question 3: Employment Salary Analysis
SELECT 
    e.FirstName,
    e.LastName,
    d.DepartmentName,
    e.Salary
FROM 
    Employees e
JOIN 
    Departments d
ON 
    e.DepartmentID = d.DepartmentID
WHERE 
    e.Salary > (
        SELECT 
            AVG(e2.Salary)
        FROM 
            Employees e2
        WHERE 
            e2.DepartmentID = e.DepartmentID
    )
ORDER BY 
    e.Salary ASC;
