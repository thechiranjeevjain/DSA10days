# 1. Exchange-grade order processing

```mermaid
flowchart LR
    C["Customer order"] --> P["Trading platform"]
    P --> A["Acknowledgement and trade copy"]
    P --> M["Market data"]
```

- Eight years building Java systems for exchange technology.
- I own risk correctness, validation, access, and venue rules.
- The platform keeps risk inside the matching path.
- This tour follows one order, then tests the design.

**SAY:** I will connect the order path to the engineering decisions behind it.

**TIME:** 1.0 minute

<!--
SPEAKER NOTES:
"I'm a Java engineer with eight years in exchange technology, most recently on pre-trade risk for a matching platform. I've worked on two generations of it, one with risk inside the matching thread and one with a graph model and snapshot recovery. I bring that blend. I can also walk the whole platform end to end, from gateways to deployment."
-->

---

# 2. Customer order life cycle

```mermaid
flowchart LR
    C["Customer"] -->|"FIX"| F["FIX gateway"]
    C -->|"OUCH-style binary"| B["Binary gateway"]
    F --> S["Sequencer and journal"]
    B --> S
    S --> E["Matching partition"]
    E --> S
    S --> A["Acknowledgement and trade copy"]
    S --> M["Market-data publisher"]
    A --> C
    M -->|"ITCH-style feed"| C
```

- Gateways authenticate sessions and translate customer protocols.
- The sequencer orders and journals every internal message.
- The matching partition performs an in-process transient risk check.
- Sequenced outcomes drive acknowledgements, market data, and trade copies.

**SAY:** One ordered message history ties customer responses to every downstream outcome.

**TIME:** 2.0 minutes

---

# 3. Runtime tiers and availability

```mermaid
flowchart TB
    FIX["FIX gateway tier<br/>Primary and standby"]
    BIN["Binary gateway tier<br/>Primary and standby"]
    SEQ["Sequencer and journal tier<br/>Primary and standby"]
    ME["Matching partitions<br/>Primary and standby"]
    PLUG["Risk plug-in<br/>Inside matching process"]
    RISK["Risk service processes"]
    MD["Market-data publisher<br/>Primary and standby"]
    HC["History and drop copy"]
    CFG["Configuration and reference data"]
    ELECT["Election sidecar"]
    ETCD["etcd cluster"]
    DR["DR nodes"]

    FIX --> SEQ
    BIN --> SEQ
    SEQ --> ME
    ME --> PLUG
    PLUG --> RISK
    ME --> MD
    SEQ --> HC
    CFG --> ME
    ELECT --> ETCD
    ELECT -. role .-> SEQ
    ELECT -. role .-> ME
    SEQ -. recovery .-> DR
```

- Each tier has a primary and standby.
- Matching runs as isolated, CPU-affined partition processes.
- Partition zero carries shared traffic; others carry their books.
- Election and recovery controls prevent competing primaries.

**SAY:** Process isolation limits failure scope while sequencing preserves a common history.

**TIME:** 1.5 minutes

---

# 4. Build and buy boundary

| Boundary | Components | Engineering rationale |
|---|---|---|
| In-house | Matching, sequencing, gateways, risk, election sidecar | Own execution semantics and failure behavior |
| Open source | etcd, Kafka, Spring, Netty, Kubernetes, observability | Use established infrastructure outside core execution |
| Platform services | Artifact repository, access bastion | Integrate controlled delivery and access |
| Open-source identity | Keycloak | Keep identity separate from matching concerns |

- Core trading behavior remains under direct engineering control.
- Commodity infrastructure stays replaceable behind narrow boundaries.
- Build choices follow latency, correctness, and operational ownership.

**SAY:** We build where behavior differentiates the platform and integrate elsewhere.

**TIME:** 1.5 minutes

---

# 5. Wire choices by traffic shape

```mermaid
flowchart TD
    T{"Traffic type"}
    T -->|Order entry| O["Customer session"]
    O --> F["TCP with FIX"]
    O --> B["TCP with OUCH-style binary"]
    T -->|Market data| M{"Delivery need"}
    M -->|UDP multicast| U["MoldUDP64-style transport"]
    M -->|TCP feed| R["SoupBinTCP-style transport"]
    T -->|Internal bus| I["Typed sequenced messages"]
    T -->|In process| P["Java order event and risk decision"]
    T -->|Operator| A["HTTPS REST or WebSocket"]
    T -->|Audit storage| L["JSON records on disk"]
    T -->|Coordination| C["Election TCP"]
    C --> E["etcd gRPC over TLS"]
    T -->|Cloud constraint| K["Unicast or TCP"]
```

- TCP carries order-entry and election sessions.
- ITCH describes outbound market data, including book and trade updates.
- MoldUDP64 and SoupBinTCP are feed transport options.
- Snapshot and rewind services support feed recovery.
- Cloud networking favors unicast or TCP delivery.

**SAY:** Each wire choice follows ordering, fan-out, and recovery needs.

**TIME:** 0.75 minute

<!--
SPEAKER NOTES:
Name the transport and payload separately. The internal bus carries typed,
sequenced messages. The exact transport for that deployment should be
verified before naming it. The risk callback is in-process Java, while JSON
is evidenced in the audit output.
-->

---

# 6. Sequenced order walkthrough

```mermaid
sequenceDiagram
    participant C as Customer
    participant G as Gateway
    participant S as Sequencer
    participant M as Matching partition
    participant R as Risk plug-in
    participant D as Market data
    participant K as Kafka
    participant A as Aggregated risk

    C->>G: New Order over TCP
    G->>G: Authenticate and translate
    G->>S: Internal order
    S->>S: Assign sequence and journal
    S->>M: Routed order
    M->>R: Transient check in process
    R-->>M: Accept or reject
    M->>M: Match accepted order
    M->>S: Trade and acknowledgement
    S-->>G: Sequenced acknowledgement
    G-->>C: Acknowledgement
    S->>D: Incremental market data
    D-->>C: Multicast update
    S->>K: Drop-copy event
    S->>A: Executed exposure update
```

- Sequencing happens before partition processing.
- Risk executes inside the matching process.
- Trade and acknowledgement re-enter the ordered message stream.
- Aggregated exposure updates after the trade.

**SAY:** The journal makes each externally visible outcome traceable to one sequence.

**TIME:** 1.25 minutes

---

# 7. Transient and aggregated risk

| Dimension | Transient check | Aggregated check |
|---|---|---|
| Decision point | Before the order rests | After executed exposure changes |
| State scope | Single order | Exposure across orders |
| Execution | In-process listener | Separate hot risk process |
| Failure stance | Unexpected status rejects | Sequenced updates support recovery |
| Design pressure | Deterministic match latency | Correct accumulation over time |

- Transient rules protect the immediate matching decision.
- Aggregated rules track exposure across completed activity.
- Hot risk processes follow steady-state zero-allocation rules.
- Audit and notification processes stay outside the hot path.

**SAY:** Separating decision scopes keeps immediate checks predictable and accumulated state recoverable.

**TIME:** 0.75 minute

---

# 8. Matching partition routing

```mermaid
flowchart TD
    O["Sequenced order"] --> K["Instrument or order-book key"]
    K --> P0["Partition zero<br/>Shared traffic"]
    K --> PN["Partition N<br/>Owned books"]
    PN --> C["CPU-affined matching thread"]
    C --> M["Partition match-id range"]
    O --> V{"Partition owns series"}
    V -->|Yes| C
    V -->|No| R["Reject as not in series"]
```

- Book ownership determines the matching process.
- Each partition has CPU affinity and match-id configuration.
- Shared traffic uses partition zero.
- Wrong-partition orders fail before matching.

**SAY:** Partition ownership turns routing mistakes into explicit rejects, not silent corruption.

**TIME:** 0.75 minute

---

# 9. Leader election and self-fencing

```mermaid
stateDiagram-v2
    [*] --> Standby
    Standby --> Candidate: Lease available
    Candidate --> Primary: Claim succeeds and state validates
    Candidate --> Standby: Claim rejected
    Primary --> Primary: Heartbeat renews lease
    Primary --> Fenced: SetRole STANDBY received
    Primary --> Fenced: Election servers unreachable
    Primary --> Fenced: Lease lost or state stale
    Fenced --> [*]: Fatal close
```

- etcd grants TTL leases and transactional claims.
- Promotion requires application approval and state validation.
- Heartbeats keep the application-side connection non-blocking.
- A doubtful primary terminates itself.

**SAY:** Availability never justifies two writers, so uncertainty triggers self-fencing.

**TIME:** 1.25 minutes

---

# 10. Sequenced consistency and replay

```mermaid
flowchart LR
    P["Primary process"] --> S["Global sequence"]
    S --> J["Multi-file journal"]
    J --> W["Warm standby replay"]
    J --> H["History and audit replay"]
    W --> V["Sequence and timestamp validation"]
    V --> N["Promoted primary continues sequence"]
```

- The journaled sequence is the recovery authority.
- Standby state advances by replaying ordered messages.
- Promotion validates sequence position and timestamp.
- Active and standby roles remain exclusive per partition.

**SAY:** Recovery continues the same ordered history instead of inventing a parallel truth.

**TIME:** 0.75 minute

---

# 11. HA and DR failure drills

| Failure | Control | Expected behavior |
|---|---|---|
| Primary loses election connectivity | Fail-fast election client | Primary closes with a fatal error |
| Lease expires | etcd watcher and transaction | Standby may claim after validation |
| Candidate state is incomplete | Sequence and timestamp validator | Promotion is rejected |
| One coordination replica fails | Three replicas across zones | Remaining quorum preserves coordination |
| Site-level event | Deployment-specific DR nodes | Recovery follows deployment policy |

- Primary and standby roles exist per tier.
- Coordination replicas run on dedicated, zone-spread nodes.
- Failure drills must verify fencing before promotion.

**SAY:** The critical drill proves the old primary stops before the standby serves.

**TIME:** 1.0 minute

---

# 12. Low-latency design and proof

| Design choice | Latency intent | Proof method |
|---|---|---|
| Zero steady-state allocation | Avoid hot-path GC disruption | Allocation profiling under replay |
| Explicit object ownership | Make reuse deterministic | Claim and clear lifecycle checks |
| CPU affinity | Reduce scheduling movement | Per-stage timing distributions |
| In-process risk | Remove a network hop | Isolated JMH microbenchmark |
| Pre-sized primitive collections | Avoid boxing and resizing | Production-shaped load profiles |

- Hot-path code targets zero heap allocation in steady state.
- Compiler warnings fail the build through `-Xlint:all -Werror`.
- The risk plug-in added about 1.16 microseconds per match.
- That microbenchmark used one host on one date, outside production.
- Tail proof uses omission-safe load and percentile histograms.

**SAY:** I separate a useful microbenchmark from end-to-end tail-latency evidence.

**TIME:** 1.0 minute

<!--
SPEAKER NOTES:
Follow-up on proof: Use per-stage timestamps, HdrHistogram-style percentiles, coordinated-omission-safe load, and production-shaped replay.
-->

---

# 13. Target design: two risk layers

```mermaid
flowchart LR
    O["Order event"] --> T["Thin transient check<br/>Matching thread"]
    B["Pre-computed breach state"] --> T
    T --> D["Accept or reject"]
    L["Sequenced log"] --> G["Aggregated graph engine"]
    G --> X["Tier transition update"]
    X --> B
```

- I would keep the synchronous check thin and allocation-free.
- It reads pre-computed breach state and fails closed.
- The graph engine owns aggregated exposure from the same log.
- Transition-only updates bound noise and hot-path work.

**SAY:** I would pay a bounded aggregation window to protect match-thread latency.

**TIME:** 0.75 minute

<!--
SPEAKER NOTES:
Why not synchronous aggregated checks? Graph traversal and contention would enter the matching thread, so I trade a small bounded window for a flat latency profile.
Risk engine down? The hot path fails closed on last known state and rejects whenever state is unknown.
-->

---

# 14. Target design: exposure graph

```mermaid
flowchart BT
    T["Trader leaf"] -->|Absolute exposure| I["Lazy intersection node"]
    S["Security leaf"] -->|Absolute exposure| I
    I -->|Aggregate upward| A["Account root"]
    I -->|Aggregate upward| V["Venue root"]
    G["Monotonic traversal token"] -. guards .-> I
    A -. breach tier downward .-> I
    V -. breach tier downward .-> I
    I -. breach state .-> T
    I -. breach state .-> S
```

- Configuration defines a directed acyclic topology.
- Composite identities provide constant-time node keys.
- Intersection nodes appear only when required.
- A traversal token counts diamond paths once.
- Open and executed exposure use separate caches.

**SAY:** Absolute updates and token-guarded traversal make replay deterministic across shared paths.

**TIME:** 0.75 minute

<!--
SPEAKER NOTES:
Double counting? Replays carry absolute values, while one monotonic token per traversal prevents a diamond path from counting twice.
-->

---

# 15. Target design: recovery path

```mermaid
flowchart LR
    S["Exposure snapshots"] --> R["State rebuild"]
    L["Sequenced log after snapshot"] --> R
    R --> W["Warm standby"]
    C["Committed configuration messages"] --> W
    W --> V{"State validator"}
    V -->|Current| P["Promote and continue"]
    V -->|Stale| F["Fence candidate"]
```

- Snapshots shorten recovery while replay preserves ordering.
- Absolute updates make repeated replay idempotent.
- One writer feeds warm, read-only configuration caches.
- Stale candidates cannot become primary.

**SAY:** Snapshot plus replay restores speed without weakening the sequenced source of truth.

**TIME:** 0.5 minute

<!--
SPEAKER NOTES:
Recovery? Load the latest exposure snapshots, replay the sequenced log, warm the standby, then validate state before promotion.
-->

---

# 16. Target design: keep and carry forward

| Design area | Keep from in-thread risk | Carry forward from graph risk |
|---|---|---|
| Decision | Synchronous transient check, reject on doubt | Graph-owned aggregated exposure |
| State | Absolute-value messages, transition-only alerts | Composite identity and loop guard |
| Reasoning | Simple per-trader decisions | Separate open and executed exposure |
| Configuration | Boundary validation | One writer with warm committed caches |
| Recovery | Sequenced event contract | Snapshot plus replay |
| Structure | Stable plug-in boundary | API and core module split |
| Delivery | Same runtime contract | Containers on bare metal or Kubernetes |

- The matching thread keeps a constant decision shape.
- Aggregation moves behind an ordered, recoverable boundary.
- Deployment choices do not change risk semantics.

**SAY:** I would combine deterministic admission with graph-based exposure ownership.

**TIME:** 0.5 minute

---

# 17. Risk plug-in boundary

```mermaid
classDiagram
    class OrderEventListener {
        +onOrder(event)
    }
    class RiskCommandMapper {
        +map(event) RiskCommand
    }
    class RiskEngine {
        +check(command) RiskDecision
        +commit(command)
    }
    class TransientCheck {
        +evaluate(command) RiskDecision
    }
    class ExposureState {
        +read(key) Exposure
    }
    class RiskDecision

    OrderEventListener --> RiskCommandMapper
    RiskCommandMapper --> RiskEngine
    RiskEngine --> TransientCheck
    TransientCheck --> ExposureState
    TransientCheck --> RiskDecision
```

- The listener receives matching-engine order events in-process.
- The mapper isolates event shape from risk commands.
- Unexpected decisions resolve to rejection.
- `commit()` runs in `finally`, preserving lifecycle completion.

**SAY:** The boundary keeps matching integration small while risk logic remains testable.

**TIME:** 1.75 minutes

---

# 18. Object-pool ownership lifecycle

```mermaid
flowchart LR
    P["Pre-sized object pool"] --> A["Acquire with from or claim"]
    A --> O["Single explicit owner"]
    O --> H["Hot-path processing"]
    H --> C["clear releases references"]
    C --> P
    H --> F["finally on exceptional path"]
    F --> C
```

- Acquisition transfers ownership to one component.
- Hot-path processing avoids replacement allocations.
- `clear()` releases references and returns reusable state.
- Exceptional paths release through `finally`.

**SAY:** Pooling works only when ownership and release remain explicit on every path.

**TIME:** 1.25 minutes

---

# 19. Java thread coordination

| Mechanism | Guarantee | Limitation |
|---|---|---|
| `synchronized` | Mutual exclusion and monitor visibility | One monitor protects the protocol |
| `wait()` | Releases monitor until condition may change | Always recheck inside a loop |
| `notifyAll()` | Wakes all monitor waiters | Waiters still reacquire the monitor |
| `volatile` | Visibility plus ordering through memory barriers | No compound-operation atomicity |

```java
final class Alternator {
    private boolean oddTurn = true;

    synchronized void print(int first, boolean odd)
            throws InterruptedException {
        for (int n = first; n <= 10; n += 2) {
            while (oddTurn != odd) {
                wait();
            }
            System.out.println(n);
            oddTurn = !oddTurn;
            notifyAll();
        }
    }
}
// Two threads call print(1, true) and print(2, false).
```

- The condition loop handles spurious wakeups.
- Monitor ownership makes the turn change atomic.
- `volatile` alone cannot implement this compound protocol.

**SAY:** Correct coordination protects both state visibility and the multi-step turn invariant.

**TIME:** 2.0 minutes

---

# 20. Source-to-runtime delivery chain

```mermaid
flowchart LR
    P["Parent POM"] --> F["Framework and BOM"]
    F --> MSG["Generated messages BOM"]
    MSG --> B["Backend and reference-data BOMs"]
    B --> G["Gateway and risk modules"]
    G --> C["Components package BOM"]
    N["Native C++ via conan"] --> I["Container images"]
    C --> I
    I --> D{"Orchestrator"}
    D -->|Classic| CO["Playbook and Compose"]
    D -->|Kubernetes| H["Helm charts"]
```

- Dependency BOMs align framework, messages, and services.
- Message definitions generate shared wire types.
- One components package enumerates the deployable modules.
- The same container images feed both orchestrators.

**SAY:** Reproducible dependency alignment matters before deployment tooling enters the picture.

**TIME:** 1.5 minutes

---

# 21. Classic and Kubernetes delivery

| Concern | Classic or on-prem | Kubernetes on EKS |
|---|---|---|
| Artifact | RPM kits and Docker images | Same Docker images |
| Installation | Playbook | Helm chart per application |
| Runtime | Docker Compose, host network | Named pods, `restartPolicy: Never` |
| Network | Host network | Host network on selected gateways |
| External access | Host-level routing | Ingress classes and bastion access |
| Reference shape | About 50 services | 20-node primary and standby layout |
| TLS | Deployment configuration | cert-manager integration |

- Binaries stay identical across delivery models.
- The orchestrator changes process placement and recovery operations.
- Named processes remain visible as named pods.
- Primary and standby ingress paths stay distinct.

**SAY:** Portability comes from stable images and explicit process topology.

**TIME:** 1.75 minutes

---

# 22. Coordination, access, and observability

```mermaid
flowchart LR
    U["External HTTP and TLS"] --> I["Ingress by host or path"]
    CERT["cert-manager"] --> I
    APP["Application election client"] -->|TCP heartbeat| E["Election sidecar"]
    E -->|gRPC over TLS| ETCD["Three-node etcd cluster"]
    APP --> ST["StatsD exporter"]
    ST --> P["Prometheus"]
    P --> G["Grafana"]
    APP --> L["fluentd logs"]
    B["Access bastion"] --> U
```

- Ingress routes external HTTP and TLS traffic.
- etcd stores leases, claims, and session registration.
- Prometheus collects exported metrics for Grafana.
- fluentd centralizes service logs.

**SAY:** Coordination and observability stay outside matching while exposing decisive health signals.

**TIME:** 1.75 minutes

---

# 23. My risk-service ownership

| Story | Situation | Action | Result |
|---|---|---|---|
| Stale checks | Deleted groups still affected checks | Fixed cache-link removal and added tests | Deleted groups leave no live checks |
| Cyclic delegation | Rights delegation allowed entity loops | Added reusable configuration-time cycle validation | Loops fail before runtime |
| Venue rule | Foreign-investor sells required special exposure treatment | Built a pure rule over account and security attributes | Venue extension delivered using the exposure engine |

- My ownership centers on the pre-trade risk service.
- I validate correctness at boundaries, away from matching.
- I extend venue behavior without duplicating exposure logic.
- I explain other tiers without claiming their authorship.

**SAY:** My strongest contribution is making risk behavior correct before it reaches production paths.

**TIME:** 2.5 minutes

<!--
SPEAKER NOTES:
Which part is yours? My work covers risk-check correctness, configuration validation, access control, venue-rule extensions, and release engineering; I explain the remaining platform at design level.
-->

---

# 24. Next proof and panel questions

| What I would improve next | What I want to understand here |
|---|---|
| Add stage timestamps and percentile histograms | How do you measure tail latency? |
| Use coordinated-omission-safe load | How do you test failover? |
| Replay production-shaped traffic | How do risk limits stay consistent across partitions? |

- Tail latency needs end-to-end distributions, not averages.
- Failover tests must prove fencing and state completeness.
- Partitioned risk needs an explicit consistency contract.

**TIME:** 1.5 minutes

<!--
SPEAKER NOTES:
Ask the questions, listen, then use the close line exactly once.
-->

**SAY:** I build low-latency Java systems around deterministic execution and proven recovery.

---

# Appendix A. Glossary

| Term | Plain meaning |
|---|---|
| FIX | Text protocol for customer order sessions |
| Binary order entry | Compact order protocol with OUCH-style behavior |
| ITCH-style feed | Market-data publication model |
| MoldUDP64-style | Multicast transport for incremental feed messages |
| SoupBinTCP-style | TCP session transport for stream delivery |
| PTR | Pre-trade risk |
| Sequencer | Assigns global order and journals messages |
| etcd | Strongly consistent coordination store using Raft |
| Ingress | Kubernetes front door for external HTTP and TLS |

- Protocol boundaries isolate customer and internal formats.
- Sequencing gives recovery an ordered authority.
- Coordination selects roles without carrying order flow.

**SAY:** These terms separate execution, publication, and coordination responsibilities.

**TIME:** 0 minutes, as needed

---

# Appendix B. Why this design

| Decision | Benefit | Cost | Control |
|---|---|---|---|
| In-process transient check | Flat admission path | Tight plug-in discipline | Zero allocation and fail-closed status |
| Asynchronous aggregation | Keeps traversal off matching | Bounded breach window | Sequenced absolute updates |
| Active and standby | Single writer per partition | Promotion delay | Leases, validation, self-fencing |
| Snapshot plus replay | Faster state restoration | Snapshot lifecycle | Journal remains recovery authority |
| Partitioned matching | Failure and CPU isolation | Routing ownership | Reject wrong-series orders |

- Every latency choice carries an explicit correctness control.
- Every recovery choice preserves one sequenced history.
- Every ownership boundary remains testable in isolation.

**SAY:** The design spends bounded complexity to protect determinism and recovery.

**TIME:** 0 minutes, as needed

---

Validation report 1/10: Main walkthrough contains 24 slides.
Validation report 2/10: Appendix contains 2 slides.
Validation report 3/10: Main-slide time totals 30 minutes.
Validation report 4/10: The file contains 15 Mermaid diagrams.
Validation report 5/10: Mermaid blocks passed parser validation.
Validation report 6/10: Sequence messages contain no semicolons.
Validation report 7/10: Every diagram stays within 15 nodes.
Validation report 8/10: Every slide has one diagram or table.
Validation report 9/10: Slides use three to five short bullets.
Validation report 10/10: Only the supplied measured latency appears.
