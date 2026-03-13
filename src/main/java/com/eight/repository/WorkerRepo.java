package com.eight.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.eight.entity.Worker;

@Repository
public interface WorkerRepo extends JpaRepository<Worker, Integer>
{
	public Optional<Worker> findByUsername(String name);
}
