package com.i3tv.test;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.net.URISyntaxException;

@RestController
@RequestMapping("/users")
public class UserController {

	@Autowired UserService service;

	@GetMapping("/{id}")
	public ResponseEntity get(@PathVariable Integer id) {
		try {
			User u = service.read(id);
			return ResponseEntity.ok(u);
		} catch (UserNotFounException ex) {
			return new ResponseEntity(ex.getMessage(), HttpStatus.NOT_FOUND);
		}
	}

	@PostMapping
	public ResponseEntity post(@RequestBody User user) throws URISyntaxException {
		service.create(user);
		return ResponseEntity.created(new URI("/")).build();
	}

	@PutMapping()
	public ResponseEntity put(@RequestBody User user) {
		try {
			service.update(user);
			return ResponseEntity.noContent().build();
		} catch (UserNotFounException ex) {
			return new ResponseEntity(ex.getMessage(), HttpStatus.NOT_FOUND);
		}
	}

	@DeleteMapping("/{id}")
	public ResponseEntity delete(@PathVariable Integer id) {
		try {
			service.delete(id);
			return ResponseEntity.noContent().build();
		} catch (UserNotFounException ex) {
			return new ResponseEntity(ex.getMessage(), HttpStatus.NOT_FOUND);
		}
	}
}
