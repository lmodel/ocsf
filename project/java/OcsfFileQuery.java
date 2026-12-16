package example;

/* metamodel_version: 1.12.0 */
/* version: 1.10.0 */
import java.net.URI;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.ZonedDateTime;
import java.util.List;
import lombok.*;

/**
  File Query events report information about files that are present on the system.
**/
@Data
@EqualsAndHashCode(callSuper=false)
public class OcsfFileQuery extends OcsfDiscoveryResultEvent {

  private OcsfFile file;


}