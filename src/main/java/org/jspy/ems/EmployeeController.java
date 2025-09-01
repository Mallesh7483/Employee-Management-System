package org.jspy.ems;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;


@RestController
public class EmployeeController {

	private final EmsApplication emsApplication;

	@Autowired
	EmployeeRepository emp;
	EmployeeController(EmsApplication emsApplication) {
		this.emsApplication = emsApplication;
	}


	@PostMapping("/saveEmployee")
	public Employee saveEmployee(@RequestBody Employee e) {
		return emp.save(e);
	}


	@GetMapping("/findallemployee")
	public List<Employee> findAll() {
		return emp.findAll();
	}

	@GetMapping("/findById")
	public Employee findById(@RequestParam int id) {
		return emp.findById(id).get();
	}

	
	@DeleteMapping("/deletebyid")
	public String deleteById(@RequestParam int id) {
		emp.deleteById(id);
		return "Employee Deleted Successfully....";

	}

}