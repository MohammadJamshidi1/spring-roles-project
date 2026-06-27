package ir.employees.Service;

import ir.employees.DAO.EmployeeRepository;
import ir.employees.Entity.Employee;
import ir.employees.Request.EmployeeRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class EmployeeServiceImpl implements EmployeeService{

    private EmployeeRepository employeeRepository;

    @Autowired
    public EmployeeServiceImpl(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }
    @Override
    public List<Employee> findAll() {
        return employeeRepository.findAll();
    }

    @Override
    public Employee findById(long id) {
        Employee employee = null;
        Optional<Employee> result = employeeRepository.findById(id);

        if (result.isPresent()) {
            employee = result.get();
        }
        else {
            throw new RuntimeException("Did not find employee id - " + id);
        }

        return employee;
    }

    @Transactional
    @Override
    public Employee save(EmployeeRequest employeeRequest) {
        Employee employee = convertToEmployee(0 , employeeRequest);
        return employeeRepository.save(employee);

    }

    @Transactional
    @Override
    public Employee update(long id, EmployeeRequest employeeRequest) {
        Employee employee = convertToEmployee(id , employeeRequest);
        return employeeRepository.save(employee);

    }

    @Override
    public Employee convertToEmployee(long id, EmployeeRequest employeeRequest) {
        return new Employee(
                id ,
                employeeRequest.getFirstName() ,
                employeeRequest.getLastName(),
                employeeRequest.getEmail());
    }

    @Transactional
    @Override
    public void deleteById(long id) {
        employeeRepository.deleteById(id);
    }
}
