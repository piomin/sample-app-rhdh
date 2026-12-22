package pl.piomin.services.repository;

import org.springframework.data.repository.ListCrudRepository;
import pl.piomin.services.domain.Person;

public interface PersonRepository extends ListCrudRepository<Person, Long> {
}
