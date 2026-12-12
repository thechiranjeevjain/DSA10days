# Whole-Platform Interview Presentation Guide

> Private preparation note. Present the generic architecture, not internal names.

## Recommendation

Use the interview-safe runtime map as the primary architecture diagram. Do not
open with a literal merger of every source diagram. A complete union would mix
the business path, risk processing, high availability, storage, build tooling,
and deployment in one unreadable picture.

Present the system in layers:

1. Whole-platform runtime map.
2. End-to-end order sequence.
3. Pre-trade and aggregated-risk design.
4. High availability and recovery.
5. Build and deployment.

The main diagram should answer four questions:

- How does an order enter?
- Where does matching happen?
- Where does pre-trade risk execute?
- How do the remaining processes communicate?

## Main interview-safe architecture diagram

```mermaid
flowchart TB
    subgraph USERS["Customer side"]
        TRADER["Trader or member"]
        OPERATOR["Operator or risk officer"]
    end

    subgraph EDGE["Edge and customer protocols"]
        GATEWAYS["Order gateways<br/>FIX and OUCH-style binary"]
        MARKET["Market-data publisher<br/>ITCH-style feed"]
        ACCESS["Web and REST access tier"]
    end

    subgraph CORE["Matching engine JVM"]
        ENGINE["Matching engine"]
        PLUGIN["In-process pre-trade risk plug-in"]
    end

    BUS{{"Sequenced message bus<br/>Ordering, journal, replay, partitions"}}

    subgraph RISK["Risk service JVMs"]
        AGG["Aggregated risk engine<br/>Post-trade exposure"]
        CONFIG["Risk configuration<br/>Limits and validation"]
        HISTORY["History and snapshots"]
        AUDIT["Audit and notifications"]
    end

    REFDATA[("Reference data")]
    EVENTS["Drop copy and downstream events"]
    CONTROL["Platform control plane<br/>Election, coordination, deployment"]

    TRADER -->|"FIX or OUCH-style order"| GATEWAYS
    GATEWAYS -->|"Internal order"| ENGINE
    ENGINE <-->|"Pre-match check in-process"| PLUGIN
    ENGINE -->|"Market-data events"| MARKET
    MARKET -->|"ITCH-style market data"| TRADER

    ENGINE ==>|"Sequenced orders, trades and acknowledgements"| BUS
    BUS --> AGG
    BUS --> HISTORY
    BUS --> EVENTS

    CONFIG <-->|"Committed configuration"| BUS
    AGG -->|"Breach state and control commands"| BUS
    BUS --> PLUGIN
    AGG --> AUDIT

    OPERATOR -->|"Browser or API"| ACCESS
    ACCESS --> BUS

    REFDATA --> ENGINE
    REFDATA --> CONFIG

    CONTROL -.-> GATEWAYS
    CONTROL -.-> ENGINE
    CONTROL -.-> AGG
```

## Financial protocols

| Protocol | Role in the architecture |
|---|---|
| [FIX](https://fixtrading.org/standards/) | Electronic trading messages. At the order gateway, it carries order entry and execution reports. |
| [OUCH](https://www.nasdaqtrader.com/Trader.aspx?id=OUCH) | Binary order entry and order status updates. |
| [ITCH](https://www.nasdaqtrader.com/content/technicalsupport/specifications/dataproducts/NQTVITCHSpecification_5.0.pdf#page=2) | Outbound market data, including order-book and trade updates. |
| [SoupBinTCP](https://www.nasdaqtrader.com/content/technicalsupport/specifications/dataproducts/NQTVITCHSpecification_5.0.pdf#page=2) | TCP session transport used as an option for delivering an ITCH feed. |
| [MoldUDP64](https://www.nasdaqtrader.com/Trader.aspx?id=FeedMIPS) | UDP multicast transport used as an option for delivering sequenced ITCH updates. |

Feed transports depend on the venue and feed. The protocol names describe
the external interfaces. The internal sequencer uses its own message format.

### Transport and payload by hop

| Hop | Connection or transport | Payload |
|---|---|---|
| Member ↔ order gateway | TCP session | FIX messages or binary OUCH orders and status updates |
| Market-data publisher → members | SoupBinTCP over TCP or MoldUDP64 over UDP multicast, depending on the feed | ITCH market-data messages. Multicast distributes a feed to subscribed receivers. |
| Gateways, matching and risk ↔ sequenced bus | Inter-process messaging. Confirm the transport for the deployment before naming it. | Typed internal orders, acknowledgements, trades and risk messages |
| Matching engine ↔ pre-trade risk plug-in | Same JVM, in-process call | Java order event in, risk decision out |
| Operator ↔ risk API / UI | REST over HTTPS with JWT auth, or a WebSocket session for the UI | Risk commands, configuration and UI updates. The exact body or frame encoding is unverified. |
| Election client ↔ sidecar | TCP | Heartbeats and role messages |
| Sidecar ↔ coordination store | gRPC over TLS | etcd lease and coordination requests. The [etcd v3 gRPC API](https://etcd.io/docs/v3.6/dev-guide/api_grpc_gateway/) uses Protocol Buffer messages. |
| Drop-copy producer → broker | [Kafka protocol over TCP](https://kafka.apache.org/38/design/protocol/#network) | Trade-event records. The application payload encoding is unverified. |
| Audit service → audit files | Local file write | Rolling JSON audit records |

TCP and UDP describe transport. gRPC defines the remote calls to etcd, TLS
secures the link, and Protobuf encodes the request and response messages.
Raft is etcd's consensus algorithm. The Java order event is an in-process
object, while the audit service writes JSON to disk. A JWT is an
authentication token.

## Two-sentence answer

> Orders enter through the gateways to the matching engine, which calls the
> risk plug-in in-process before matching. Everything else, including
> post-trade risk, history, drop copy and the operator tier, hangs off a
> sequenced message bus.

## Ninety-second walkthrough

### 1. Customer entry

> Customers enter through either a text-based FIX gateway or an OUCH-style
> binary order-entry gateway. Those gateways own the external sessions, authenticate
> the customer, and translate orders into the platform's internal format.

### 2. Latency-sensitive execution path

> The order reaches the matching engine, where the pre-trade risk plug-in runs
> in-process before matching. That avoids a network round trip on the
> latency-sensitive decision path, and unexpected risk states fail closed.

### 3. Sequenced backplane

> The matching outcome returns to the sequenced message bus. The bus establishes
> message order, journals the stream, and gives the other processes a
> recoverable source of events.

### 4. Downstream processing

> Market data returns to customers, while post-trade exposure, history, drop
> copy, audit, and notifications process the sequenced outcomes outside the
> matching thread. Operators use the web or API tier rather than connecting
> directly to the internal bus.

Stop after the fourth step and let the interviewer choose the next level of
detail.

## Why this is the primary diagram

The diagram exposes the engineering distinctions that matter in a low-latency
Java interview:

- Synchronous work versus asynchronous work.
- In-process calls versus network hops.
- Matching-thread responsibilities versus downstream processing.
- The ordered source of truth.
- Configuration flow versus transaction flow.
- Hot-path isolation.
- Recovery boundaries.
- Customer protocols versus internal messaging.

It also keeps the main discussion on design judgement instead of internal
implementation names.

## How the supplied diagrams map into the presentation

| Supplied view | Use in the interview |
|---|---|
| Whole-platform runtime map | Primary architecture slide |
| ASCII big-picture map | Private study reference |
| Detailed runtime Mermaid map | Source for runtime follow-ups |
| Build and release map | Delivery follow-up slide |
| Internal communication and HA map | Recovery follow-up slide |

The primary diagram consolidates the overlapping runtime content. It does not
place every build, deployment, storage, sidecar, and failover node on the same
canvas.

## Follow-up routing

| Interviewer asks about | Open or draw next |
|---|---|
| Exact order processing | Order sequence diagram |
| Risk latency | In-process plug-in and allocation discipline |
| Aggregated limits | Risk layers and exposure graph |
| Double counting | Absolute updates and traversal token |
| Recovery | Snapshot, journal replay, and state validation |
| Split brain | Election leases and self-fencing |
| Deployment | Classic versus Kubernetes comparison |
| Messaging alternatives | Sequencer trade-offs and alternatives |
| Personal ownership | Risk-service contribution stories |

## Three-level presentation structure

```text
Level 1: Whole-platform runtime map
    Customer -> gateway -> matching and risk -> sequenced bus -> services

Level 2: Critical engineering paths
    Order sequence
    Risk decision path
    Recovery and failover

Level 3: Operational implementation
    Build and packaging
    On-premises versus Kubernetes
    Coordination, storage, and observability
```

Present one simple system model first. Reveal additional detail only when it
answers the interviewer's question.

## Keep off the presentation diagram

Do not show or volunteer:

- Internal repository names.
- Internal process prefixes.
- Hostnames or pod names.
- Port numbers.
- Message-topic names.
- Configuration keys.
- Ticket identifiers.
- Customer names.
- Certificate durations.
- Build-pipeline implementation names.
- Every primary and standby process.
- Every database or infrastructure utility.

Keep those details in private study material. They do not strengthen the first
architecture explanation.

## Final presentation decision

- Use the generic runtime diagram as the primary architecture slide.
- Do not use a literal five-diagram merger as the opening view.
- Keep build, deployment, and high-availability diagrams for follow-ups.
- Use detailed internal diagrams only for private preparation.
