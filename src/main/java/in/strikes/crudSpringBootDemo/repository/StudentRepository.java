package in.strikes.crudSpringBootDemo.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import in.strikes.crudSpringBootDemo.entity.Student;


public interface StudentRepository extends JpaRepository<Student, Long> {
}
