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
  The Related Event object describes an event or another finding related to a finding. It may or may not be an OCSF event. Using this class, a hierarchy of findings can be expressed when intermediate findings are themselves analyzed into a higher level finding. Typically these events or intermediate findings contribute to the parent finding via this finding's <code>analytic</code>. The full event or finding is referenced by the <code>uid</code> attribute, and summarized by other attributes of this object. The <code>observables</code> attribute can carry just the observables of the related event or finding, and the full event can be included in the <code>raw_data</code> attribute.<p><b>Note:</b> If the related event is a finding, <code>finding_info</code> should be populated with its <code>finding_info.uid</code> attribute equal to <code>uid</code>. That finding may also have related events.
**/
@Data
@EqualsAndHashCode(callSuper=false)
public class OcsfRelatedEvent extends OcsfObjectBase {

  private List<OcsfAttack> attacks;
  private Integer count;
  private Integer createdTime;
  private String createdTimeDt;
  private String desc;
  private OcsfFindingInfo findingInfo;
  private Integer firstSeenTime;
  private String firstSeenTimeDt;
  private List<OcsfKillChainPhase> killChain;
  private Integer lastSeenTime;
  private String lastSeenTimeDt;
  private Integer modifiedTime;
  private String modifiedTimeDt;
  private List<OcsfObservable> observables;
  private OcsfProduct product;
  private String productUid;
  private String rawData;
  private String riskDetails;
  private String riskLevel;
  private Integer riskLevelId;
  private Integer riskScore;
  private String severity;
  private Integer severityId;
  private String status;
  private List<OcsfKeyValueObject> tags;
  private String title;
  private List<OcsfTrait> traits;
  private String type;
  private Integer typeId;
  private String typeName;
  private Integer typeUid;
  private String uid;


}