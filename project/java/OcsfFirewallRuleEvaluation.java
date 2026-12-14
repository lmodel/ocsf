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
  The Security Control Rule Evaluation object describes a reported evaluation of a security control rule, including its properties, match context, and action and disposition. The action and disposition apply to this evaluation and do not imply the event-level outcome.
**/
@Data
@EqualsAndHashCode(callSuper=false)
public class OcsfFirewallRuleEvaluation extends OcsfFirewallRule {

  private String action;
  private Integer actionId;
  private String disposition;
  private Integer dispositionId;


}