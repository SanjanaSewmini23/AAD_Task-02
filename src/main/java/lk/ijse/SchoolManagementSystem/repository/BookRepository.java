package lk.ijse.SchoolManagementSystem.repository;

import lk.ijse.SchoolManagementSystem.entity.Book;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookRepository extends JpaRepository<Book,Integer> {
}
