# Write your MySQL query statement below
SELECT
    d.name AS Department,
    e.name AS Employee,
    e.salary AS Salary
FROM Employee e
Join Department d
    ON e.departmentId = d.id
JOIN (
    SELECT departmentId, MAX(Salary) AS maxSalary
    FROM Employee
    GROUP BY departmentId
) m
    ON e.departmentId = m.departmentId
    AND e.salary = m.maxSalary;
