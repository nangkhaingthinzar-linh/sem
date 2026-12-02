
package com.napier.sem;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.SpringBootConfiguration;
import org.springframework.boot.autoconfigure.EnableAutoConfiguration;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.function.Function;

@SpringBootConfiguration
@EnableAutoConfiguration
@RestController
public class RestApplication
{
    public static void main(String[] args)
    {
        SpringApplication.run(RestApplication.class, args);
    }

    /**
     * Connect to the database and execute a query.
     */
    private <T> T query(Function<App, T> operation)
    {
        App app = new App();

        String database = System.getenv()
                .getOrDefault("DB_LOCATION", "localhost:33060");

        try
        {
            app.connect(database, 0);
            return operation.apply(app);
        }
        finally
        {
            app.disconnect();
        }
    }

    /**
     * Retrieve employee details by employee number.
     */
    @GetMapping("/employee")
    public Employee getEmployee(@RequestParam("id") int id)
    {
        return query(app -> app.getEmployee(id));
    }

    /**
     * Retrieve all current employee salaries.
     */
    @GetMapping("/salaries")
    public ArrayList<Employee> getAllSalaries()
    {
        return query(App::getAllSalaries);
    }

    /**
     * Retrieve employee salaries by job title.
     */
    @GetMapping("/salaries_title")
    public ArrayList<Employee> getSalariesByTitle(
            @RequestParam("title") String title)
    {
        return query(app -> app.getSalariesByRole(title));
    }

    /**
     * Retrieve department details.
     */
    @GetMapping("/department")
    public Department getDepartment(
            @RequestParam("dept") String dept)
    {
        return query(app -> app.getDepartment(dept));
    }

    /**
     * Retrieve employee salaries by department.
     */
    @GetMapping("/salaries_department")
    public ArrayList<Employee> getSalariesByDepartment(
            @RequestParam("dept") String dept)
    {
        return query(app ->
                app.getSalariesByDepartment(
                        app.getDepartment(dept)));
    }
}
