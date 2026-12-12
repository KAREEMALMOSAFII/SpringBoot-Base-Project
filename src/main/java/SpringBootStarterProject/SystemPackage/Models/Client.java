package SpringBootStarterProject.SystemPackage.Models;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.ToString;
import lombok.experimental.SuperBuilder;

/** Concrete application user. Extend {@link BaseUser} for other roles. */
@Entity
@Table(name = "clients")
@SuperBuilder
@NoArgsConstructor
@ToString(callSuper = true)
@EqualsAndHashCode(callSuper = true)
public class Client extends BaseUser {
}
