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
  The Wireless Network object describes an IEEE 802.11 wireless link: the identity of the network, the radio parameters it operates on, and the security negotiated for it.
**/
@Data
@EqualsAndHashCode(callSuper=false)
public class OcsfWifi extends OcsfObjectBase {

  private String accessPointStatus;
  private Integer accessPointStatusId;
  private String band;
  private Integer bandId;
  private String bssid;
  private Integer channelNumber;
  private String cipher;
  private Float dataRate;
  private Boolean isAccessPointOnWiredNetwork;
  private Integer noiseFloor;
  private Integer rssi;
  private String securityProtocol;
  private Integer securityProtocolId;
  private Integer signalNoiseRatio;
  private Integer signalStrength;
  private String ssid;
  private String standard;


}