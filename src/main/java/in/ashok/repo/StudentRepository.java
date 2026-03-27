package in.ashok.repo;

import org.springframework.data.repository.CrudRepository;

import in.ashok.entity.Student;

public interface StudentRepository extends CrudRepository<Student, Integer> {

}
