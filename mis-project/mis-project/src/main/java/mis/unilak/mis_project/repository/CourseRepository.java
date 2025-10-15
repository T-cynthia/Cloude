package mis.unilak.mis_project.repository;

import mis.unilak.mis_project.entity.Course;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CourseRepository extends JpaRepository<Course, Integer> {
}
