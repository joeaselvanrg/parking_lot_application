package com.parking.App.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.parking.App.entity.Floor;

@Repository
public interface FloorRepository extends JpaRepository<Floor, Long>{
	

}

