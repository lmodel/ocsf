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
  The AI Capability object describes a callable capability invoked by or on behalf of an AI system: a tool, a resource, or a prompt, in the sense of the Model Context Protocol (MCP) primitives. It records the invariant, advertised description of the capability - its identity, kind, provenance, declared contracts, and declared safety hints - not the per-call argument values or results, which are carried by the transport objects (e.g., <code>api.request.data</code> / <code>api.response.data</code>). The object is protocol-neutral: MCP is the motivating binding, but a framework-native function tool or a model provider's built-in tool populates the same shape, omitting the MCP-specific attributes. Distinguished from the <code>product</code> object, which describes the security product that generated the telemetry.
**/
@Data
@EqualsAndHashCode(callSuper=false)
public class OcsfAiCapability extends OcsfEntity {

  private OcsfFingerprint baselineFingerprint;
  private String cacheScope;
  private Integer cacheScopeId;
  private Integer cacheTtl;
  private OcsfFingerprint descFingerprint;
  private OcsfFingerprint inputSchemaFingerprint;
  private Boolean isDestructive;
  private Boolean isIdempotent;
  private Boolean isOpenWorld;
  private Boolean isReadonly;
  private String mimeType;
  private String namespace;
  private OcsfFingerprint outputSchemaFingerprint;
  private OcsfService service;
  private String source;
  private Integer sourceId;
  private String taskUid;
  private String transactionUid;
  private String transport;
  private Integer transportId;
  private String type;
  private Integer typeId;
  private String uri;
  private String version;


}