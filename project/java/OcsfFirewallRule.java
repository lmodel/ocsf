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
  The Security Control Rule object describes a rule used by a security control to observe activity, detect threats or policy violations, or enforce security policy. It includes the rule's identity, configuration, and match context. Examples of security controls include firewalls, intrusion detection and prevention systems, network proxies, and endpoint protection systems.
**/
@Data
@EqualsAndHashCode(callSuper=false)
public class OcsfFirewallRule extends OcsfRule {

  private String condition;
  private Integer duration;
  private List<String> matchDetails;
  private String matchLocation;
  private Integer rateLimit;
  private String sensitivity;


}