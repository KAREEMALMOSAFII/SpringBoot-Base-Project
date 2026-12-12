package SpringBootStarterProject.SystemPackage.Repositories;

import SpringBootStarterProject.SystemPackage.Models.Client;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ClientRepository extends JpaRepository<Client, Integer> {

    Optional<Client> findByEmail(String email);

    Optional<Client> findClientByTheusername(String username);
}
