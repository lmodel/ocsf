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
  The Physical Site object describes a physical site, such as a campus, facility, or property, as defined by the reporting organization, and the location within it where the activity occurred: the building, the floor, and the site zone.
**/
@Data
@EqualsAndHashCode(callSuper=false)
public class OcsfPhysicalSite extends OcsfEntity {

  private String building;
  private String floor;
  private OcsfSiteZone siteZone;


}