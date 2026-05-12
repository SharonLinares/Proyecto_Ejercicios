package com.sharito.demo.proyecto_ejercicios.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.sharito.demo.proyecto_ejercicios.entity.ExerciseEntity;
import com.sharito.demo.proyecto_ejercicios.enums.GroupEnum;
import com.sharito.demo.proyecto_ejercicios.enums.TargetMuscleEnum;

@Repository
public interface ExerciseRepository extends JpaRepository<ExerciseEntity, Long> {

	List<ExerciseEntity> findByGroup(GroupEnum group);

	List<ExerciseEntity> findByMuscle(TargetMuscleEnum targetMuscle);

	List<ExerciseEntity> findByNameLike(String name);

}
