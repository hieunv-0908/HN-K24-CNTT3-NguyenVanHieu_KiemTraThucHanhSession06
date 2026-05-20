package re.hnk24cntt3_nguyenvanhieu_kiemtrathuchanhsession06.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import re.hnk24cntt3_nguyenvanhieu_kiemtrathuchanhsession06.model.entity.Student;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {

}
