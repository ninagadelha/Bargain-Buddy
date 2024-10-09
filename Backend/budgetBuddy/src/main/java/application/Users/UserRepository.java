package application.Users;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.transaction.annotation.Transactional;


public interface UserRepository extends JpaRepository<User, Long> {
    User findById(int id);

    int findIdByName(String username);

    User findByName(String username);

    @Transactional
    void deleteByName(String username);

    boolean existsByName(String name);
}
