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
  The Security Control profile describes the action and disposition reported by a security control for the activity or finding represented by an event. It applies when a control observes or intervenes, including access control, malware detection, policy enforcement, network proxy, intrusion detection, firewall, and data protection. Event-level action and disposition describe the reported outcome. The <code>firewall_rule</code> attribute identifies the rule associated with that outcome, when known, and <code>additional_firewall_rules</code> records other rule evaluations with their own actions and dispositions. If the control detected a security violation and the action or disposition is alertable, the <code>is_alert</code> flag may be set to <code>true</code>.
**/
@Data
@EqualsAndHashCode(callSuper=false)
public class OcsfSecurityControlProfile  {

  private String action;
  private Integer actionId;
  private List<OcsfFirewallRuleEvaluation> additionalFirewallRules;
  private List<OcsfAttack> attacks;
  private List<OcsfAuthorization> authorizations;
  private String confidence;
  private Integer confidenceId;
  private Integer confidenceScore;
  private String disposition;
  private Integer dispositionId;
  private OcsfFirewallRule firewallRule;
  private Boolean isAlert;
  private List<OcsfMalware> malware;
  private OcsfMalwareScanInfo malwareScanInfo;
  private OcsfPolicy policy;
  private String riskDetails;
  private String riskLevel;
  private Integer riskLevelId;
  private Integer riskScore;


}