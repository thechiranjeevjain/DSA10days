# Wells Fargo L1 · the study route until the interview

Create a fresh [Java interview session](../../../../../interview-sessions/README.md) and run Main in IntelliJ. Use that window for the coding reps below. Start with your project explanation, Team Formation and the two-order exposure race.

The recruiter emphasized electronic trading, hands-on coding and problem-solving. The supplied JD names multithreaded Java, exchange connectivity, low-latency diagnosis and messaging. Prepare a project walkthrough that you can defend with specific examples of your own work. Use the confirmed calendar event for the time and joining details.

[Practice blocks](#practice-blocks) · [Study order](#ranked-study-order) · [Assessment replay](#live-assessment-replay) · [Résumé defense](#résumé-defense) · [Recall and coding](#what-to-recall-and-what-to-code) · [Design drawings](#whiteboard-two-designs)

## Practice blocks

Start each block from a blank editor or whiteboard. Run one normal case and one boundary case, then handle a changed requirement before opening a reference. Keep moving on the first pass. Revisit misses during the last block.

| Block | Time | Follow this sequence | Evidence to produce |
| ---: | ---: | --- | --- |
| 1 | 30 min | [Résumé defense](#résumé-defense) and the [project diagram](#current-project-hld). Rehearse introduction, one decision you owned and one incident. | A 60-second opening, a two-minute diagram explanation, and an exact flow through one check you worked on. |
| 2 | 60 min | [Assessment replay](#live-assessment-replay). Team Formation 20, subset capacity 25, message delivery 15. | Working Java, normal and edge tests, then one mutation per problem. |
| 3 | 50 min | [Core Java examples](#what-to-recall-and-what-to-code) for 20. Rebuild the bounded executor and walk the publication invariant for 15. Do exposure reservation and race reasoning for 15. | Type a map/comparator example, explain the worker/queue/rejection behavior, and show the atomic check-and-update boundary. [Concurrency Java](../../src/main/java/org/chijai/java/ConcurrencyDrills.java) · [Tests](../../src/test/java/org/chijai/java/ConcurrencyDrillsTest.java) |
| 4 | 55 min | [p99 diagnosis](#p99-diagnosis-drill) for 15, [protocol and recovery](#trading-and-messaging-checks) for 15, [risk LLD and project HLD](#whiteboard-two-designs) for 25. | Explain one observation that distinguishes GC from queueing, draw the state owner, and walk a lost acknowledgment or partial fill. |
| 5 | 50 min | REST pagination 15, SQL 20, Spring 15. Follow rows 11–13 of the ranked table. | Mock a failed later page, write latest-per-product and one execution query, then trace validation and transaction handling through Booking. [Order SQL](../../sql/order-analytics/queries.sql) · [Order fixtures](../../sql/order-analytics/fixtures.sql) |
| 6 | 40 min | Close the notes. Use the workbench for a 20-minute coding prompt, 10 minutes of project or design probing, and 10 minutes to fix the biggest miss. | One timestamped attempt with code, a failing case, the fix and a brief oral explanation. |

With two hours or less, use the [short routes](#time-budget). With more time, repeat the weakest block on an unseen variant before reading deeper references.

## Ranked study order

Work down the table. Stop each row once you can meet its output from memory. On replay, spend the next attempt on the condition, syntax or reasoning you missed.

| Rank | Category and drill | Open directly | Pass before moving on |
| ---: | --- | --- | --- |
| **1** | **Current project and personal scope.** Nasdaq NPTR/MME. State what you implemented and draw the decision path. | [Project script](../../src/main/java/org/chijai/PTR/01_PTR_INTERVIEW_MASTER_SCRIPT.md) · [PTR flow](../../src/main/java/org/chijai/PTR/04_PTR_END_TO_END_AND_MERMAID.md) · [Résumé defense](#résumé-defense) | 60-second intro, 2-minute deep dive, then one specific check, a regression and one verified trade-off. |
| **2** | **Assessment DSA.** Team Formation, Lifting Weights / CPU Usage, Message Delivery. | [Assessment replay below](#live-assessment-replay) · [Shared lab prompts and solutions](../solutions/assessment-labs/README.md#master-index) | Write Team Formation and subset solver cold. Explain the map invariant and exact timeout cutoff. |
| **3** | **Hands-on trading Java and JMM.** Check-and-reserve under two threads. | [Exposure ledger](../../src/main/java/org/chijai/trading/ExposureReservationLedger.java) · [Concurrency tests](../../src/test/java/org/chijai/trading/ExposureReservationLedgerTest.java) · [Java concurrency](../../src/main/java/org/chijai/java/java-interview-pack/java-concurrency.md) | Reproduce two quantity-7 orders racing against limit 10. Prove one admission, duplicate ID behavior and cancellation safety. |
| **4** | **JVM/GC and latency.** Investigate p99 from 700 μs to 4 ms after a deployment. | [JVM and GC](../../src/main/java/org/chijai/java/java-interview-pack/jvm-internals.md) · [Production troubleshooting](../../src/main/java/org/chijai/java/java-interview-pack/production-debugging.md) · [JDK 17 JFR and jcmd](https://docs.oracle.com/en/java/javase/17/troubleshoot/diagnostic-tools.html) | Give first three measurements, predict different signals for GC, allocation churn, queueing and lock contention, and name a rollback criterion. |
| **5** | **Order flow, protocol and recovery.** FIX/ITCH/OUCH, order and execution identity, feed gaps and disconnects. | [Gap detector](../../src/main/java/org/chijai/java/SequenceGapDetector.java) · [Execution deduplication](../../src/main/java/org/chijai/java/ExecutionDeduplication.java) · [Gateway LLD](../../../../LLDProjects/exchange-gateway/docs/LOW_LEVEL_DESIGN.md) | Explain missing market-data sequence and ambiguous submission as separate failure modes. State evidence needed before resending an order. |
| **6** | **Trading LLD.** Pre-trade risk service and state transitions. | [Risk LLD](../../../../LLDProjects/pre-trade-risk-engine/docs/LOW_LEVEL_DESIGN.md) · [Runnable risk engine](../../../../LLDProjects/pre-trade-risk-engine/src/main/java/com/chiranjeev/lld/risk/RiskEngine.java) · [Order management LLD](../../../../LLDProjects/order-management-system/docs/LOW_LEVEL_DESIGN.md) | Draw 5 boxes, define check vs commit, document ownership and test exact threshold, reject, duplicate and cancel/release. |
| **7** | **Project HLD and adjacent designs.** Failure, recovery and scaling from the same baseline diagram. | [Exchange platform](../../../../SystemDesignProjects/exchange-connectivity-platform/docs/ARCHITECTURE.md) · [Exchange Lite diagrams](../../../../SystemDesignProjects/exchange-lite/docs/DIAGRAMS.md) · [Market-data architecture](../../../../SystemDesignProjects/market-data-platform/docs/ARCHITECTURE.md) | Draw project first. Pick one mutation (10× load, crash before ACK, or stale quote), then mark the state owner and recovery evidence. |
| **8** | **Core Java coding.** Collections, equality, Streams, immutable keys and comparators. | [Core Java](../../src/main/java/org/chijai/java/java-interview-pack/java-core.md) · [Max salary](../../src/main/java/org/chijai/java/EmployeeMaxSalary.java) · [Top per department](../../src/main/java/org/chijai/java/HighestPaidEmployeePerDepartment.java) · [Price-time priority](../../src/main/java/org/chijai/java/PriceTimePriority.java) | Write a frequency map, total ordering with ties, grouped maximum and heap update. Explain equality/hash consistency and the empty-result contract. |
| **9** | **Trading coding mutation.** Running positions, event-time windows, execution dedup, order book. | [Position tracking](../../src/main/java/org/chijai/trading/RunningTotalsPositionTracking.java) · [Peak exposure](../../src/main/java/org/chijai/trading/PeakExposureSlidingWindow.java) · [Order-book implementation](../../../../SystemDesignProjects/exchange-lite/engine/src/main/java/io/exchangelite/engine/core/OrderBook.java) | Choose one to implement. Change from cumulative position to a rolling measure or add a duplicate/reorder case and modify the tests. |
| **10** | **Messaging and distributed state.** Aeron publication pressure and Archive replay, Solace Direct vs Guaranteed, consumer lag. | [Messaging fundamentals](../../src/main/java/org/chijai/java/java-interview-pack/kafka-messaging.md) · [Distributed systems](../../src/main/java/org/chijai/java/java-interview-pack/distributed-systems.md) · [Aeron Archive](https://aeron.io/docs/aeron-archive/overview/) · [Solace delivery modes](https://docs.solace.com/Get-Started/message-delivery-modes.htm) | Define ownership, ordering scope, admission, durable checkpoint and replay policy. Tie each choice to orders versus market data. |
| **11** | **REST API assessment replay.** Paginated GET, JSON, max and ties. | [REST Java](../../src/main/java/org/chijai/design/lld/TopRatedFoodOutlets.java) · [Offline tests](../../src/test/java/org/chijai/design/lld/TopRatedFoodOutletsTest.java) | Fetch page 1 exactly once, retain stable ties with `BigDecimal.compareTo`, then surface failed page 2. |
| **12** | **SQL assessment replay.** Latest record, history AVG, rounding, tie order. | [SQL variants](../../sql/price-history/queries.sql) · [Fixtures](../../sql/price-history/fixtures.sql) · [Verifier](../../sql/price-history/verify.py) · [SQL fundamentals](../../src/main/java/org/chijai/java/java-interview-pack/sql-database.md) | Write the window form and one self/aggregate join. Predict tie, no-history and exact-cutoff outputs before running. |
| **13** | **Spring Boot.** Request flow, validation, errors, transaction and OpenAPI delegate. | [Booking guide](../../../../Booking/INTERVIEW_GUIDE.md) · [Controller](../../../../Booking/src/main/java/org/chijai/booking/controller/HotelController.java) · [Delegate](../../../../Booking/src/main/java/org/chijai/booking/api/HotelServiceApiDelegate.java) · [Syntax](../../../../Booking/SPRING_BOOT_AUTOMATIC_SYNTAX.md) | Trace GET to repository and DTO, show where 400/404 map, explain when the transaction starts and why a proxy/self-call matters. Type the skeleton once. |
| **14** | **Broader DSA.** One unseen medium, then one data-structure redo. | [General DSA snapshot](CJ_DSA_Last_Minute_Snapshot.md) · [Mixed exams](../solutions/assessment-labs/README.md#timed-mocks) | Solve under 20 min with complexity and one adversarial test. Start with LRU or merge intervals if the exercise needs a data-structure round. |
| **15** | **Release, incident and leadership.** Tests, rollbacks, mentoring and regulated delivery. | [CI/CD drills](../../src/main/java/org/chijai/java/java-interview-pack/devops-cloud.md) · [Production troubleshooting](../../src/main/java/org/chijai/java/java-interview-pack/production-debugging.md) · [Résumé defense](#résumé-defense) | Three genuine stories with a decision, your action, evidence of the result and a follow-up. Name where deployment approval and regression tests fit. |

## Live assessment replay

Use the supplied reconstruction as your input. Compile locally, explain why the brute version is correct before optimizing, then run the given case and a changed case. Take one question at a time. Your recorded Team Formation issue was a boundary/complement bug. Final assessment outcomes were unavailable.

| Priority | Prompt | Java or SQL | Mutation to attempt right after |
| ---: | --- | --- | --- |
| 1 | [Team Formation 3](../solutions/assessment-labs/README.md#lab-b-team-formation) | [TeamFormation](../../src/main/java/org/chijai/day1/Arrays/session4/Intervals/TeamFormation.java) · [Tests](../../src/test/java/org/chijai/day1/Arrays/session4/Intervals/TeamFormationTest.java) | Switch to half-open endpoints, then return all winning leaders. Closed chain [1,2],[2,3],[3,4],[4,5] gives leader 3, simultaneous 2, connected 4. For each employee use starts ≤ end minus ends < start. |
| 2 | [Lifting Weights and Maximize CPU Usage](../solutions/assessment-labs/README.md#lab-a-subset-capacity) | [Shared wrappers and solver](../../src/main/java/org/chijai/day9/dp/session2/SubsetCapacity.java) · [Variants](../../src/main/java/org/chijai/day9/dp/session2/SubsetVariations.java) | C up to 10⁹ and n up to 42. Derive split and combine using long sums. Then allow negatives, or require exactly K and group half sums by cardinality. |
| 3 | [Message Delivery System](../solutions/assessment-labs/README.md#lab-c-message-delivery) | [Delivery](../../src/main/java/org/chijai/design/lld/MessageDelivery.java) · [Tests](../../src/test/java/org/chijai/design/lld/MessageDeliveryTest.java) | `[1,3,6,7]` same text, k=5 → T,F,F,T. Add tenant identity and FIFO expiry. For concurrent admission locate the atomic transition and state what a remote ACK adds. |
| 4 | [Top Rated Food Outlets](../solutions/assessment-labs/README.md#lab-d-rest-outlets) | [Paged client](../../src/main/java/org/chijai/design/lld/TopRatedFoodOutlets.java) · [Tests](../../src/test/java/org/chijai/design/lld/TopRatedFoodOutletsTest.java) | Most recent page overtakes a previous maximum. Then request top K including every tie at the cutoff or return a defined failure on inconsistent pages. |
| 5 | [Detecting Unusual Product Price Changes](../solutions/assessment-labs/README.md#lab-e-sql-price-changes) | [SQL](../../sql/price-history/queries.sql) · [SQL variations](../../sql/price-history/variations.sql) | Compare latest by date to rounded whole-history average. Reverse dates relative to IDs, make latest price NULL, then change the baseline to its predecessor. |

Clear gates for the two most valuable reattempts:

- **Team Formation.** Say which set lower bound counts and which set upper bound counts. Trace the duplicate endpoint and the missing-complement case before implementing. Target 15–20 min including tests.
- **Subset family.** Before coding say why `[8,6,4]` with capacity 10 defeats largest-first. Explain descending DP for small capacity, then generate and pair half sums for full constraints. Target 20 min including an infeasible and a large-value case.

## Résumé defense

Your résumé supports eight years in financial software, Nasdaq NPTR/MME work on synchronous in-memory checks for exposure, quantity, value and price deviation, Java/Spring enhancements and production escalation, quarterly release coordination, and Morgan Stanley change risk/search. Fill in actual ownership and observed results before using a story. Diagrams and labs are practice models.

**Opening to personalize.** “I’m a senior Java engineer with about eight years in financial systems. At Nasdaq I work on pre-trade risk integrated with matching-engine systems. The checks run synchronously in memory and include quantity, exposure, value and price deviation. One change I personally owned was [change]. I can walk through the decision logic, how we tested it and how we handled [verified failure or trade-off]. At Morgan Stanley, I worked on a Java/Spring change-risk and search application.”

| Résumé claim | Likely cross-question | Red flag | Evidence to rehearse |
| --- | --- | --- | --- |
| **Matching-engine integration** | Walk me from an order to accept/reject and a fill/cancel. Where precisely are your code and state? | Drawing unknown components as fact, or confusing matching with risk admission. | Draw call direction, owner, input, decision, state changes, and adjacent component. Mark where your direct visibility ends. |
| **Synchronous low-latency path** | Which operation incurred queue, allocation, lock or network cost? Why in memory? | Equating average latency or “no DB” with measured p99 improvements. | State one latency boundary and actual measurement if known. Otherwise give the metric you would collect. Explain durability and replay separately. |
| **Exposure and other limits** | Does a sell increase or decrease signed exposure? What about offsetting open orders, cancel, replace or partial fill? | Confusing net and gross exposure, unchecked multiplication or non-atomic check/commit. | Pick one control you owned. Give actual units, inequality, limit boundary and one event sequence including a reject. Separate filled and pending policy. |
| **Java/Spring distributed systems** | What was shared state? How was it published? Which transaction boundary covered state? | Claiming `volatile` makes updates atomic or `@Transactional` includes a remote call. | Give one real concurrency boundary, test, idempotency point or retry behavior. Identify configuration path separately from synchronous risk path. |
| **Production ownership** | What was the first signal and first diagnostic? What did you do versus the wider team? | Jumping to GC or restart without measurements, claiming invented metrics. | Genuine incident with symptom, containment, cause evidence, rollback/fix and regression. Practice defending an alternative explanation. |
| **Quarterly releases and regulated delivery** | How did a dependency fix travel across branches? How did you decide to ship or roll back? | Speaking only in “we”; vague “CI/CD” without describing a gate. | One release issue. Bring a branch strategy, test/approval gate, rollback or compatibility decision, owner and outcome. Explain how a rule change is traceable. |
| **Lucene and change-risk microservices** | What got indexed versus used as source of truth? What if reindex lags or write succeeds before indexing? | Claiming the index guarantees read-after-write or using unsupported storage details. | Draw user → API → review/approval → search index and actual authoritative state. Bring your contribution, one migration decision and how stale results behave. |
| **Messaging, Kubernetes/EKS and tools** | Which technology did you operate or implement? What was the failure or configuration you diagnosed? | Treating a listed technology as evidence of direct Aeron, Solace, FIX, ITCH or OUCH production work. | State ownership for each claimed tool. Practice the protocol or recovery example separately if your exposure was conceptual. |
| **Mentoring and Scrum** | Which specific design or debugging behavior changed after your involvement? | Generic ceremonies or claiming sole credit for team outcomes. | One decision you coached, the feedback you gave, and an observable result. |

Rehearse **three STAR stories** twice each: a risk feature or correctness bug, a production escalation, and a release or migration conflict. Use 10 sec context, 10 sec task/constraint, 45 sec actions and 15 sec result. Then answer these in order: “What exactly did you implement?”, “What failed?”, “Why choose this design?”, “What did you measure or observe?”, “What would you change now?”

### Answer when experience is limited

| Situation | Say it directly, then show reasoning |
| --- | --- |
| Only practised a technology locally | “My hands-on work with this is a local exercise. I tested [a real case]. In production I would first verify [the specific delivery, latency or recovery contract].” |
| Someone else implemented the subsystem | “I owned [your component]. I worked at the boundary where [actual input/output]. The other team owned [their component]. Here’s how I would investigate across that boundary.” |
| The problem is unfamiliar | “Let me restate the contract and work through a small example. I can establish a correct baseline first.” Then derive a test, code the baseline and identify its biggest cost. |
| You spot your own error | “That condition miscounts equal endpoints. I’ll fix the inequality and retest a touching pair.” Use the actual mistake you found. |

## What to recall and what to code

Recall means describe from memory in 30–45 seconds plus an example. Coding means type from a blank file, run three cases, then change a requirement. Spend the time on the smallest reproducible implementation.

| Topic | Recall cold | Type from memory |
| --- | --- | --- |
| Core Java | Equality and hash contract, mutable key problem, HashMap vs TreeMap vs ConcurrentHashMap, boxing and primitive arrays, Comparator tie-breaking, immutability, records vs ordinary classes, Java 8 streams vs Java 17 feature baseline. | `merge`, `computeIfAbsent`, `ArrayDeque`, `PriorityQueue`, `Comparator.comparingInt(...).thenComparing(...)`, grouping + max and empty Optional. Write both a loop and Streams version. |
| JMM/concurrency | Visibility vs atomicity vs ordering. Happens-before via monitor unlock/lock and volatile write/read, safe publication, final/immutable state, CAS retry and contention. `LongAdder.sum()` is for statistics with concurrent updates. | One `synchronized` whole-invariant check, then `ReentrantLock.lock()/try/finally/unlock` from memory. One bounded queue and defined rejection. Name transaction space: monitor, key, shard or process. |
| GC and CPU | Allocation rate vs retained live set, roots, generational hypothesis, pause goals and CPU trade-offs, GC vs safepoint vs contention, p50/p99/p999, JIT warmup and reproducible workload. | On a **local practice JVM**, recall `jcmd -l`, `jcmd <pid> Thread.print -l`, `jcmd <pid> JFR.start name=triage settings=profile duration=30s filename=triage.jfr`, and startup `-Xlog:gc*,safepoint`. Explain what each would confirm or rule out. |
| Trading arithmetic | Position vs notional vs exposure; BUY/SELL signs, gross/open vs net fills, integer ticks/quantity or explicit decimal, no asynchronous commit after saying an order passed. | Use `Math.addExact` / `Math.multiplyExact` for bounded units, fixed limit comparison, one ID state machine, duplicate release and two-thread tests. In the ledger, minimum is filled−open sells and maximum is filled+open buys. |
| DSA | Binary-search boundary, sort/scan invariant, heap top-K, sliding window validity, subset state and distinguishing arbitrary selection from contiguous ranges. | `lo=0, hi=n` boundary loop, ordered heap comparator, `Deque` operations, pick/skip and generated half sums. Test duplicates, equality, min/max and one out-of-contract case. |
| Spring | Dependency injection, DTO/controller/service/repo, validation/error mapping, filter vs interceptor, transaction proxy, async/post-commit boundary and outbox. | `@RestController`, `@GetMapping`, `@PathVariable`, `@Valid @RequestBody`, `@Transactional`, `@RestControllerAdvice`, MockMvc status + JSON check. Compare annotated controller vs generated API interface/delegate calling the same service. |
| SQL | WHERE vs HAVING, join grain and NULL, ROW_NUMBER vs DENSE_RANK, LAG ordering, exact thresholds and composite index. | Write CTE with `ROW_NUMBER() OVER (PARTITION BY ... ORDER BY changed_at DESC, id DESC)`, filter rn outside. Write GROUP BY and HAVING, then explain what each candidate index can fetch. |

### Trading and messaging checks

| Question | First answer and next probe |
| --- | --- |
| FIX vs ITCH vs OUCH | FIX session and application messages depend on negotiated venue protocol and version. Nasdaq TotalView-ITCH distributes market data. Nasdaq OUCH is an order-entry protocol. Next ask what identifier tracks an order versus a fill and which part detects feed gaps. [FIX session spec](https://www.fixtrading.org/wp-content/uploads/download-manager-files/FIX_Session_Layer_June_2020.pdf) · [Nasdaq ITCH](https://www.nasdaqtrader.com/content/technicalsupport/specifications/dataproducts/NQTVITCHSpecification_5.0.pdf) · [Nasdaq OUCH](https://www.nasdaqtrader.com/content/technicalsupport/specifications/TradingProducts/OUCH5.0.pdf) |
| An order was sent, then the gateway crashed before persisting the ACK | Submission is uncertain. Preserve stable client identity and durable intent. Recover session and reconcile with venue-supported query, replay or drop copy before deciding on resend. Ask what resend/duplicate rules the venue actually supports. |
| The market data feed has a gap | Detect expected sequence per stream. Quarantine stale book state, buffer bounded deltas, load a snapshot for a known generation or request retransmit, apply contiguous messages and then release consumers. Ask what happens if buffer overflows during recovery. |
| Aeron or Solace for this workload | For Aeron, separate transport backpressure, Archive recording/replay and application commit. For Solace, choose Direct or Guaranteed according to delivery, disconnection and retention semantics. Ask what is lost when a consumer disconnects and which exact identifier lets it resume. [Aeron Archive](https://aeron.io/docs/aeron-archive/overview/) · [Solace delivery modes](https://docs.solace.com/Get-Started/message-delivery-modes.htm) |
| Algorithmic execution or time-series data | For an illustrative execution algo, distinguish parent intent, child orders, throttles, fills, stale-price policy and kill switch. For price history, name event time vs ingest time, partition key, late events, retention and query workload. Use the [market-data architecture](../../../../SystemDesignProjects/market-data-platform/docs/ARCHITECTURE.md) for practice. |

### p99 diagnosis drill

Start by aligning the latency histogram, traffic mix and deployment timeline. Break the affected request into queue wait, service time and downstream round-trip. Overlay JFR and GC/safepoint data. Higher wait with flat service time points toward saturation or head-of-line blocking. A larger live set after GC suggests retention, while high allocation with a stable live set suggests churn. CPU below 100% can hide one saturated event loop or waiting threads. Name one falsifying observation per hypothesis. For a regression, restore the last known configuration or roll back under agreed risk criteria, then compare the same traffic and latency boundaries before claiming improvement.

## Whiteboard two designs

### Current-project HLD

Draw a neutral logical skeleton in under two minutes, then replace arrows and labels with what you know from your project. The training diagram marks conceptual integration points. Confirm your own caller, rule ownership and state transitions before the interview.

```mermaid
flowchart LR
    A["Order caller"] --> R["Synchronous risk decision"]
    C["Versioned limits"] -. "config path" .-> R
    R <--> S["In-memory risk state"]
    R -->|"allow"| M["Matching-engine integration"]
    R -->|"reject"| X["Reason and audit evidence"]
```

Explain one request end-to-end in 90 seconds. Then handle two probes: “How do config changes become visible without allowing half-old/half-new limits?” and “What do you do when state is stale or unavailable?” Give a precise trade-off and describe the check’s actual fallback if known. Draft the Morgan Stanley search diagram separately as client → application/backing changes → search/index, then mark where approval state and index reads diverge.

### Risk LLD

Write four names on the board: `Order`, `LimitSnapshot`, `ExposureLedger`, `RiskDecision`. Choose which fields to make immutable and who mutates the ledger. The local ledger only models one account/instrument with full fills, confirmed cancels and fixed limits. Use it to rehearse adding a real ledger key, an immutable config version or execution-ID dedup for partial fills.

```mermaid
flowchart LR
    A["Order: id, side, quantity"] --> B["Check and reserve under one owner"]
    B --> C["Open reservation"]
    B --> D["Reject or duplicate"]
    C -->|"full fill"| E["Move open quantity to filled"]
    C -->|"confirmed cancel"| F["Release open quantity"]
```

| Choice | Reason to defend | Question to expect |
| --- | --- | --- |
| One lock first | Atomic admission, status transition and snapshots are easy to prove. The monitor is a clear happens-before boundary. | What changes under high contention? Measure wait time. Shard by sufficient ownership key or use single writers with a bounded queue, and identify cross-key invariants. |
| Worst-case open range | Buy and sell orders can fill independently. Opposing open orders can both be accepted while each bound stays legal, but cannot free the other side’s bound. | How do fill and cancel preserve the bound? A buy fill increases filled and decreases open buys by the same amount. Its top edge is unchanged and its bottom edge moves inward. |
| Track duplicate IDs | A retry has an existing status and payload. A different payload on the same admitted ID is a conflict. | What if the service restarts or history grows? Specify durable identity, replay, retention and reconciliation; in-memory dedup expires with the process. |
| Confirm terminal state first | Local cancellation request can race with an execution. Reserved capacity stays until terminal venue state is reconciled. | How do partial fills work? Apply ordered, deduplicated execution deltas, reserve remaining quantity, release only the confirmed remainder. |

## Time budget

| Available | Work in order |
| --- | --- |
| **30 minutes** | 7 min project intro and diagram · 10 min Team Formation code and touching example · 6 min explain the exposure race · 5 min protocol/recovery comparison · 2 min setup. |
| **2 hours** | 20 min résumé defense · 35 min live coding replay (Team plus subset) · 25 min ledger and JMM · 20 min p99 debugging and protocol flow · 15 min whiteboard risk · 5 min setup. |
| **4 hours** | Do the 2-hour route, then 30 min risk LLD/HLD mutations · 20 min collections/Streams · 25 min REST and SQL assessment replay · 15 min Spring syntax · 20 min genuine stories and mixed probing · 10 min gap log and reset. |
| **Another study block** | One [90-minute mixed exam](../solutions/assessment-labs/README.md#timed-mocks) without notes. Correct after submission. Re-solve two misses using new inputs, not by copying your prior solution. |

Do one cold rep and one mutated rep on ranks 1–7. For a miss, capture the failing input or unanswered question, diagnosis, a passing test or credible explanation, and when you’ll try it again. Once you can retrieve both forms without hints, move down the table.

## Run and verify

From the DSA10days root:

```powershell
mvn -B -Passessment-mastery '-Dtest=ExposureReservationLedgerTest' test
mvn -B -Passessment-mastery test
py -3 sql/order-analytics/verify.py
py -3 sql/price-history/verify.py
```

The shared assessment profile uses Java 17 and runs offline fixtures. Booking is the runnable Spring practice project. The LLD and HLD links point to existing reusable projects.

| Local check | Result on 30 November 2026 |
| --- | --- |
| Scoped Maven suite with opt-in size cases | 29 passed, including four exposure ledger tests. |
| SQLite | Five original forms, eight mutations, three mock answers and 120 differential datasets passed. |
| Booking controller | Five tests passed. |
| Mixed Java practice bank | Java 17 compilation and smoke runner passed after the move. |
| Full DSA10days Maven build | Pre-existing duplicate PTR types and a symbol error in CashAllocationMarginBreach prevent compilation. Use the scoped profile above for the labs. |

On 8 December 2026, the expanded scoped suite passed 31 tests, including two core Java concurrency drills. All five order analytics queries passed. The standalone workbench passed its smoke test and ran from both Maven-compiled classes and Java source-file mode.

[Shared assessment labs and earlier evidence](../solutions/assessment-labs/README.md#implementation-report)

## Interview setup

Keep the calendar invite, résumé and JD available privately. Test Teams camera, mic, speaker and network, plug in power, choose a quiet space, keep a hotspot available, and join 5–10 minutes early. For “why this role”, link your risk experience to deeper exchange connectivity and trading-system work. Use the recruiter’s company brief for broad context such as the banking and technology platform scope. Verify any changing company metrics or accolades before quoting them.
