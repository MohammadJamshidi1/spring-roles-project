package ir.employees.Controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import ir.employees.Entity.Employee;
import ir.employees.Request.EmployeeRequest;
import ir.employees.Service.EmployeeService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/api/employee")
@Tag(name = "Employee Rest API Endpoints" , description = "Operations related to Employees.")
public class EmployeeRestController {

    private EmployeeService employeeService;

    @Autowired
    public EmployeeRestController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }


    @Operation(summary = "Get All Employees" , description = "Retrieve a list of all Employees.")
    @ResponseStatus(HttpStatus.OK)
    @GetMapping
    public List<Employee> findAll() {
        return employeeService.findAll();
    }

    @Operation(summary = "Fetch single employee" , description = "Get a single employee from database")
    @ResponseStatus(HttpStatus.OK)
    @GetMapping("/{employeeId}")
    public Employee getEmployee(@PathVariable @Min(value = 1) long employeeId) {
        Employee employee = employeeService.findById(employeeId);
        return employee;
    }

    @Operation(summary = "Create New Employee" , description = "Add a new Employee to database")
    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping
    public Employee addEmployee(@Valid @RequestBody EmployeeRequest employeeRequest) {
        Employee dbEmployee = employeeService.save(employeeRequest);
        return dbEmployee;
    }

    @Operation(summary = "Update An Employee" , description = "Update the detail of a current employee.")
    @ResponseStatus(HttpStatus.OK)
    @PutMapping("/{employeeId}")
    public Employee updateEmployee(@PathVariable @Min(value = 1) long employeeId,
                                   @Valid @RequestBody EmployeeRequest employeeRequest) {

        Employee employee = employeeService.update(employeeId , employeeRequest);
        return employee;
    }


    @Operation(summary = "Delete An Employee" , description = "Remove an employee form database.")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @DeleteMapping("/{employeeId}")
    public void deleteEmployee(@PathVariable @Min(value = 1) long employeeId) {
        employeeService.deleteById(employeeId);
    }
}
