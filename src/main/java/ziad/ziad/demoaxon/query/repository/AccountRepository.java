package ziad.ziad.demoaxon.query.repository;

import ziad.ziad.demoaxon.query.entities.Account;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AccountRepository extends JpaRepository<Account, String> {
}
