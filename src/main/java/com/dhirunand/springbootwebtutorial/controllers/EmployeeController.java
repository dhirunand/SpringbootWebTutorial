package com.dhirunand.springbootwebtutorial.controllers;

import com.dhirunand.springbootwebtutorial.dto.EmployeeDTO;
import com.dhirunand.springbootwebtutorial.entities.EmployeeEntity;
import com.dhirunand.springbootwebtutorial.exceptions.ResourceNotFoundException;
import com.dhirunand.springbootwebtutorial.repositories.EmployeeRepository;
import com.dhirunand.springbootwebtutorial.services.EmployeeService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.*;

@RestController
@RequestMapping(path = "/employees")
public class EmployeeController {
    private final EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    /*    @GetMapping(path = "/getSecretMessage")
        public String index() {
            return "Your secret msg : #dgfyrygh57%h";
        }
    */
    @GetMapping(path = "/{employeeID}")
    public ResponseEntity<EmployeeDTO> getEmployeeById(@PathVariable(name = "employeeID") Long id) {
//        return new EmployeeDTO(id, "Dhiraj", "dhirajyadav@gmail.com", 24, LocalDate.of(2024, 9, 5), true);
        Optional<EmployeeDTO> employeeDTO = employeeService.getEmployeeById(id);
        return employeeDTO
                .map(employeeDTO1 -> ResponseEntity.ok(employeeDTO1))
                .orElseThrow(() -> new ResourceNotFoundException("Employee not found with id: " + id));
    }

//    @ExceptionHandler(NoSuchElementException.class) // This function will be triggered when NoSuchElementException occur in this class i.e EmployeeController.java
//    public ResponseEntity<String> handleNoSuchElementException(NoSuchElementException e) {
////        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new EmployeeDTO());
//        return new ResponseEntity<>("Employee Not found", HttpStatus.NOT_FOUND);
//    }

    @GetMapping
    public ResponseEntity<List<EmployeeDTO>> getAllEmployee() {
        return ResponseEntity.ok(employeeService.getAllEmployee()); // since list either will be empty or having so,e values, no chance of getting null
    }

//    @GetMapping
//    public List<EmployeeEntity> getEmployeesOfAge(@RequestParam(required = false, defaultValue = "5") int age,
//                                                  @RequestParam(required = false) String sortBy) {
////        return "Hi age : " + age + " and sort by : " + sortBy;
//        return employeeRepository.findAll();
//    }

    @PostMapping
    public ResponseEntity<EmployeeDTO> createEmployee(@RequestBody @Valid EmployeeDTO inputEmployee) {
        EmployeeDTO savedEmployee = employeeService.createEmployee(inputEmployee);
        return new ResponseEntity<>(savedEmployee, HttpStatus.CREATED);
    }

    @PutMapping(path = "/{employeeId}")
    public ResponseEntity<EmployeeDTO> updateEmployeeById(@RequestBody @Valid EmployeeDTO inputEmployeeDto, @PathVariable Long employeeId) {
        return ResponseEntity.ok(employeeService.updateEmployeeById(employeeId, inputEmployeeDto));
    }

    @DeleteMapping(path = "/{employeeId}")
    public ResponseEntity<Boolean> deleteEmployeeById(@PathVariable Long employeeId) {
        boolean gotDeleted = employeeService.deleteEmployeeById(employeeId);
        if (gotDeleted) return ResponseEntity.ok(Boolean.TRUE);
        return ResponseEntity.notFound().build();
    }

    @PatchMapping(path = "/{employeeId}")
    public ResponseEntity<EmployeeDTO> updatePartialEmployeeById(@RequestBody Map<String, Object> updates, @PathVariable Long employeeId) {
        EmployeeDTO employeeDTO = (EmployeeDTO) updates.get("employee");
        if (employeeDTO == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(employeeService.updatePartialEmployeeById(employeeId, updates));
    }

}
