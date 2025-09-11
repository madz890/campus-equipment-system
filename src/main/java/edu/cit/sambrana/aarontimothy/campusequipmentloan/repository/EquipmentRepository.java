package edu.cit.sambrana.aarontimothy.campusequipmentloan.repository;

import edu.cit.sambrana.aarontimothy.campusequipmentloan.model.Equipment;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EquipmentRepository extends JpaRepository<Equipment, Long> {
}