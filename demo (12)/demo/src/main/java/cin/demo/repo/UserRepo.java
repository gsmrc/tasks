package cin.demo.repo;

import cin.demo.model.User;
import org.springframework.data.domain.Page;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.domain.Pageable;


public interface UserRepo extends JpaRepository<User,Long> {
    Page findAll(Pageable pageable);
}
