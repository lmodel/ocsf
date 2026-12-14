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
  API events describe general API activities: create, read, update, delete and list.
**/
@Data
@EqualsAndHashCode(callSuper=false)
public class OcsfApiActivity extends OcsfApplicationEvent {

  private OcsfNetworkEndpoint dstEndpoint;
  private OcsfHttpRequest httpRequest;
  private OcsfHttpResponse httpResponse;
  private List<OcsfResourceDetails> resources;
  private OcsfNetworkEndpoint srcEndpoint;
  private OcsfTrace trace;


}