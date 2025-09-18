package edu.cit.sambrana.aarontimothy.campusequipmentloan.repository;

import edu.cit.sambrana.aarontimothy.campusequipmentloan.model.Equipment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.util.List;

public interface EquipmentRepository extends JpaRepository<Equipment, Long> {

    // Return only available equipment
    List<Equipment> findByAvailabilityTrue();

    // Optional: dynamically check active loans
    @Query("SELECT e FROM Equipment e WHERE e.id NOT IN " +
            "(SELECT l.equipment.id FROM Loan l WHERE l.status = 'ACTIVE')")
    List<Equipment> findAvailableEquipment();
}
