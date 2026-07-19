package lk.ijse.SchoolManagementSystem.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RecordsRepository extends JpaRepository<lk.ijse.SchoolManagementSystem.entity.Record,Integer> {
}
