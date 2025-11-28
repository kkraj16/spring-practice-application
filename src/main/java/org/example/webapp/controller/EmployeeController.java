package org.example.webapp.controller;

import lombok.NonNull;
import org.example.webapp.dto.EmployeeDTO;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;

@RestController
@RequestMapping("/api/v1/employee")
public class EmployeeController {

    @GetMapping("/{employeeId}")
    public ResponseEntity<@NonNull EmployeeDTO> getEmployee(@PathVariable(name = "employeeId") Long id) {
        EmployeeDTO response = EmployeeDTO.builder()
                .id(id)
                .firstName("kamal")
                .lastName("kishore")
                .email("kamla@mail.com")
                .phoneNumber("999999999")
                .address("gaytri Nagar")
                .zip("306401")
                .city("pali")
                .state("RAJ")
                .country("IND")
                .dateOfBirth(LocalDate.of(1995, 5, 20))
                .dateOfJoining(LocalDate.of(2024, 2, 10))
                .build();
        return ResponseEntity.ok(response);
    }

    @GetMapping("/all")
    public String getAllEmployee(@RequestParam(required = false) String city,
                                                               @RequestParam(required = false) String state) {
        return "employee location  "+city+":"+state;
    }

    @PostMapping
    public EmployeeDTO createEmployee(@RequestBody EmployeeDTO newEmployee) {
        newEmployee.setId(100L);
        return newEmployee;
    }

    @PutMapping
    public EmployeeDTO updateEmployee(EmployeeDTO updatedEmployee) {
        return updatedEmployee;
    }

    @DeleteMapping
    public String deleteEmployee() {
        return "employee deleted";
    }

}
