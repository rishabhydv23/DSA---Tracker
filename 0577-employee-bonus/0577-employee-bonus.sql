# Write your MySQL query statement below
Select e.name, b.bonus from employee e LEFT JOIN 
Bonus b on e.empId = b.empID
where b.bonus < 1000 OR b.bonus IS NULL