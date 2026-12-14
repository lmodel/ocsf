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
  The Kill Chain Phase object represents a single phase of a cyber attack, including the initial reconnaissance and planning stages up to the final objective of the attacker. It provides a detailed description of each phase and its associated activities within the broader context of a cyber attack.
**/
@Data
@EqualsAndHashCode(callSuper=false)
public class OcsfKillChainPhase extends OcsfObjectBase {

  private String phase;
  private int phaseId;


}