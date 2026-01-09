package lu.cnfpcfullstackdev.tfl_api.repository;
 
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import lu.cnfpcfullstackdev.tfl_api.entity.TflUser;
import lu.cnfpcfullstackdev.tfl_api.entity.UserRole;
 
@Repository
public interface TflUserRepository extends JpaRepository<TflUser, Long> {

    Optional<TflUser> findByUserName(String userName);

    Optional<TflUser> findByEmail(String email);

    boolean existsByUserName(String userName);

    boolean existsByEmail(String email);

    List<TflUser> findByRole(UserRole role);
}