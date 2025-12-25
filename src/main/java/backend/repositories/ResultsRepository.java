package backend.repositories;

import backend.domain.*;
import io.micronaut.data.annotation.Repository;
import io.micronaut.data.jpa.repository.JpaRepository;
import jakarta.transaction.Transactional;
import java.util.List;

@Repository()
public interface ResultsRepository extends JpaRepository<Results, Long>{
    //получение всех результатов
    List<Results> findByUserOrderByTimeCheckDesc(Users user);

    //удаление всех результатов
    @Transactional
    void deleteByUser(Users user);
}
