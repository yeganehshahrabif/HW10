CREATE TABLE Departments
(
    department_id   INT PRIMARY KEY,
    department_name VARCHAR(100)
);

CREATE TABLE Employees
(
    employee_id   INT PRIMARY KEY,
    first_name    VARCHAR(100),
    last_name     VARCHAR(100),
    department_id INT,
    FOREIGN KEY (department_id) REFERENCES Departments (department_id)
);

INSERT INTO Departments (department_id, department_name)
VALUES (1, 'Cultural'),
       (2, 'Finance'),
       (3, 'Commercial');

INSERT INTO Employees (employee_id, first_name, last_name, department_id)
VALUES (1, 'Yeganeh', 'Shahrabi', 2),
       (2, 'Sanaz', 'Aghaee', 1),
       (3, 'Narges', 'Mosavi', null),
       (4, 'Sahar', 'Ahmadi', 3),
       (5, 'Maryam', 'Farahani', null);

SELECT e.employee_id,
       e.first_name,
       e.last_name,
       COALESCE(d.department_name, 'No Department') As department_name
From Employees e
         LEFT JOIN Departments D on e.department_id = d.department_id
ORDER BY e.employee_id;

