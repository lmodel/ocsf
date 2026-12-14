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
  DNS Zone Transfer Activity events report the bulk replication of a DNS zone between name servers, as seen on the network. This includes full transfers (AXFR), incremental transfers (IXFR), and change notifications (NOTIFY). Unlike <code>DNS Activity</code>, which reports per-name queries and answers, this class captures whole-zone semantics: SOA serials, the records that make up the zone, and the multi-message streams that carry them.
**/
@Data
@EqualsAndHashCode(callSuper=false)
public class OcsfDnsZoneTransferActivity extends OcsfNetworkEvent {

  private List<OcsfDnsResourceRecord> authority;
  private OcsfDnsSection dnsAdditional;
  private String dnsZone;
  private Integer numRecords;
  private String rcode;
  private Integer rcodeId;
  private List<OcsfDnsResourceRecord> records;
  private OcsfDnsSoa soa;
  private Integer transactionId;
  private String transferType;
  private Integer transferTypeId;
  private OcsfDnsSoa updatedSoa;


}