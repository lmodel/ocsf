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
  Container for per-operation outcome scalars contributed by the <code>ai_operation</code> profile. Holds outcomes reported by the model or agent runtime, such as why a completion stopped or the result of a permission check, so they do not proliferate as discrete attributes at the event root. Additional outcome attributes may be added to this object in later versions.
**/
@Data
@EqualsAndHashCode(callSuper=false)
public class OcsfAiStatus extends OcsfObjectBase {

  private String permissionResult;
  private Integer permissionResultId;
  private String stopReason;
  private Integer stopReasonId;


}