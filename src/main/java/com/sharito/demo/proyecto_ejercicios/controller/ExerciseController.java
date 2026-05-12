package com.sharito.demo.proyecto_ejercicios.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.sharito.demo.proyecto_ejercicios.dto.ExerciseDto;
import com.sharito.demo.proyecto_ejercicios.enums.GroupEnum;
import com.sharito.demo.proyecto_ejercicios.enums.TargetMuscleEnum;
import com.sharito.demo.proyecto_ejercicios.service.ExerciseService;

@RestController
@RequestMapping("/exercises")
public class ExerciseController {

	private ExerciseService exerciseService;

	public ExerciseController(ExerciseService exerciseService) {
		super();
		this.exerciseService = exerciseService;
	}

	@PostMapping("/save")
	public ResponseEntity<ExerciseDto> save(@RequestBody ExerciseDto exerciseDto) {
		try {
			return ResponseEntity.status(HttpStatus.CREATED).body(exerciseService.save(exerciseDto));
		} catch (Exception e) {
			return ResponseEntity.internalServerError().build();
		}

	}

	@PutMapping("/update/{id}")
	public ResponseEntity<ExerciseDto> update(@PathVariable Long id, @RequestBody ExerciseDto exerciseDto) {

		try {
			return ResponseEntity.ok(exerciseService.update(id, exerciseDto));
		} catch (Exception e) {
			return ResponseEntity.internalServerError().build();
		}

	}

	@DeleteMapping("/delete/{id}")
	public ResponseEntity<Void> delete(@PathVariable Long id) {

		try {
			exerciseService.delete(id);
			return ResponseEntity.noContent().build();
		} catch (Exception e) {
			return ResponseEntity.internalServerError().build();
		}

	}

	@GetMapping("/findByGroup")
	public ResponseEntity<List<ExerciseDto>> findByGroup(@RequestParam GroupEnum group) {
		try {
			return ResponseEntity.ok(exerciseService.findByGroup(group));
		} catch (Exception e) {
			return ResponseEntity.internalServerError().build();
		}

	}
	
	@GetMapping("/findByMuscle")
	public ResponseEntity<List<ExerciseDto>> findByMuscle(@RequestParam TargetMuscleEnum targetMuscle)  {
		try {
			return ResponseEntity.ok(exerciseService.findByMuscle(targetMuscle));
		} catch (Exception e) {
			return ResponseEntity.internalServerError().build();
		}

	}
	
	@GetMapping("/findByNameLike")
	public ResponseEntity<List<ExerciseDto>> findByNameLike(@RequestParam String name)  {
		try {
			return ResponseEntity.ok(exerciseService.findByNameLike(name));
		} catch (Exception e) {
			return ResponseEntity.internalServerError().build();
		}

	}
	
	
}
