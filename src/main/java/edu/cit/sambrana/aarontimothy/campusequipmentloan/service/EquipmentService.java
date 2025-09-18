package edu.cit.sambrana.aarontimothy.campusequipmentloan.service;

import edu.cit.sambrana.aarontimothy.campusequipmentloan.model.Equipment;
import edu.cit.sambrana.aarontimothy.campusequipmentloan.repository.EquipmentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EquipmentService {
    private final EquipmentRepository equipmentRepository;

    public EquipmentService(EquipmentRepository equipmentRepository) {
        this.equipmentRepository = equipmentRepository;
    }

    public List<Equipment> getAllEquipment() {
        return equipmentRepository.findAll();
    }

    public Equipment createEquipment(Equipment equipment) {
        return equipmentRepository.save(equipment);
    }
}
