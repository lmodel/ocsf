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
  The Site Zone object describes a site zone: a defined area within a physical site that shares a common security posture, such as a perimeter, a public lobby, or a restricted area. It is distinct from the <code>zone</code> attribute, which describes a network zone.
**/
@Data
@EqualsAndHashCode(callSuper=false)
public class OcsfSiteZone extends OcsfEntity {

  private Boolean isArmed;
  private String type;
  private Integer typeId;


}