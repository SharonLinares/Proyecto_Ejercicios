package com.sharito.demo.proyecto_ejercicios.service;

import java.util.List;

import com.sharito.demo.proyecto_ejercicios.dto.ExerciseDto;
import com.sharito.demo.proyecto_ejercicios.entity.ExerciseEntity;
import com.sharito.demo.proyecto_ejercicios.enums.GroupEnum;
import com.sharito.demo.proyecto_ejercicios.enums.TargetMuscleEnum;

public interface ExerciseService {
	
	
	public ExerciseDto save(ExerciseDto exerciseDto);
	
	public ExerciseDto update(Long id, ExerciseDto exerciseDto);
	
	public void delete(Long id);
	
	public List<ExerciseDto> findByGroup(GroupEnum group);
	
	public List<ExerciseDto> findByMuscle(TargetMuscleEnum targetMuscle);

	public List<ExerciseDto> findByNameLike(String name);
	

}
