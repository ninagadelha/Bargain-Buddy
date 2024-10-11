package application.Users;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.transaction.annotation.Transactional;


public interface UserRepository extends JpaRepository<User, Long> {
    User findById(int id);

    int findIdByName(String name);

    User findByName(String name);

    @Transactional
    void deleteByName(String name);

    @Transactional
    void deleteById(int id);

    boolean existsByName(String name);
}
