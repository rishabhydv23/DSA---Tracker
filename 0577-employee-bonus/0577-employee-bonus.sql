# Write your MySQL query statement below
Select e.name, b.bonus from employee e LEFT JOIN 
Bonus b on e.empId = b.empID
where bonus < 1000 OR bonus IS NULL