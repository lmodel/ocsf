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
  The DNS SOA (Start of Authority) object represents the RDATA of a Start of Authority resource record. It carries the authoritative parameters of a DNS zone, including the serial number used to coordinate zone transfers between primary and secondary name servers.
**/
@Data
@EqualsAndHashCode(callSuper=false)
public class OcsfDnsSoa extends OcsfObjectBase {

  private OcsfTimespan expireInterval;
  private OcsfTimespan minimumTtl;
  private String primaryServer;
  private OcsfTimespan refreshInterval;
  private String responsibleParty;
  private OcsfTimespan retryInterval;
  private Integer sequenceNumber;


}