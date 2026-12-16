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
  Peripheral Device Query events report information about peripheral devices.
**/
@Data
@EqualsAndHashCode(callSuper=false)
public class OcsfPeripheralDeviceQuery extends OcsfDiscoveryResultEvent {

  private OcsfPeripheralDevice peripheralDevice;


}