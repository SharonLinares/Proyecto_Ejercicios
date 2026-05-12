package com.sharito.demo.proyecto_ejercicios.service.impl;

import java.util.ArrayList;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import com.sharito.demo.proyecto_ejercicios.dto.ExerciseDto;
import com.sharito.demo.proyecto_ejercicios.entity.ExerciseEntity;
import com.sharito.demo.proyecto_ejercicios.enums.GroupEnum;
import com.sharito.demo.proyecto_ejercicios.enums.TargetMuscleEnum;
import com.sharito.demo.proyecto_ejercicios.repository.ExerciseRepository;
import com.sharito.demo.proyecto_ejercicios.service.ExerciseService;

@Service
public class ExerciseServiceImpl implements ExerciseService {

	private static Logger LOG = LoggerFactory.getLogger(ExerciseServiceImpl.class);

	private ExerciseRepository exerciseRepository;

	public ExerciseServiceImpl(ExerciseRepository exerciseRepository) {
		super();
		this.exerciseRepository = exerciseRepository;
	}

	@Override
	public ExerciseDto save(ExerciseDto exerciseDto) {
		ExerciseEntity entity = dtoToEntity(exerciseDto, null);
		exerciseRepository.save(entity);

		return entityToDTO(entity);

	}

	@Override
	public ExerciseDto update(Long id, ExerciseDto exerciseDto) {
		if (exerciseRepository.existsById(id)) {
			ExerciseEntity entity = dtoToEntity(exerciseDto, id);
			exerciseRepository.save(entity);
			return entityToDTO(entity);

		} else {
			LOG.error("error no se encontro ese id");
			return null;
		}

	}

	@Override
	public void delete(Long id) {

		LOG.debug("Borrando ejercicio con id {}", id);

		if (exerciseRepository.existsById(id)) {

			exerciseRepository.deleteById(id);

		} else {

			LOG.error("No se encontro el id {}", id);
		}
	}

	@Override
	public List<ExerciseDto> findByGroup(GroupEnum group) {
		List<ExerciseEntity> entities = exerciseRepository.findByGroup(group);

		return entitiesToDtos(entities);
	}

	@Override
	public List<ExerciseDto> findByMuscle(TargetMuscleEnum targetMuscle) {
		List<ExerciseEntity> entities = exerciseRepository.findByMuscle(targetMuscle);

		return entitiesToDtos(entities);

	}

	@Override
	public List<ExerciseDto> findByNameLike(String name) {
		List<ExerciseEntity> entities = exerciseRepository.findByNameLike(name);
		return entitiesToDtos(entities);
	}

	public void validarEjercicio(Long id, ExerciseEntity exerciseEntity) {

	}

	public List<ExerciseDto> entitiesToDtos(List<ExerciseEntity> entities) {
		List<ExerciseDto> dtos = new ArrayList<>();
		for (ExerciseEntity exerciseEntity : entities) {
			dtos.add(entityToDTO(exerciseEntity));

		}

		return dtos;
	}

	public ExerciseDto entityToDTO(ExerciseEntity exerciseEntity) {
		ExerciseDto exerciseDto = new ExerciseDto();

		exerciseDto.setName(exerciseEntity.getName());
		exerciseDto.setGroup(exerciseEntity.getGroup());
		exerciseDto.setDescripcion(exerciseEntity.getDescription());
		exerciseDto.setTargetMuscle(exerciseEntity.getMuscle());
		exerciseDto.setId(exerciseEntity.getId());

		return exerciseDto;
	}

	public ExerciseEntity dtoToEntity(ExerciseDto exerciseDto, Long id) {
		ExerciseEntity exerciseEntity = new ExerciseEntity();

		exerciseEntity.setName(exerciseDto.getName());
		exerciseEntity.setDescription(exerciseDto.getDescripcion());
		exerciseEntity.setGroup(exerciseDto.getGroup());
		exerciseEntity.setMuscle(exerciseDto.getTargetMuscle());
		exerciseEntity.setId(id);

		return exerciseEntity;
	}

}
