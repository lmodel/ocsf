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
  The Network Connection Information object describes characteristics of a network communication at the OSI Network Layer, such as ICMP and ICMPv6, or the OSI Transport Layer, such as TCP and UDP. Despite its name, the object is not limited to connection-oriented protocols: it also describes connectionless exchanges such as UDP and ICMP.
**/
@Data
@EqualsAndHashCode(callSuper=false)
public class OcsfNetworkConnectionInfo extends OcsfObjectBase {

  private String boundary;
  private Integer boundaryId;
  private String communityUid;
  private String direction;
  private int directionId;
  private String flagHistory;
  private Integer icmpCode;
  private Integer icmpType;
  private Integer icmpUid;
  private String protocolName;
  private Integer protocolNum;
  private String protocolVer;
  private Integer protocolVerId;
  private OcsfSession session;
  private Integer tcpFlags;
  private String uid;


}