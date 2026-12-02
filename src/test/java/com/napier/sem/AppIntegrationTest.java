
package com.napier.sem;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

public class AppIntegrationTest
{
    static App app;

    @BeforeAll
    static void init()
    {
        app = new App();
        app.connect("localhost:33060", 30000);
    }

    @AfterAll
    static void cleanup()
    {
        app.disconnect();
    }

    @Test
    void testGetEmployee()
    {
        Employee emp = app.getEmployee(255530);

        assertNotNull(emp);
        assertEquals(255530, emp.emp_no);
        assertEquals("Ronghao", emp.first_name);
        assertEquals("Garigliano", emp.last_name);
    }

    @Test
    void testGetInvalidEmployee()
    {
        Employee emp = app.getEmployee(-1);

        assertNull(emp);
    }

    @Test
    void testGetEmployeeByName()
    {
        Employee emp =
                app.getEmployeeByName("Ronghao", "Garigliano");

        assertNotNull(emp);
        assertEquals(255530, emp.emp_no);
        assertEquals("Ronghao", emp.first_name);
        assertEquals("Garigliano", emp.last_name);
    }

    @Test
    void testGetInvalidEmployeeByName()
    {
        Employee emp =
                app.getEmployeeByName("Invalid", "Employee");

        assertNull(emp);
    }

    @Test
    void testGetDepartment()
    {
        Department dept = app.getDepartment("Development");

        assertNotNull(dept);
        assertEquals("d005", dept.dept_no);
        assertEquals("Development", dept.dept_name);
        assertNotNull(dept.manager);
    }

    @Test
    void testGetInvalidDepartment()
    {
        Department dept =
                app.getDepartment("Invalid Department");

        assertNull(dept);
    }

    @Test
    void testGetSalariesByDepartment()
    {
        Department dept = app.getDepartment("Development");

        assertNotNull(dept);

        ArrayList<Employee> employees =
                app.getSalariesByDepartment(dept);

        assertNotNull(employees);
        assertFalse(employees.isEmpty());

        for (Employee emp : employees)
        {
            assertNotNull(emp);
            assertTrue(emp.emp_no > 0);
            assertTrue(emp.salary > 0);
            assertEquals("d005", emp.dept.dept_no);
        }
    }

    @Test
    void testGetSalariesByNullDepartment()
    {
        ArrayList<Employee> employees =
                app.getSalariesByDepartment(null);

        assertNotNull(employees);
        assertTrue(employees.isEmpty());
    }

    @Test
    void testGetSalariesByInvalidDepartment()
    {
        Department dept = new Department();
        dept.dept_no = "d999";
        dept.dept_name = "Invalid Department";

        ArrayList<Employee> employees =
                app.getSalariesByDepartment(dept);

        assertNotNull(employees);
        assertTrue(employees.isEmpty());
    }
    @Test
    void testAddEmployee()
    {
        Employee emp = new Employee();
        emp.emp_no = 500000;
        emp.first_name = "Kevin";
        emp.last_name = "Chalmers";

        app.addEmployee(emp);

        emp = app.getEmployee(500000);

        assertEquals(emp.emp_no, 500000);
        assertEquals(emp.first_name, "Kevin");
        assertEquals(emp.last_name, "Chalmers");
    }
}
