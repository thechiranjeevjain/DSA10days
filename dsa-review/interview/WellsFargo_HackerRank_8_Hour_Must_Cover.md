# Wells Fargo HackerRank — Eight-Hour Must-Cover Guide

> Reference archive. Use the [Wells Fargo L1 index](WellsFargo_L1_Index.md) for the current study order.

**Read in order.** The invitation specifies a 90-minute HackerRank assessment. Use four Java coding tasks, one REST API task, and one SQL task as the practice format based on the recruiter’s prior same-role report. Prepare Java Streams, collections, DSA, and one small stateful class. Practise Spring endpoint implementation with Booking and check the short REST-client example if the task supplies an endpoint to call. The live test page gives the actual format and rules.

## What to cover first and why

Choose material by how many tasks it helps you solve and how much time it takes to practise. Start with a working Java baseline, an endpoint that passes its tests, and SQL that returns the expected rows. The prior candidate reports support covering all three. Practise one stateful class so you can also handle a small machine-coding prompt.

- **Protect one working attempt in each assessed area.** Start with Java, REST and SQL, then code the four priority problems in row 18. Add the rest of the Core 10 and the reservation tracker in the full plan.
- **Rows 16–17 deepen machine coding.** Trace rejected operations and explain the concurrency boundary once. The existing LRU implementation gives you a transfer example.
- **Stretch 9 in row 18 is optional.** Keep rows 19–23 for closed-book recall and setup.
- **Use the wider files for a specific gap or a later round.** The Java interview pack is useful for syntax repair. The Wells Fargo reference books contain résumé stories, trading, JVM/JMM, Kafka, and full designs.

### Short on time — hands-on order

Use this **150-minute pass** inside your remaining prep budget. The row numbers point to the same worked questions and answers here.

1. **10 min · HackerRank setup (01).** Run one Java sample and one custom edge case. Check the Java version and whether you fill a method stub or read STDIN.
2. **30 min · Java (02–05).** In IntelliJ or `jshell`, type frequency counting with `merge` and `groupingBy`, grouping into lists, and max active salary with a smaller-ID tie-break. Check sorting with a tie and max on an empty list. Use the judged Java Map or Comparator exercise if that is where you stall.
3. **30 min · SQL (10–12).** From a blank editor, write and run grouped employee counts, top two distinct salaries with ties, and latest order per account. Predict the output first. Use the LeetCode SQL links to drill a specific weak pattern.
4. **30 min · REST (06–08).** Use the inline Spring rehearsal to implement the GET lookup, then run Booking’s `200` and `404` cases. Repair the POST status and validation. Skim the YAML route and generated handler. If the prompt supplies an API URL, rehearse the client fallback and prove you read the last page.
5. **50 min · DSA (18).** Code the four priority problems under Task 18, about 12 minutes each. Check one edge case per problem. After one honest attempt, reveal the missing step and retype it from memory.

**If you have about an hour**, spend 5 minutes on the sample, 10 on Java count and max, 15 on SQL grouping and one window query, 15 on one complete REST path, and 15 on one weak DSA problem. Use the weakest of the four priority problems. Keep the final setup buffer separate from these practice times.

**Cut in this order.** Drop the Stretch 9, later-round reading, and alternate versions of patterns you can already code. Then drop the optional judge drills and machine-coding extensions (16–17). If you have 15 minutes after the core work and machine coding is unfamiliar, implement `reserve` and `release` in row 15. Once you can code a pattern from memory and pass an edge case, spend the next block on a weaker task type.

## Sequential checklist

Follow the row numbers and check off each finish condition. A dash in the first column means the example or instructions are in this file. Open a source only when it helps with the task.

| Problem, answer or file | Task | Elapsed | Finish condition | Done |
|---|---|---|---|---|
| [HackerRank sample test](https://www.hackerrank.com/test/eddldk1453s/7d2771d1c6c0b8818096707450905dac) · [Execution environment](https://support.hackerrank.com/articles/6693750503-execution-environment) | Setup | 0:00–0:20 | Run one Java sample. Identify the supplied method or STDIN format, select the language version and try an edge case with custom input. | ☐ 01 |
| [Java](../../src/main/java/org/chijai/java/EmployeeMaxSalary.java) | Streams max | 0:20–0:40 | Find the highest-paid active employee. Check smaller-ID tie-break and empty input. | ☐ 02 |
| [Frequency Java](../../src/main/java/org/chijai/java/FrequencyMapUsingStreams.java) · [Group Java](../../src/main/java/org/chijai/java/GroupEmployeesByDepartment.java) · [HackerRank Java Map](https://www.hackerrank.com/challenges/phone-book/problem) | Collections and grouping | 0:40–1:00 | Count items with `Map.merge` and `groupingBy`. Explain how `computeIfAbsent` builds lists. | ☐ 03 |
| [Sort Java](../../src/main/java/org/chijai/java/SortEmployeesByMultipleFields.java) · [HackerRank Java Comparator](https://www.hackerrank.com/challenges/java-comparator/problem) | Sorting | 1:00–1:20 | Predict the order for equal salaries, equal names, and a null name. | ☐ 04 |
| — | Java edge cases and binary search | 1:20–1:40 | Recreate the `Optional`, duplicate-key, overflow and binary-search examples under **Task 05** below. | ☐ 05 |
| [HotelController.java](../../../../Booking/src/main/java/org/chijai/booking/controller/HotelController.java) | Spring GET | 1:40–2:00 | Read **Spring OA rehearsal** below. Compare the Spring MVC and OpenAPI flows and recreate the GET mapping. | ☐ 06 |
| [HotelControllerTest.java](../../../../Booking/src/test/java/org/chijai/booking/HotelControllerTest.java) | Spring focused tests | 2:00–2:20 | Use **Run focused Booking tests** below. Check the status and JSON for success, missing ID and soft deletion. | ☐ 07 |
| — | Spring POST, PUT and pagination | 2:20–2:45 | Use the inline **Spring repair exercise** for `201`, `400`, `409`, update and paging. Check **API client fallback** below if the REST prompt shape is unclear. | ☐ 08 |
| — | Break | 2:45–2:55 | Step away from the screen. | ☐ 09 |
| [182. Duplicate Emails](https://leetcode.com/problems/duplicate-emails/) | SQL grouped join | 2:55–3:07 | Run the inline department query. Use LeetCode for a shorter `GROUP BY` and `HAVING` rep if needed. | ☐ 10 |
| [185. Department Top Three Salaries](https://leetcode.com/problems/department-top-three-salaries/) | SQL salary ranking | 3:07–3:21 | Run the inline top-two query with salary ties. Use LeetCode to transfer the same pattern to three distinct salaries. | ☐ 11 |
| [PostgreSQL scratchpad](https://onecompiler.com/postgresql) | SQL latest row | 3:21–3:31 | Run the inline latest-order query. Check that exactly one row wins when two orders share a timestamp. | ☐ 12 |
| [1581. Customers With No Transactions](https://leetcode.com/problems/customer-who-visited-but-did-not-make-any-transactions/) | SQL anti-join | 3:31–3:41 | Find orders without executions. Use LeetCode to transfer the unmatched-row pattern to visits. | ☐ 13 |
| — | SQL correlated subquery | 3:41–3:50 | Return employees above their own department average. Identify the outer-row reference. | ☐ 14 |
| — | Machine-coding contract | 3:50–4:05 | State the invariant, implement `reserve` and `release` from memory, then check the inline Java under **Task 15**. | ☐ 15 |
| — | Machine-coding test cases (extension) | 4:05–4:20 | Dry-run success, insufficient capacity, release and duplicate operations. | ☐ 16 |
| [RiskLimitEngine.java](../../src/main/java/org/chijai/PTR/RiskLimitEngine.java) | Machine-coding trade-off (extension) | 4:20–4:30 | Compare the reservation lock with `RiskEngine.validate`. Explain why a later rejection rolls back earlier changes under the same lock. | ☐ 17 |
| — | DSA practice | 4:30–7:20 | Code the four priority problems under **Task 18**. All Core 10 and Stretch 9 problems and solutions are below. | ☐ 18 |
| — | Final Java recall | 7:20–7:25 | Redraw the **Java decision tree** from memory. Type one count, one max comparator and one tie-break test. | ☐ 19 |
| — | Final Spring recall | 7:25–7:30 | Use the inline **Spring recall map** closed-book. Recreate GET and its YAML route. State where `404` comes from and how POST returns `201`. | ☐ 20 |
| — | Final SQL recall | 7:30–7:35 | Recall a ranking expression and the anti-join. | ☐ 21 |
| — | Final DSA and LLD recall | 7:35–7:40 | State one algorithm invariant and what a rejected reservation leaves unchanged. | ☐ 22 |
| — | Stop and set up | 7:40–8:00 | Take a break, check the test environment, and read the displayed instructions. | ☐ 23 |

If these eight hours include the live test, skip machine-coding extensions (rows 16–17) and the Stretch 9 block. Spend 90 minutes on the Core 10 in row 18, keep the DSA break, and start recall immediately after. That leaves **6 hours 30 minutes of prep** and **90 minutes for the test**.

The questions, worked answers, code or complete algorithm, and edge-case checks are in this file. Use the Booking and existing DSA Java links when you want to run the original code.

Use the prompt to pick your approach. A function over a list calls for transformation, grouping, or an algorithm. A class with several calls calls for state and transition rules. A supplied Spring project calls for tracing its test and API contract. A schema and expected result call for defining what one output row represents.

## Java coding and Streams

Read the task signature and expected output first. Match the required return type, input parsing, ordering, and empty-input rule. A frequency question usually needs a map, membership needs a set, and sorted output needs an explicit comparator. An independent lookup per item can often become one pass after building an index.

**HackerRank entry point.** If a `Result` method is supplied, implement the method with its exact signature and let the stub handle input and output. For a standalone program, use the requested main class, parse only the specified input and produce the exact expected output. Test an empty or smallest valid input, duplicates or ties, and the largest relevant value. Remove debug prints before submitting.

### Java decision tree — start with the return type

```mermaid
mindmap
  root((What should I return?))
    Count by key
      merge on a map
      groupingBy and counting in a stream
    List by key
      computeIfAbsent and add on a map
      groupingBy in a stream
    Filtered transformed list
      filter then map then collect
    One winner
      max with comparator
      Optional for empty input
    All items in order
      sorted with comparator
      primary direction then tie-breakers
```

| Cue | Type this from memory |
|---|---|
| Count each value | `counts.merge(key, 1, Integer::sum)`. With Streams, `values.stream().collect(Collectors.groupingBy(Function.identity(), Collectors.counting()))` returns `Map<T, Long>`. |
| Group employees into lists | `groups.computeIfAbsent(dept, k -> new ArrayList<>()).add(employee)` or `employees.stream().collect(Collectors.groupingBy(Employee::getDepartment))`. |
| Count employees by department | `Collectors.groupingBy(Employee::getDepartment, Collectors.counting())`. The first argument chooses the group and the second decides what to produce for it. |
| Keep, then convert | `items.stream().filter(predicate).map(mapper).collect(Collectors.toList())`. `Stream.toList()` requires Java 16 or later and produces an unmodifiable list. |
| Pick one highest-paid employee | `employees.stream().max(Comparator.comparingLong(Employee::getSalary))` returns `Optional<Employee>`. Use `comparingDouble` for a `double` salary, and `mapToLong(...).max()` if only the `long` salary is required. |
| Sort all employees | `Comparator.comparingLong(Employee::getSalary).reversed().thenComparing(Employee::getName).thenComparingInt(Employee::getId)` for salary descending, name ascending and an `int` ID ascending. |

Before typing a comparator, say the keys and their directions. Put `.reversed()` immediately after the comparator whose order you want to flip. If null names belong last, use `.thenComparing(Employee::getName, Comparator.nullsLast(Comparator.naturalOrder()))`. Check a tie and an empty input. Explicitly sort map keys when the prompt requires ordering. Use `long` and cast **before** multiplying when `int` may overflow. Use `Integer.compare` or a typed comparator instead of subtraction.

### Worked Java example

For active employees, return the best-paid employee, breaking salary ties in favor of the smaller ID. Keep an empty result as an `Optional`.

```java
Comparator<Employee> bySalaryThenPreferredId = Comparator.comparingLong(Employee::getSalary)
        .thenComparing(Comparator.comparingLong(Employee::getId).reversed());

Optional<Employee> winner = employees.stream()
        .filter(Employee::isActive)
        .max(bySalaryThenPreferredId);
```

If salary 90 is shared by IDs 8 and 3, the comparison makes ID 3 the better candidate. If the prompt permits a loop, maintain the best active employee seen so far under the same comparator. If it asks for Streams only, use the pipeline. Test an empty list, a tie, and an inactive employee with a larger salary.

### Worked Java answers — collections, grouping and sorting

**Count occurrences.** Given a list of strings, return one entry per distinct string. For `[A, A, B]`, the counts are `A=2` and `B=1`. Use the loop if ordinary Java is allowed and the stream when the question requests it.

```java
static Map<String, Integer> countValues(List<String> values) {
    Map<String, Integer> counts = new HashMap<>();
    for (String value : values) {
        counts.merge(value, 1, Integer::sum);
    }
    return counts;
}

static Map<String, Long> countValuesWithStreams(List<String> values) {
    return values.stream().collect(
            Collectors.groupingBy(Function.identity(), Collectors.counting()));
}
```

Both take `O(n)` expected time and `O(k)` space for `k` distinct values. An empty input gives an empty map. Use the required key ordering if the judge specifies one.

**Group employees.** Return one list for each department. For two employees in Trading and one in Risk, collect two items under Trading and one under Risk. This example assumes each employee has a department.

```java
static Map<String, List<Employee>> groupEmployees(List<Employee> employees) {
    Map<String, List<Employee>> groups = new HashMap<>();
    for (Employee employee : employees) {
        groups.computeIfAbsent(employee.getDepartment(), key -> new ArrayList<>()).add(employee);
    }
    return groups;
}

static Map<String, List<Employee>> groupEmployeesWithStreams(List<Employee> employees) {
    return employees.stream().collect(Collectors.groupingBy(Employee::getDepartment));
}
```

Both build the result in expected `O(n)` time and use `O(n)` space for the output lists. If the caller requests department **counts**, change the downstream collector to `Collectors.counting()`.

**Sort employees.** Order by salary descending, name ascending with null names last, then ID ascending. If the salaries are equal, `Ann` comes before `Zoë` and a null name comes after both. If salary and name tie, the smaller ID comes first.

```java
static List<Employee> sortEmployees(List<Employee> employees) {
    Comparator<Employee> order = Comparator.comparingLong(Employee::getSalary)
            .reversed()
            .thenComparing(Employee::getName, Comparator.nullsLast(Comparator.naturalOrder()))
            .thenComparingLong(Employee::getId);
    return employees.stream().sorted(order).toList();
}
```

For a sequential stream, sorting takes `O(n log n)` time and `O(n)` space for buffering and the result. The result above is unmodifiable. Use the mutable result type the prompt specifies if later operations need to edit the list.

### Task 05 — Core Java recall

| Check | Recall from a blank editor |
|---|---|
| Empty `Optional` | `winner.orElseThrow(() -> new NoSuchElementException("No winner"))` if empty input is an error. Keep the `Optional` when empty is a valid result. `orElseGet(this::fallback)` computes the fallback only when absent. |
| Duplicate map key | With salaries represented as `long` minor units, `Collectors.toMap(Employee::getId, Employee::getSalary, Long::max)` keeps the largest salary for an ID. Use `Double::max` for a `double` accessor and the two-argument overload when duplicate keys should fail. |
| Arithmetic overflow | `long amount = (long) price * quantity` widens before multiplication when both inputs are `int`. Use `Math.multiplyExact(price, quantity)` with `long` operands when overflow must be detected. |
| Inclusive binary search | Start `lo = 0, hi = a.length - 1`. Continue while `lo <= hi`, using `mid = lo + (hi - lo) / 2`. Move to `mid + 1` or `mid - 1` when the value is unequal. Return `-1` if absent. |

Dry-run the search with an empty array, a one-item match and a target past the last element. If asked for the first duplicate, record a match and continue left with `hi = mid - 1`.

## Spring recall map — route, store and HTTP result

Use the route in the prompt consistently. The Booking lookup uses `/hotel/{id}`. In a controller with `@RequestMapping("/hotel")`, the GET method mapping is `@GetMapping("/{id}")`. Use `@GetMapping("/hotel/{id}")` with no class-level path prefix.

```mermaid
flowchart LR
    GET[GET - bind ID] --> Read[Read-only service]
    Read --> Lookup[Repository returns Optional]
    Lookup -->|Present| DTO[Map entity to DTO]
    Lookup -->|Empty| Advice[Exception advice returns 404 JSON]
    DTO --> OK[200 JSON]
    POST[POST - bind and validate JSON] -->|Valid| Write[Transactional service saves entity]
    POST -->|Invalid| Invalid[400 by validation]
    Write --> Created[201 with saved DTO]
```

| Place | Syntax to recreate |
|---|---|
| Controller | `@RestController`, constructor accepting the service and assigning it to a `private final` field, `@GetMapping("/{id}")`, `@PathVariable("id") Long id`. |
| POST and DTOs | `@PostMapping`, `@Valid @RequestBody CreateHotelRequest request`. `record CreateHotelRequest(@NotBlank String name, @NotNull @Positive Long cityId) {}`. A response record carries the fields the client expects. Return `ResponseEntity.status(HttpStatus.CREATED).body(dto)`. |
| Service | `@Service`, `@Transactional(readOnly = true)` for GET and `@Transactional` for create. Use `.orElseThrow(() -> new HotelNotFoundException(id))` and map to a DTO. For creation, use `request.name()` and `request.cityId()` to build the entity, then map the value returned by `repository.save(entity)`. |
| Repository and paging | `interface HotelRepository extends JpaRepository<Hotel, Long>`. Recall `Optional<Hotel> findByIdAndDeletedFalse(Long id)` and `Page<Hotel> findByCityIdAndDeletedFalse(Long cityId, Pageable pageable)` for an entity with `cityId` and `deleted` properties. Create a deterministic page request with `PageRequest.of(page, size, Sort.by("id"))` if the contract uses that order. |
| Entity | `@Entity`, `@Id`, a protected no-arg constructor, and `this.name = name` in the value constructor. Use `@GeneratedValue(strategy = GenerationType.IDENTITY)` for a database identity column. For optimistic locking, recall `@Version private long version`. |
| Error and test | `@RestControllerAdvice`, `@ExceptionHandler(HotelNotFoundException.class)`, `record ApiError(String code, String message) {}` and `ResponseEntity.status(HttpStatus.NOT_FOUND).body(error)`. In MockMvc, check `status().isOk()` plus `jsonPath(...)` for success, `status().isNotFound()` for missing ID and `status().isBadRequest()` for invalid POST. |
| Delegate and OpenAPI | A delegate forwards the operation to the service. For a generated route, recall `paths` → `/hotel/{id}` → `get` → `operationId` → `parameters` → `responses`, with `in: path`, `required: true` and `format: int64` for the ID. Implement the generated method and check the same HTTP responses. |
| Security follow-up | `@Bean SecurityFilterChain filterChain(HttpSecurity http) throws Exception`. A stateless example uses `http.sessionManagement(s -> s.sessionCreationPolicy(SessionCreationPolicy.STATELESS)).authorizeHttpRequests(a -> a.requestMatchers("/actuator/health").permitAll().anyRequest().denyAll()).build()`. Choose endpoint access and any CSRF changes from the scaffold and its credential model. |

## Closed-book recall — draw, type, check, repeat

Use the shape of the page as a cue for the next step. Rebuild each map with the guide closed, then type from the map you drew. One correct attempt from memory plus a changed requirement gives you a better readiness check than recognizing code on the page.

```mermaid
flowchart LR
    A[Read the prompt] --> B[Say the return type or HTTP contract]
    B --> C[Redraw the relevant branch from memory]
    C --> D[Type the smallest working version]
    D --> E[Test one edge case]
    E --> F[Check only the missed line]
    F --> G[Close the guide and retype it]
    G --> H[Repeat later with a changed requirement]
```

| Where in this checklist | Closed-book rep |
|---|---|
| Rows 02–05 | Count `[A, A, B]`, then write max and sort. Change one tie-break and check it with two equal salaries. |
| Rows 06–08 | Draw the GET flow, then write route, lookup, DTO and `404`. Change to POST and write validation plus `201`. |
| Rows 19–20 | Repeat the weak Java and Spring branches under the existing timeboxes. Compare your output against one test. |

**If you blank while typing**, say the next operation in plain English, then write the simplest equivalent. “Read the old count or zero and add one” becomes `counts.put(key, counts.getOrDefault(key, 0) + 1)`. For Spring, write `GET /hotel/{id} → 200 or 404` as a comment, then reconstruct the handler and lookup. If the prompt requires Streams or a generated handler, use the plain-English steps to recover the required form.

## Spring OA rehearsal

Start from the tests and project’s build file. Confirm the method and path, which fields come from the path/query/body, the response shape, and whether the task requires persistence. Follow the existing package and dependency conventions.

### Code-first vs contract-first — what changes

The decision is **where you define the HTTP contract**. In code-first Spring MVC, the controller and DTOs define the route and payload. Springdoc can publish an OpenAPI description from that application. In contract-first development, the reviewed OpenAPI spec defines the route and payload. A configured generator can produce Spring interfaces, controllers and wire DTOs from it. A team can also implement a contract-first spec by hand and test the implementation against the spec. [Springdoc](https://springdoc.org/) · [OpenAPI Spring generator](https://openapi-generator.tech/docs/generators/spring/)

| Decision | Code-first Spring MVC | Contract-first OpenAPI with generation |
|---|---|---|
| Best fit | Small service, one owning team, or an assessment with an existing annotated controller. | Shared API with independent consumers, parallel frontend/backend work, or a scaffold already built around generated APIs. |
| Advantage | Fewer build steps. Route, binding and handler are easy to follow in the same source file. Can publish docs from the implementation. | Consumers can review the contract early and generate clients or mocks. CI can diff the spec and catch breaking changes when configured. |
| Cost | Teams still need tests and review to catch accidental changes to paths, JSON fields or status codes. Independently maintained docs can drift. | Regeneration, generator version pinning and DTO mapping add work. An incorrect spec or unimplemented handler can still fail at runtime. |
| Change a public route or field | Change the controller or DTO, update tests and republish the docs. | Review the spec change, check consumer compatibility, regenerate, update the adapter and run HTTP tests. Edit owned code and the spec so regenerated output is reproducible. |
| Request time | Spring MVC dispatches to your controller. | Spring MVC dispatches to generated or interface-based Java. Generation runs at build time. Both versions still do the same lookup, transaction and serialization work. |

**What is a delegate?** It is a Java collaborator the controller hands an operation to. In Booking, `HotelApiDelegate` is a plain interface with a method `HotelResponse getHotel(Long id)`. The `HotelServiceApiDelegate` Spring component implements it and forwards the call to its constructor-injected service. A small annotated controller can call the service directly. A generated controller uses the same idea so it can own routing while a developer-owned component supplies the behavior. In the `interfaceOnly=true` variant, you register a controller that implements the generated `HotelApi` interface and can call the service directly.

```mermaid
flowchart LR
    Client[GET /hotel/1] --> MVC[Spring MVC]
    MVC --> Manual[Hand-written HotelController]
    Manual --> WrittenDelegate[Booking HotelServiceApiDelegate]
    WrittenDelegate --> Service[HotelService]
    MVC --> Generated[Generated HotelApiController]
    YAML[OpenAPI YAML] -->|Build-time generation| Generated
    Generated --> OwnedHandler[Your generated-interface delegate bean]
    OwnedHandler --> Service
    Service --> Repo[Repository and database]
    Service --> Mapper[DTO mapping]
```

**Trace it aloud.** The manual controller binds `id` and forwards it through Booking's delegate. The generated controller binds `id` through the generated API mapping and calls your delegate implementation. Both end in `HotelService.getHotel(id)`. An active row becomes a `200` response. An empty lookup throws `ResourceNotFoundException` and the advice returns `404`. The generated variant also maps the service DTO to its generated wire type.

| HTTP detail | Java syntax you own in code-first | YAML syntax you own in contract-first |
|---|---|---|
| Route and handler | `@GetMapping("/hotel/{id}")`, method `getHotel(...)` | `paths` → `/hotel/{id}` → `get` → `operationId: getHotel` |
| Path binding | `@PathVariable("id") Long id` | `name: id`, `in: path`, `required: true`, `schema: { type: integer, format: int64 }` |
| Query or JSON input | `@RequestParam` or `@Valid @RequestBody` | `parameters` with `in: query`, or `requestBody` → `content` → `application/json` → `schema` |
| Responses | Return DTO or `ResponseEntity` and map domain exceptions in advice | Declare `responses` → `'200'` or `'404'` → `content` → `schema` → `$ref`. In Java, the adapter and advice still produce those results. |

**OA decision.** Inspect the build and the existing route before writing code. If the tests target an annotated controller, follow that scaffold. If the build generates an API from YAML, inspect the generated method and implement its interface. Test the same `200`, `404` and JSON fields in either case.

### Trace `GET /hotel/1`

| Request | HTTP contract |
|---|---|
| `GET /hotel/1` | Path variable `id=1` binds to a `Long`. An active hotel returns `200 OK` with a JSON `HotelResponse`. The Booking test checks `id=1`, `name="City Center Hotel"`, `cityId=1`, and `deleted=false`. |
| `GET /hotel/5` | An unknown or soft-deleted hotel returns `404 Not Found` with a JSON `ErrorResponse`. The test checks `message="Hotel not found with id: 5"`. The body also has `timestamp`, `status`, `error`, and `path`. |
| `GET /hotel/abc` | Spring MVC rejects the non-numeric path value as `400 Bad Request` during `Long` conversion. The repository is never called. |

**Request and response.** Draw the happy path first. Add the `404` branch at the service lookup.

```mermaid
sequenceDiagram
    actor Client
    participant MVC as Spring MVC
    participant Ctrl as HotelController
    participant Api as HotelServiceApiDelegate
    participant Svc as HotelService
    participant Repo as HotelRepository
    participant DB as Database
    participant Map as HotelMapper
    participant Err as RestExceptionHandler

    Client->>MVC: GET /hotel/1
    MVC->>Ctrl: getHotel(1L)
    Ctrl->>Api: getHotel(1L)
    Api->>Svc: getHotel(1L)
    Svc->>Repo: findByIdAndDeletedFalse(1L)
    Repo->>DB: Find hotel by id and deleted=false
    DB-->>Repo: Row or no match
    Repo-->>Svc: Optional of Hotel
    alt Active hotel found
        Svc->>Map: toResponse(hotel)
        Map-->>Svc: HotelResponse
        Svc-->>Api: HotelResponse
        Api-->>Ctrl: HotelResponse
        Ctrl-->>MVC: HotelResponse
        MVC-->>Client: 200 OK with JSON
    else No active hotel
        Note over Ctrl,Svc: ResourceNotFoundException unwinds through the delegate and controller
        Ctrl-->>MVC: ResourceNotFoundException
        MVC->>Err: handleResourceNotFound(exception, request)
        Err-->>MVC: 404 response with ErrorResponse
        MVC-->>Client: 404 Not Found with JSON
    end
```

**Class dependencies.** Draw the controller, service, repository and mapper first. Add the interface and delegate when explaining the existing Booking design.

```mermaid
classDiagram
    class HotelApiDelegate {
        <<interface>>
    }
    class HotelRepository {
        <<interface>>
    }
    HotelController --> HotelApiDelegate : calls getHotel
    HotelServiceApiDelegate ..|> HotelApiDelegate
    HotelServiceApiDelegate --> HotelService : forwards getHotel
    HotelService --> HotelRepository : queries active hotel
    HotelRepository ..> Hotel : returns through Optional
    HotelService --> HotelMapper : maps inside transaction
    HotelMapper ..> Hotel : reads fields and city
    HotelMapper ..> HotelResponse : creates DTO
    SpringMVC ..> RestExceptionHandler : handles missing hotel
    RestExceptionHandler ..> ErrorResponse : creates error DTO
```

**Say it aloud.** “`GET /hotel/{id}` is a read-only lookup. Spring binds the ID, and the controller delegates to the service. The service queries by ID with the soft-delete filter, then maps the entity and its city fields to `HotelResponse` within the read transaction. Spring serializes that DTO as `200` JSON. An empty lookup follows the exception handler to `404` JSON.”

**Defend the boundaries.** The explicit DTO keeps the HTTP fields stable as JPA mappings change. `Hotel.city` is lazy, and the mapper reads `city.name` while the transaction is open. The existing delegate forwards to the service and exposes an API interface. Direct controller-to-service injection is sufficient in a small scaffold that has no delegate contract.

### Code-first Spring MVC syntax to write from memory

**First pass.** Recreate the route, repository query, service lookup, `404` handler, and two MockMvc assertions from a blank editor. Use constructor injection with `private final` dependencies.

```java
@RestController
class HotelController {
    private final HotelApiDelegate hotelApiDelegate;

    HotelController(HotelApiDelegate hotelApiDelegate) {
        this.hotelApiDelegate = hotelApiDelegate;
    }

    @GetMapping("/hotel/{id}")
    public HotelResponse getHotel(@PathVariable("id") Long id) {
        return hotelApiDelegate.getHotel(id);
    }
}

interface HotelRepository extends JpaRepository<Hotel, Long> {
    Optional<Hotel> findByIdAndDeletedFalse(Long id);
}

// In the @Service, with final repository and mapper fields set by the constructor.
@Transactional(readOnly = true)
public HotelResponse getHotel(Long id) {
    Hotel hotel = hotelRepository.findByIdAndDeletedFalse(id)
            .orElseThrow(() -> new ResourceNotFoundException("Hotel not found with id: " + id));
    return hotelMapper.toResponse(hotel);
}

// In the @RestControllerAdvice.
@ExceptionHandler(ResourceNotFoundException.class)
public ResponseEntity<ErrorResponse> handleResourceNotFound(
        ResourceNotFoundException exception, HttpServletRequest request) {
    HttpStatus status = HttpStatus.NOT_FOUND;
    ErrorResponse response = new ErrorResponse(Instant.now(), status.value(),
            status.getReasonPhrase(), exception.getMessage(), request.getRequestURI());
    return ResponseEntity.status(status).body(response);
}
```

A returned DTO supplies the successful response body. Use `ResponseEntity<HotelResponse>` with `ResponseEntity.ok(dto)` when the prompt requires explicit control of status or headers.

```java
mockMvc.perform(get("/hotel/{id}", 1L))
        .andExpect(status().isOk())
        .andExpect(jsonPath("$.id").value(1));
mockMvc.perform(get("/hotel/{id}", 5L))
        .andExpect(status().isNotFound())
        .andExpect(jsonPath("$.message").value("Hotel not found with id: 5"));
```

**Next for the OA.** These write mappings assume `@RequestMapping("/hotel")` on the controller. Use the prompt’s path and response shape. In Spring Boot 3, import `jakarta.validation.Valid` when the scaffold has Bean Validation configured.

| Prompt | Syntax to recall |
|---|---|
| Create with validation | `@PostMapping`, `@Valid @RequestBody CreateHotelRequest request`, `repository.save(entity)`, `ResponseEntity.status(HttpStatus.CREATED).body(dto)` when creation requires `201` with a body. |
| Update by ID | `@PutMapping("/{id}")`, `@PathVariable("id") Long id`, `@RequestBody UpdateHotelRequest request`, service `@Transactional`. Load and change the entity according to the missing-ID and update rules. |
| Delete with an empty response | `@DeleteMapping("/{id}")`, `ResponseEntity<Void>`, `ResponseEntity.noContent().build()` for `204`. Follow the scaffold’s hard- or soft-delete rule. |
| Page results | `@RequestParam(defaultValue = "0") int page`, `@RequestParam(defaultValue = "20") int size`, `PageRequest.of(page, size, Sort.by("id"))`, `Page<Hotel>`, `pageResult.map(mapper::toResponse)`. |
| Test a JSON write | `mockMvc.perform(post("/hotel").contentType(MediaType.APPLICATION_JSON).content(json))`, then `status()` and `jsonPath(...)` assertions. |

### Run focused Booking tests

Run the focused tests, then the full suite. If you hit an unexpected `401` or `403`, compare the test setup and intended access policy with the security configuration. For a startup failure, trace the first causal exception. Keep working on the smallest complete endpoint before adding optional infrastructure.

From the Booking repository root, run the successful lookup, the unknown-ID lookup and the soft-delete flow.

```powershell
mvn '-Dtest=HotelControllerTest#getHotelReturnsHotelById+getHotelReturnsNotFoundForUnknownOrDeletedHotel+deleteHotelMarksHotelAsDeletedWithoutRemovingTheRow' test
```

If the default Maven repository blocks the drill, rerun the command from Booking with `-Dmaven.repo.local=./.m2repo` or dry-run the test methods and their assertions.

### Contract-first OpenAPI syntax to write from memory

**Write the contract first.** The template `{id}` and `name: id` must match. Path parameters require `required: true`. `integer` with `format: int64` gives the Spring generator a `Long` for this operation. `operationId` drives the operation name. Quote response keys such as `'200'`.

```yaml
openapi: 3.0.3
info:
  title: Booking GET practice
  version: '1.0.0'
paths:
  /hotel/{id}:
    get:
      tags: [Hotel]
      operationId: getHotel
      parameters:
        - name: id
          in: path
          required: true
          schema: { type: integer, format: int64 }
      responses:
        '200':
          description: Active hotel found
          content:
            application/json:
              schema:
                $ref: '#/components/schemas/BookingHotelResponse'
        '400':
          description: Invalid path ID
        '404':
          description: Hotel missing or soft-deleted
          content:
            application/json:
              schema:
                $ref: '#/components/schemas/BookingErrorResponse'
components:
  schemas:
    BookingHotelResponse:
      type: object
      required: [id, name, address, latitude, longitude, cityId, cityName, deleted]
      properties:
        id: { type: integer, format: int64 }
        name: { type: string }
        address: { type: string }
        latitude: { type: number, format: double }
        longitude: { type: number, format: double }
        cityId: { type: integer, format: int64 }
        cityName: { type: string }
        deleted: { type: boolean }
    BookingErrorResponse:
      type: object
      required: [timestamp, status, error, message, path]
      properties:
        timestamp: { type: string, format: date-time }
        status: { type: integer, format: int32 }
        error: { type: string }
        message: { type: string }
        path: { type: string }
```

Booking's default build uses the hand-written route. The contract-first adapter passed the three focused tests in a temporary Booking copy with the generated route and the existing service, repository and advice.

**Wire the generated operation.** In a configured Maven project, run `mvn generate-sources`, then check the generated `HotelApiDelegate` signature and imports. For a local reproduction, these are the Maven settings corresponding to the generated example.

| Setting | Value |
|---|---|
| Plugin and goal | `org.openapitools:openapi-generator-maven-plugin:7.26.0`, goal `generate` |
| Input | `inputSpec=${project.basedir}/src/main/resources/booking-get.yaml`, `generatorName=spring`, `library=spring-boot` |
| Packages | `apiPackage=org.chijai.booking.generated.api`, `modelPackage=org.chijai.booking.generated.model` |
| `configOptions` | `useSpringBoot3=true`, `useTags=true`, `delegatePattern=true`, `useResponseEntity=true` |
| Minimal documentation options | `documentationProvider=none`, `annotationLibrary=none`, `openApiNullable=false`, `useSwaggerUI=false` |
| Generated files | Generate APIs and models. Set `supportingFilesToGenerate=ApiUtil.java` to include the utility used by the generated delegate stub. |
| Dependency | Use `spring-boot-starter-validation` for generated Jakarta validation annotations and runtime validation. |

Register the adapter under the application's component scan. When switching to the generated route, let it be the single mapping for `GET /hotel/{id}`. Use the existing build settings when the scaffold already has a generator.

```java
@Component
class GeneratedHotelHandler implements HotelApiDelegate {
    private final HotelService service;

    GeneratedHotelHandler(HotelService service) {
        this.service = service;
    }

    @Override
    public ResponseEntity<BookingHotelResponse> getHotel(Long id) {
        HotelResponse hotel = service.getHotel(id);
        return ResponseEntity.ok(new BookingHotelResponse(
                hotel.id(), hotel.name(), hotel.address(), hotel.latitude(),
                hotel.longitude(), hotel.cityId(), hotel.cityName(), hotel.deleted()));
    }
}
```

Import the **generated** `HotelApiDelegate` and `BookingHotelResponse` plus Booking's `HotelService` and `HotelResponse`. The service still enforces the soft-delete rule. Booking's existing exception advice can serialize the `404` JSON because its fields match the schema. Check the generated implementation path if an unimplemented delegate returns `501`. For an interface-only scaffold, the adapter implements `HotelApi` as a `@RestController` with the generated signature.

**Rehearse both.** In Java, write `@GetMapping` → `@PathVariable` → service call → `ResponseEntity` or DTO. In YAML, write `paths` → HTTP verb → `operationId` → `parameters` → `responses` → `content` → `schema` → `$ref`. Run the same `200` and `404` assertions for either route.

| Booking Java source | Reuse |
|---|---|
| [HotelController.java](../../../../Booking/src/main/java/org/chijai/booking/controller/HotelController.java) | Read the hand-written route and path binding. |
| [HotelControllerTest.java](../../../../Booking/src/test/java/org/chijai/booking/HotelControllerTest.java) | Check the expected status and JSON for success, missing ID and soft deletion. |
| [HotelApiDelegate.java](../../../../Booking/src/main/java/org/chijai/booking/api/HotelApiDelegate.java) | See the hand-written interface the Booking controller depends on. |
| [HotelServiceApiDelegate.java](../../../../Booking/src/main/java/org/chijai/booking/api/HotelServiceApiDelegate.java) | Existing hand-written example of a thin adapter. Use the generated interface in the contract-first exercise. |
| [HotelService.java](../../../../Booking/src/main/java/org/chijai/booking/service/HotelService.java) | Reuse the transactional lookup and mapping in both approaches. |
| [RestExceptionHandler.java](../../../../Booking/src/main/java/org/chijai/booking/exception/RestExceptionHandler.java) | Reuse the `404` status and body. The focused tests exercise the same HTTP contract. |

### Spring repair exercise

| Failing assertion | Repair |
|---|---|
| `POST /orders` creates an order but returns `200` | Return `ResponseEntity.status(HttpStatus.CREATED).body(dto)` after the service succeeds. If the contract requires a `Location` header, use `ResponseEntity.created(uri).body(dto)`. |
| Blank `accountId` succeeds | Use `@NotBlank` on the request field, `@Valid @RequestBody` on the handler, and the scaffold's validation dependency. For generated models, encode the field as required and use a string constraint that rejects all-whitespace input. Check the generated validation and prove the `400` in a test. |
| Duplicate `clientOrderId` returns `500` | Put a unique constraint on the key at its required scope. An existence precheck can race. Map the known duplicate constraint or domain exception to `409 Conflict` in the advice. Other integrity failures need their own handling. |

Assert `isCreated()` and the ID field, `isBadRequest()` for a blank account, and `isConflict()` after resubmitting the same key. For contract-first POST, add `requestBody.required`, `content.application/json.schema`, and the advertised `201`, `400` and `409` responses to the YAML. The implementation and tests still enforce those outcomes.

For **POST**, validate the request body, create the resource through the service, and return the specified representation or location with the required creation status. For **PUT**, bind the path ID, apply the update or replacement behavior the prompt defines, and handle an absent resource according to that contract. Test a mismatched body ID if both IDs are supplied. For **pagination**, use the configured page-number convention, validated size, and a deterministic sort with a unique tie-break. Match the required JSON wrapper or list shape.

### Worked answer for the POST repair and paging

Assume `clientOrderId` is unique per account and the supplied scaffold has `OrderService` and `OrderDto`. Validate the input at the route, persist through the service, and return the DTO with the required status.

```java
record CreateOrderRequest(@NotBlank String accountId, @NotBlank String clientOrderId) {}

@PostMapping("/orders")
public ResponseEntity<OrderDto> create(@Valid @RequestBody CreateOrderRequest request) {
    OrderDto created = orderService.create(request);
    return ResponseEntity.status(HttpStatus.CREATED).body(created);
}

// In the exception advice
@ExceptionHandler(DuplicateOrderException.class)
public ResponseEntity<Void> duplicateOrder() {
    return ResponseEntity.status(HttpStatus.CONFLICT).build();
}
```

In the example, `409` has an empty body. Return the scaffold’s required error DTO if it specifies one. In the service, enforce a database unique constraint on `(account_id, client_order_id)`. Try the insert within a transaction and translate a violation of that named constraint into `DuplicateOrderException`. If the service translates before returning, flush inside that boundary so wrapped persistence exceptions are observed there. Let the failed transaction roll back. Test valid `201` with the response ID, blank account `400`, and duplicate key `409` with just one saved row.

For `PUT /hotel/{id}`, bind the path ID, validate the update DTO, and load the active record inside the write transaction. Update only the fields in the contract, map the saved or managed entity to the response, and preserve the missing-ID `404`. Test updates against a known ID and a missing ID. If the contract includes a body ID, test its mismatch rule.

For a zero-based paginated list, reject `page < 0` or `size < 1` and enforce the stated maximum size. Then create `PageRequest.of(page, size, Sort.by("id"))`. Pass it to the repository query and map the result with `Page.map`. Use the required fields for the response and test empty results, equal sort values and invalid bounds.

## API client fallback — a supplied URL and a Java method stub

If the prompt asks you to **consume** JSON from a supplied API, start with one GET, confirm the JSON fields, then add pagination, filtering and the requested output order. A Spring project with controller tests uses the Booking path in rows 06–08.

This practice example assumes a bare endpoint URL, Java 17 with Gson available, and a one-based response with `total_pages` and `data`. Each data item has a `category` and `name`. Return matching names in ascending order.

```java
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

static List<String> findNames(String endpoint, String category)
        throws IOException, InterruptedException {
    HttpClient client = HttpClient.newHttpClient();
    List<String> names = new ArrayList<>();
    int totalPages = 1;
    for (int page = 1; page <= totalPages; page++) {
        HttpRequest request = HttpRequest.newBuilder(URI.create(endpoint + "?page=" + page))
                .timeout(Duration.ofSeconds(5)).GET().build();
        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
        if (response.statusCode() != 200) {
            throw new IOException("Unexpected HTTP status: " + response.statusCode());
        }
        JsonObject body = JsonParser.parseString(response.body()).getAsJsonObject();
        if (page == 1) totalPages = body.get("total_pages").getAsInt();
        for (JsonElement item : body.getAsJsonArray("data")) {
            JsonObject row = item.getAsJsonObject();
            if (category.equals(row.get("category").getAsString())) {
                names.add(row.get("name").getAsString());
            }
        }
    }
    names.sort(Comparator.naturalOrder());
    return names;
}
```

Place the method in the supplied class and adapt its signature. Use the scaffold’s Java version and JSON library. Follow its query parameters, URL encoding, null policy and ordering. Test empty data, a match on the last page and a non-success response.

## SQL — draw the rows before writing the query

A row is like a card. `JOIN` matches cards from two piles and `WHERE` keeps the cards that pass a test. A group aggregate packs a pile into one summary card. A window function writes a label on each original card so you can choose which cards to keep.

**First question to ask:** What should one output row represent? The answer tells you whether to collapse a group, keep everyone tied at a rank, or pick exactly one winner.

```mermaid
mindmap
  root((What is one output row?))
    One department summary
      Group the employee cards
      COUNT and MAX
      HAVING filters summaries
    One employee at a top salary
      Keep the employee cards
      DENSE_RANK labels equal salaries alike
      Keep ranks 1 and 2
    One winning order per account
      Sort each account by time and ID
      ROW_NUMBER labels each order uniquely
      Keep row 1
```

Use departments `10 Risk`, `20 Trading`, and `30 Operations`. These are the employee cards for the first two queries.

| Department | Employees as `id: salary` | Active status |
|---|---|---|
| 10 | `101: 120`, `102: 120`, `103: 100`, `104: 90` | Active |
| 10 | `105: 150` | Inactive |
| 20 | `201: 80` | Active |
| 20 | `202: NULL` | Inactive |
| 30 | Empty | |

### Departments with at least two active employees

```sql
SELECT d.id, COUNT(*) AS employee_count, MAX(e.salary) AS max_salary
FROM departments d
JOIN employees e ON e.department_id = d.id
WHERE e.active = TRUE
GROUP BY d.id
HAVING COUNT(*) >= 2
ORDER BY d.id;
```

**Think of it as counting the cards on each team's desk.** Match employees to departments, remove inactive employees, and make one summary for each remaining department. The threshold applies to the summary.

```mermaid
flowchart TD
    A[JOIN matches employee cards to departments] --> B[WHERE active keeps five employee cards]
    B --> C[GROUP BY department makes two summaries]
    C --> R[Risk has 4 active employees and max salary 120]
    C --> T[Trading has 1 active employee and max salary 80]
    R --> H[HAVING count at least 2 keeps Risk]
    T --> X[Trading drops out]
```

**Trace.** Operations has no match in the inner join. Employee `105` has the highest salary in Risk and is filtered out before `MAX`. Trading forms a group and then fails `HAVING`. The final row is `(id=10, employee_count=4, max_salary=120)`. `WHERE` asks a question about one employee. `HAVING` asks a question about a department summary.

If the question includes departments with zero active employees, put the active predicate in the `LEFT JOIN` condition and use `COUNT(e.id)` for zero. Remove the `HAVING` threshold if zero-count departments must appear.

### Top two distinct salaries with ties

```sql
WITH ranked AS (
    SELECT e.*,
           DENSE_RANK() OVER (
               PARTITION BY department_id ORDER BY salary DESC
           ) AS salary_rank
    FROM employees e
    WHERE salary IS NOT NULL
)
SELECT id, department_id, salary
FROM ranked
WHERE salary_rank <= 2
ORDER BY department_id, salary_rank, id;
```

**Think of this as salary ladders.** Build one ladder per department. Everyone with the same salary stands on the same rung. Keep everyone standing on either of the first two rungs. Each surviving row still represents an employee.

```mermaid
flowchart LR
    D[Eligible salaries] --> R[Dept 10]
    D --> T[Dept 20]
    R --> R1[Rank 1 - 150 - employee 105]
    R --> R2[Rank 2 - 120 - employees 101 and 102]
    R --> R3[Rank 3 and below - excluded]
    T --> T1[Rank 1 - 80 - employee 201]
```

**Trace.** `WHERE salary IS NOT NULL` excludes `202`. This query includes inactive employee `105`. To rank active employees only, add `AND active = TRUE` **inside** the CTE so ranks are computed over the eligible people. The result in order is `105`, `101`, `102`, `201`. `DENSE_RANK` on `120, 120, 100` gives `1, 1, 2`. `RANK` gives `1, 1, 3`. Adding `id` to the window sort would split equal salaries into different ranks. Keep `id` in the final `ORDER BY` to make their display order deterministic.

### Latest order per account

The ID breaks equal-time ties. Match the prompt’s timestamp null policy and SQL dialect.

```sql
WITH ordered AS (
    SELECT id, account_id, created_at,
           ROW_NUMBER() OVER (
               PARTITION BY account_id ORDER BY created_at DESC, id DESC
           ) AS rn
    FROM orders
)
SELECT id, account_id, created_at
FROM ordered
WHERE rn = 1
ORDER BY account_id;
```

**Think of this as sorting each account's inbox.** Make one pile per account. Put newer orders on top. For the same timestamp, put the larger `id` on top. Number each pile from 1, then take the top card.

```mermaid
flowchart LR
    O[Order cards] --> A[Account A in descending time and ID]
    O --> B[Account B in descending time and ID]
    A --> A1[1 - ID 13 at 10:00 - keep]
    A --> A2[2 - ID 12 at 10:00 - skip]
    A --> A3[3 - ID 11 at 09:00 - skip]
    B --> B1[1 - ID 22 at 09:30 - keep]
    B --> B2[2 - ID 21 at 08:00 - skip]
```

**Trace.** The result is order `13` for A and `22` for B. `ROW_NUMBER` assigns a different label to every row in its account. The ID resolves the A tie because `13 > 12`. `MAX(created_at)` alone gives a timestamp. Joining that maximum back to A would return both orders `12` and `13`. The outer `WHERE rn = 1` applies after the row numbers have been computed. The final `ORDER BY account_id` controls display order.

### Orders without executions

Keep one output row per unmatched order. When a subquery can produce nulls, `NOT EXISTS` avoids the null behavior of `NOT IN`.

```sql
SELECT o.id
FROM orders o
WHERE NOT EXISTS (
    SELECT 1
    FROM executions e
    WHERE e.order_id = o.id
)
ORDER BY o.id;
```

For duplicate identities, group by the identity and use `HAVING COUNT(*) > 1`.

### Employees above their department average

The inner query uses the current employee’s department from the outer query. The output still has one row per qualifying employee. Equal-to-average salaries are excluded.

```sql
SELECT e.id, e.department_id, e.salary
FROM employees e
WHERE e.salary > (
    SELECT AVG(peer.salary)
    FROM employees peer
    WHERE peer.department_id = e.department_id
)
ORDER BY e.department_id, e.id;
```

Check empty input, ties, missing matches, duplicated join rows, and requested output aliases or ordering.

Cover each query and write its join, window, or anti-join skeleton. Check one missing match and two identical salaries.

### Scratchpad data

Run this once in an empty PostgreSQL scratchpad. Then type the queries above one at a time and compare the output with the walkthroughs. Order `13` has two executions and the fixture includes a null `order_id` for the anti-join check.

```sql
CREATE TABLE departments (id INT PRIMARY KEY);
CREATE TABLE employees (id INT PRIMARY KEY, department_id INT, salary INT, active BOOLEAN);
CREATE TABLE orders (id INT PRIMARY KEY, account_id VARCHAR(10), created_at TIMESTAMP);
CREATE TABLE executions (order_id INT);

INSERT INTO departments VALUES (10), (20), (30);
INSERT INTO employees VALUES
  (101, 10, 120, TRUE), (102, 10, 120, TRUE), (103, 10, 100, TRUE),
  (104, 10, 90, TRUE), (105, 10, 150, FALSE), (201, 20, 80, TRUE), (202, 20, NULL, FALSE);
INSERT INTO orders VALUES
  (11, 'A', TIMESTAMP '2026-11-28 09:00:00'), (12, 'A', TIMESTAMP '2026-11-28 10:00:00'),
  (13, 'A', TIMESTAMP '2026-11-28 10:00:00'), (21, 'B', TIMESTAMP '2026-11-28 08:00:00'),
  (22, 'B', TIMESTAMP '2026-11-28 09:30:00');
INSERT INTO executions VALUES (13), (13), (22), (NULL);
```

## Machine coding and low-level design

### Task 15 — LLD method

1. **State the contract.** Name the operations, valid inputs, and duplicate or failure outcomes. Keep the scaffold’s public signatures.
2. **Write the invariant and state owner.** For reservations, available capacity plus active quantities always equals total capacity. One tracker owns both the counter and the reservation map.
3. **Choose storage and the atomic boundary.** A map answers lookups by ID. A reserve or release checks and updates both fields as one operation. If calls can overlap, use a lock or single writer for that boundary.
4. **Prove it with tests.** Exercise success, rejected operations, repeated release and ID reuse. Rejection leaves state unchanged. Defend the cost of retaining released IDs and say when the retention policy needs to change.

### Worked example — in-memory reservation tracker

One item has a fixed capacity. Implement `reserve(id, quantity)` and `release(id)`. Reserve requires a new nonblank ID, a positive quantity, and enough capacity. Release requires an active reservation and restores its quantity once. A rejected operation returns `false` and leaves state unchanged. A failed reservation can be retried after capacity is freed.

**State and invariant.** Keep `available` and a map from ID to `Reservation(quantity, released)`. At all times, `available >= 0` and `available + sum(active quantities) == capacity`. Keep released entries because this version needs to reject ID reuse.

```java
import java.util.HashMap;
import java.util.Map;

final class ReservationTracker {
    private record Reservation(int quantity, boolean released) {}

    private final Map<String, Reservation> reservations = new HashMap<>();
    private int available;

    ReservationTracker(int capacity) {
        if (capacity < 0) throw new IllegalArgumentException("Negative capacity");
        available = capacity;
    }

    synchronized boolean reserve(String id, int quantity) {
        if (id == null || id.isBlank() || quantity <= 0 || quantity > available
                || reservations.containsKey(id)) {
            return false;
        }
        reservations.put(id, new Reservation(quantity, false));
        available -= quantity;
        return true;
    }

    synchronized boolean release(String id) {
        Reservation reservation = reservations.get(id);
        if (reservation == null || reservation.released()) return false;
        reservations.put(id, new Reservation(reservation.quantity(), true));
        available += reservation.quantity();
        return true;
    }

    synchronized int available() {
        return available;
    }
}
```

With capacity 5, reserve 3 for A and expect 2 left. Try to reserve 3 for B and expect rejection with 2 left. Release A and expect 5 left. A second release or reuse of A’s ID must leave 5. If threading is required, protect the checks and both updates under one service-level lock or one state owner. A concurrent map protects individual map operations, while the invariant also spans `available`. Map lookup gives average constant time per operation. Keeping released IDs costs space proportional to successful requests, so clarify the retention policy if asked about long-lived use.

**Must do.** Cover the Java and recreate both operations. After releasing A, retry B and expect success. Use the LRU section below for a state-ownership transfer exercise.

## Task 18 — DSA practice

**Do these four first.** Each gives you a different pattern. State the invariant, code the main loop, and run the check before reading the worked solution.

1. **Intervals.** Test one contained interval and two touching intervals. [56. Merge Intervals](https://leetcode.com/problems/merge-intervals/)
2. **Heap and stateful class.** Test duplicates and fewer than `k` initial values. [703. Kth Largest Element in a Stream](https://leetcode.com/problems/kth-largest-element-in-a-stream/)
3. **Grid traversal.** Test diagonal land and an all-water grid. Mark a cell when adding it to the queue. [200. Number of Islands](https://leetcode.com/problems/number-of-islands/)
4. **Sliding window.** Explain `right - left + 1` and test `k <= 1`. [713. Subarray Product Less Than K](https://leetcode.com/problems/subarray-product-less-than-k/)

For a short warm-up, use [20. Valid Parentheses](https://leetcode.com/problems/valid-parentheses/). If stack recall is already fast, use [2696. Minimum String Length After Removing Substrings](https://leetcode.com/problems/minimum-string-length-after-removing-substrings/) once for cascading removal. Both are in the Core 10.

- **4:30–6:10** — Start with the four above, then attempt the other six core problems below. Recode the two weakest before checking Java.
- **6:10–6:25** — Take a break.
- **6:25–7:20** — Use the Stretch 9 below for cold recognition and spend the last ten minutes repairing your biggest gap. Cut this block first if time is tight.

**Stretch recall — 696. Count Binary Substrings.** Start with `AAA | BBBB` and rehearse `availableCharacters >= requiredCharacters`. Both complete versions and the four comparison comments are under **696. Count Binary Substrings** below.

## DSA problems and solutions

Use the four highest-priority problems first, then continue through the Core 10. Each question includes the reasoning, algorithm, complexity and checks. The existing dedicated Java files are linked alongside their full algorithm. Other solutions include their Java here. Use the judge’s supplied class and signature and add the collection imports you use.

### Core 10 in practice order

#### 56. Merge Intervals

Medium · [LeetCode 56](https://leetcode.com/problems/merge-intervals/) · [IntervalSortByStart.java](../../src/main/java/org/chijai/day1/Arrays/session4/Intervals/IntervalSortByStart.java)

**Problem.** Given closed intervals `[start, end]`, combine every overlapping group and return the disjoint intervals that cover the same points. Touching endpoints overlap.

**Example.** `[[5,7],[1,3],[3,4]] → [[1,4],[5,7]]`.

##### How to derive it in an interview

1. **Notice.** Ask what makes an interval safe to output. Without an ordering, a later input can bridge groups you thought were separate. For closed intervals, start equal to end counts as overlap.
2. **Rule out.** Repeatedly comparing and merging pairs can revisit the same groups. Sort by start so that when a new start is beyond the current merged end, every later start is beyond it too.
3. **Build.** Keep just the current group’s start and rightmost end. If a new interval overlaps, extend with `max`. Otherwise write the finished group and start a new one.
4. **Verify.** All emitted groups are final and disjoint. The open group is exactly the union of the current overlapping chain. A contained interval such as `[2,3]` inside `[1,5]` must leave the end at 5.

**Pattern.** Sort and sweep.

##### What to choose and what to skip

**What this reduces to and when to commit.** Union of closed intervals. Commit after identifying a certificate that a group is complete. In start order, the next start beyond the current end makes the current group final.

**Where to save time.** Keep the sort-and-scan once it meets the constraints. A heap helps schedule rooms, and counting coverage serves a different output. If input is already start-sorted, drop the sort.

**How I’d explain it aloud.** “I’ll sort by start and maintain one open merged interval. A start at or before its end extends it with `max`. A later start lets me emit the whole group because every future start is at least as late. I’ll test a contained interval and touching endpoints.”

**Trade-off.** The linked implementation converts the input into sortable interval objects and preserves input order at `O(n)` extra space. Sorting the original array saves that conversion if mutation is allowed. Already sorted input reduces the merge pass to `O(n)` time.

##### Complete algorithm

```text
sort intervals by start
if no intervals, return empty
active = first interval
for each next interval:
    if next.start <= active.end: active.end = max(active.end, next.end)
    else: emit active; active = next
emit active and return the merged list
```

**Java entry point.** `MergeIntervals.merge` in the linked DSA10days topic file.

**Complexity.** `O(n log n)` time and `O(n)` auxiliary space for the linked conversion and sort, plus the output.

**Checks.** Keep the larger end when one interval contains another and append the final interval. The linked implementation sorts its own interval list and preserves the caller’s order.

#### 703. Kth Largest in a Stream

Easy · [LeetCode 703](https://leetcode.com/problems/kth-largest-element-in-a-stream/) · [KthLargestInStream.java](../../src/main/java/org/chijai/day7/session1/heap/KthLargestInStream.java)

**Problem.** Build an object initialized with `k` and a starting array. Each `add(value)` inserts into the stream and returns the kth largest value seen so far, counting duplicates separately. The judge queries the kth largest only when enough values have been seen.

**Example.** `k=2, initial=[5,1]`. `add(5) → 5`, then `add(6) → 5`.

##### How to derive it in an interview

1. **Notice.** Read `add` as a repeated query on a growing stream. You need a cutoff value after every insertion. Duplicates occupy distinct ranks.
2. **Rule out.** Sorting the entire history per add repeats work. A max-heap exposes the largest item, which is usually the wrong endpoint. Keeping every value also spends more space than the repeated query needs.
3. **Build.** Once a value falls below the top `k`, the `k` values ahead of it cannot disappear. Keep only those winners. You need to eject the weakest winner quickly, so choose a min-heap.
4. **Verify.** After each insertion and optional removal, the heap holds the largest `min(k, seen)` values. With at least `k` values, its minimum is the exact kth largest.

**Pattern.** Bounded min-heap.

##### What to choose and what to skip

**What this reduces to and when to commit.** An exact rank after each insert. Commit to a size-`k` min-heap when you can explain that the result is the weakest member of the winners.

**Where to save time.** Skip sorting per update and skip keeping all items in a max-heap just to pop `k-1` of them on each query. Reconsider the structure if old values can expire or `k` changes.

**How I’d explain it aloud.** “I’ll keep only the largest `k` values seen so far. If an insertion gives me `k+1`, I discard the smallest. The minimum among the retained values is the kth largest, so each update takes logarithmic time in `k`.”

**Trade-off.** A size-`k` min-heap pays logarithmic work per add and retains only `k` values. Quickselect suits a one-off rank on a fixed array. It does not reuse a compact summary across repeated updates. Expiration or an increasing `k` can make discarded values relevant again.

##### Complete algorithm

```text
create an empty min-heap and store k
for each initial number, call add(number)
add(x):
    insert x into the heap
    if heap size exceeds k, remove its smallest number
    return the smallest retained number
```

**Java entry point.** `Optimal.add` in the linked DSA10days topic file.

**Complexity.** `O(n log(k+1))` initialization, `O(log(k+1))` per add, `O(k)` space.

**Checks.** The root comes from a min-heap. Use a max-heap only if you want a different invariant. Test duplicates and `k=1`.

#### 200. Number of Islands

Medium · [LeetCode 200](https://leetcode.com/problems/number-of-islands/) · [Islands.java](../../src/main/java/org/chijai/day8/graph/session1/Islands.java)

**Problem.** Count connected groups of land (`'1'`) in a rectangular grid of land and water (`'0'`). Cells connect only vertically or horizontally.

**Example.** `[[1,0,1],[1,0,0],[0,1,1]] → 3` (shown as digits for readability).

##### How to derive it in an interview

1. **Notice.** Treat a land cell as a vertex and its four land neighbors as edges. The question asks for connected components. Two cells can be in the same island even if they are far apart.
2. **Rule out.** Counting land cells or checking only immediate neighbors cannot trace winding paths. A traversal from each land cell also repeats work unless earlier traversals leave a visited mark.
3. **Build.** Scan for the first untouched land cell, count one island, and traverse everything reachable from it. DFS or BFS works. Use a BFS queue to avoid deep recursive calls and mark cells when enqueuing.
4. **Verify.** Every enqueued cell belongs to this island, and it can be enqueued only once. When the queue is empty, this whole component is done. A diagonal contact alone never joins components.

**Pattern.** Grid BFS.

##### What to choose and what to skip

**What this reduces to and when to commit.** Connected components with four-way adjacency. Commit to a full flood fill as soon as you see that one scan hit may represent a whole winding region.

**Where to save time.** Skip shortest-path reasoning because the route length never appears in the answer. Pick BFS or iterative DFS quickly. Ask about modifying the grid only if the contract leaves that open, since that determines whether you need a separate visited array.

**How I’d explain it aloud.** “I’ll scan for unvisited land. Each time I find some, I count one island and mark every cell reachable from it. Marking on enqueue prevents duplicate work. I’ll test diagonal cells because they should count as separate islands.”

**Trade-off.** The linked BFS uses a `visited` matrix and preserves the input. Marking the grid in place removes the matrix if mutation is allowed, though the queue can still grow. Recursive DFS is concise, but a large component can exhaust the call stack. A union-find structure becomes more attractive if cells are activated over time.

##### Complete algorithm

```text
create a visited grid and set islands = 0
scan every cell:
    if it is land and unvisited:
        islands++
        mark the cell visited and enqueue it
        while the queue is nonempty:
            remove the first cell
            for each of its four in-range neighbors:
                if neighbor is unvisited land, mark it and enqueue it
return islands
```

**Java entry point.** `BFSWithVisited.numIslands` in the linked DSA10days topic file.

**Complexity.** `O(rows × cols)` time and auxiliary space for the visited matrix and worst-case queue.

**Checks.** Diagonal land stays separate. The linked BFS marks a separate matrix and leaves the grid intact.

#### 713. Subarray Product Less Than K

Medium · [LeetCode 713](https://leetcode.com/problems/subarray-product-less-than-k/)

**Problem.** Given positive integers and a threshold `k`, count contiguous nonempty subarrays whose product is strictly below `k`.

**Example.** `[2,3,4], k=10 → 4` (`[2]`, `[3]`, `[4]`, `[2,3]`).

##### How to derive it in an interview

1. **Notice.** Fix a right endpoint and ask which starts give a valid subarray. Positive integer factors are at least one, so moving the start right can only preserve or lower the product.
2. **Rule out.** An incremental product for every start still considers quadratically many windows. The monotonic property means valid starts for a fixed right endpoint form a suffix. Once a start is invalid, extending farther right cannot make it valid again.
3. **Build.** Extend the right edge while keeping a running product. While it is at least `k`, drop factors from the left. The remaining valid starts run from `left` through `right`, so add `right - left + 1` at once.
4. **Verify.** After shrinking, the retained window is the longest valid suffix ending at `right`, or empty. Each subarray is counted at exactly one right endpoint. For `[2,3,4]` with `k=10`, the last step removes 2 and 3 and counts only `[4]`.

**Pattern.** Sliding window.

##### What to choose and what to skip

**What this reduces to and when to commit.** Count all qualifying subarrays with a monotone product bound. Commit once you can prove that for a fixed right endpoint, every suffix of a valid window remains valid.

**Where to save time.** Skip prefix sums and binary search once the validity boundary can move forward without retreating. Zero or negative values would require revisiting the proof and possibly the algorithm. Pin down the strict `< k` condition before coding.

**How I’d explain it aloud.** “I’ll fix the right endpoint and shrink from the left until the product drops below `k`. Every suffix of that window is valid because all values are positive integers. I’ll add the window length to the count. Each pointer moves forward at most `n` times.”

**Trade-off.** An incremental-product nested scan is straightforward but still quadratic. The moving window gains linear time because both boundaries only move forward. With zeros, division and the shortcut for `k <= 1` need separate handling. With negatives, the suffix argument itself breaks.

##### Java solution

```java
public static int subarrayProductLessThanK(int[] values, int k) {
    if (k <= 1) {
        return 0;
    }
    long product = 1;
    int left = 0;
    int answer = 0;
    for (int right = 0; right < values.length; right++) {
        product *= values[right];
        while (product >= k) {
            product /= values[left++];
        }
        answer += right - left + 1;
    }
    return answer;
}
```

**Complexity.** `O(n)` time, `O(1)` auxiliary space.

**Checks.** `k <= 1` yields zero. Exclude equality, use `long` for the intermediate product, and revisit the algorithm if zeros or negatives are allowed.

#### 20. Valid Parentheses

Easy · [LeetCode 20](https://leetcode.com/problems/valid-parentheses/) · [ValidParentheses.java](../../src/main/java/org/chijai/day5/stack/session3/ValidParentheses.java)

**Problem.** Given a string made up of `()`, `[]`, and `{}`, decide whether every opener is closed by the same bracket type in the correct nesting order.

**Example.** `"{[()]}" → true`, `"([)]" → false`.

##### How to derive it in an interview

1. **Notice.** Pick a nested example such as `([{}])`. The first `}` must close the most recent unmatched opener. An earlier opener cannot close while the inner one is still open.
2. **Rule out.** Try counting balance. A single balance loses bracket types, and one balance per type still accepts `([)]`. The missing information is the order of pending closers.
3. **Build.** Write down the expected closers as you read openers. The only operations you need are adding one expectation and removing the most recent one. That is a stack.
4. **Verify.** Before reading each character, the stack lists the closers still owed, with the next one at the top. A mismatched or unexpected closer fails immediately. Empty stack at the end means the whole input closed.

**Pattern.** Stack.

##### What to choose and what to skip

**What this reduces to and when to commit.** Nesting with type and order. Commit to a stack as soon as `([)]` shows that counts can balance while the nesting is invalid.

**Where to save time.** Drop frequency maps and recursive parsing for this contract. If the alphabet were just `(` and `)`, a depth counter with an early negative check would suffice.

**How I’d explain it aloud.** “A closer has to match the latest unmatched opener. I’ll push the expected closer and reject a mismatch immediately. At the end the stack must be empty. I’ll test `([)]` because the counts balance even though the nesting is wrong.”

**Trade-off.** A depth counter costs `O(1)` space and is sufficient for a single bracket type. Mixed nesting requires remembering the types in order, so the stack uses `O(depth)` logical state. The linked implementation uses `Stack` and copies the string to a character array. `ArrayDeque` with `charAt` preserves the same algorithm and avoids that full input copy.

##### Complete algorithm

```text
start with an empty stack of expected closers
for each character:
    if it is an opener, push the matching closer
    otherwise, fail if the stack is empty or pop() differs from the character
return whether the stack is empty
```

**Java entry point.** `Optimal.isValid` in the linked DSA10days topic file.

**Complexity.** `O(n)` time, `O(n)` auxiliary space.

**Checks.** Check a leading closer and a trailing opener. Counting bracket types alone misses `([)]`.

#### 121. Best Time to Buy and Sell Stock

Easy · [LeetCode 121](https://leetcode.com/problems/best-time-to-buy-and-sell-stock/) · [StockSeries1.java](../../src/main/java/org/chijai/day1/Arrays/session3/StockSeries1.java)

**Problem.** Given daily prices, return the largest profit from buying once and selling on a later day. You may skip the trade and return zero.

**Example.** `[9, 2, 7, 1, 4] → 5` (buy at 2 and sell at 7).

##### How to derive it in an interview

1. **Notice.** Fix a possible sell day. The only thing that matters about earlier days is the cheapest buy price. The order constraint matters more than finding the global minimum and maximum.
2. **Rule out.** Checking every earlier buy works but repeats the same search for each sell. Taking the global max minus the global min breaks on `[9, 2, 7]`, where the maximum comes first.
3. **Build.** As the sell day moves right, the previous minimum is still useful. Compare it with the new price and keep only the smaller one. Track the best profit separately so a late low price cannot erase an earlier winning trade.
4. **Verify.** After each day, `minimum` is the smallest price seen and `answer` is the best valid profit so far, including the option to skip. Updating the minimum before evaluating that day can add a zero-profit candidate, which never improves the result.

**Pattern.** One-pass minimum.

##### What to choose and what to skip

**What this reduces to and when to commit.** One buy, one later sell, and a single maximum. Commit to a running minimum once you see that each sell day has exactly one best buy price to consider.

**Where to save time.** Skip sorting because it erases chronology. Skip a DP table because two values hold all the state. If the interviewer adds repeated trades, a fee, or a cooldown, clarify the new rules before reusing this scan.

**How I’d explain it aloud.** “For any sell day, the cheapest earlier buy gives its best profit. I can carry that minimum forward and track the best profit separately. That’s one pass and constant extra space. On a falling market the answer stays zero.”

**Trade-off.** Brute force is a useful correctness baseline at `O(n²)`. A prefix-min array computes the same information with `O(n)` storage, and a running minimum compresses it to one value. Multiple trades, fees, or a cooldown change what state must be retained.

##### Complete algorithm

```text
minimum = infinity; profit = 0
for each price in order:
    minimum = min(minimum, price)
    profit = max(profit, price - minimum)
return profit
```

**Java entry point.** `LC121Optimal.maxProfit` in the linked DSA10days topic file.

**Complexity.** `O(n)` time, `O(1)` auxiliary space.

**Checks.** Check a descending sequence and a single price. A new minimum must never erase profit already found.

#### 1768. Merge Strings Alternately

Easy · [LeetCode 1768](https://leetcode.com/problems/merge-strings-alternately/)

**Problem.** Take alternating characters from the first and second strings, starting with the first. Once one is exhausted, append the rest of the other.

**Example.** `"ab"`, `"WXYZ" → "aWbXYZ"`.

##### How to derive it in an interview

1. **Notice.** Write the output order as `first[0], second[0], first[1], second[1], …`. Both inputs use the same index until one runs out. After that, only the longer one contributes.
2. **Rule out.** Two pointers and a separate remainder pass work. They add branching you do not need because the input indices advance in step whenever both have a character. Repeated `String` concatenation also rebuilds prefixes.
3. **Build.** Iterate one index to the longer length. Append from each input in the required order if it has that index. Use a `StringBuilder` so appending does not repeatedly copy the full answer.
4. **Verify.** Before index `i`, every existing character at smaller indices has been appended exactly once in the right order. Two independent bounds checks preserve this even when the lengths differ.

**Pattern.** StringBuilder.

##### What to choose and what to skip

**What this reduces to and when to commit.** Straight construction with a fixed output order. Commit to one shared index and two bounds checks as soon as you can trace unequal-length inputs.

**Where to save time.** Skip creating a queue or splitting the remainder into separate cases. A builder gives a simple linear implementation. Ask about Unicode code points only if the input contract goes beyond ordinary single-unit characters.

**How I’d explain it aloud.** “At each index I append from the first word and then the second, whenever that index exists. I iterate to the longer length, so those same checks handle the leftover suffix. Each character is appended once.”

**Trade-off.** A builder with one shared index avoids separate remainder logic. A two-pointer loop plus a tail append is equally valid and can express bulk appending clearly. Both take linear time and output space. If the unit becomes a Unicode code point, switch the traversal unit before reusing either implementation.

##### Java solution

```java
public static String mergeAlternately(String first, String second) {
    StringBuilder answer = new StringBuilder(first.length() + second.length());
    for (int i = 0; i < Math.max(first.length(), second.length()); i++) {
        if (i < first.length()) {
            answer.append(first.charAt(i));
        }
        if (i < second.length()) {
            answer.append(second.charAt(i));
        }
    }
    return answer.toString();
}
```

**Complexity.** `O(n+m)` time and `O(n+m)` buffer/output space.

**Checks.** Use two independent `if` checks. An `else if` would skip the second character whenever both inputs still have one.

#### 796. Rotate String

Easy · [LeetCode 796](https://leetcode.com/problems/rotate-string/)

**Problem.** Decide whether `goal` can be formed from `s` by repeated left rotations, moving the first character to the end each time. Zero rotations are allowed.

**Example.** `s="wxyz", goal="yzwx" → true`. `goal="yz" → false`.

##### How to derive it in an interview

1. **Notice.** Try rotating `wxyz` by two. The answer `yzwx` is a suffix followed by a prefix. Both pieces keep their order, and the output length cannot change.
2. **Rule out.** Generating all rotations makes up to `n` full strings. Comparing character counts would also accept reorderings that are not rotations. The only search you need is for one contiguous cyclic traversal.
3. **Build.** Lay down two copies of the input. A length-`n` window starting at any offset in the first copy now contains one entire rotation, even if it crosses the seam.
4. **Verify.** After checking equal lengths, test whether `goal` occurs in the doubled string. Every full-length match represents one legal offset. Reach for KMP only if a guaranteed linear search is required.

**Pattern.** String doubling.

##### What to choose and what to skip

**What this reduces to and when to commit.** Cyclic order with the same length. Commit to checking for a full-length substring in a doubled string once you can express a rotation as suffix plus prefix.

**Where to save time.** Drop anagrams and sorting because position order matters. Stop generating each rotated copy after recognizing the doubled representation. Use KMP if guaranteed linear search is a stated requirement. Avoid claiming Java `contains` gives that bound.

**How I’d explain it aloud.** “A rotation cuts the string once and moves the prefix to the end. Every such result appears across some length-`n` window in `s + s`. First I check equal lengths, then the substring match checks every offset.”

**Trade-off.** Doubling makes the cyclic check easy to implement and costs `O(n)` extra space. The search bound depends on the substring algorithm. For a guaranteed linear bound, run KMP with a prefix table and scan the doubled input virtually using modular indexing.

##### Java solution

```java
public static boolean rotateString(String s, String goal) {
    return s.length() == goal.length() && (s + s).contains(goal);
}
```

**Complexity.** `O(n)` extra space for doubling. Search time depends on the substring implementation and can be `O(n²)` with naive matching. KMP gives guaranteed `O(n)` time if required.

**Checks.** Length equality is essential. Test no rotation, repeated characters, and a goal of the wrong length.

#### 2696. Minimum Length After Removing Substrings

Easy · [LeetCode 2696](https://leetcode.com/problems/minimum-string-length-after-removing-substrings/)

**Problem.** Given an uppercase string, repeatedly delete adjacent `AB` or `CD`. Deletions can join previously separated characters. Return the smallest remaining length.

**Example.** `"AABB" → 0`. Removing the middle `AB` exposes a second `AB`.

##### How to derive it in an interview

1. **Notice.** Dry-run `AABB`. Removing the middle `AB` exposes a new adjacency. The next useful check is local to the deletion boundary.
2. **Rule out.** Repeated whole-string searches and rebuilds do unnecessary work. Also check whether grabbing the first pair could make the final answer worse. Current removable pairs cannot overlap, because first letters are `A/C` and second letters are `B/D`. Disjoint deletions commute, so either order reaches the same shorter string after both deletions.
3. **Build.** Keep the reduced prefix. When you append one character, the only newly possible pair is between it and the last survivor. That operation needs access to just one end of the prefix.
4. **Verify.** The stack is the fully reduced prefix. Pop when the new character completes `AB` or `CD`. Otherwise push it. A pop leaves a prefix of an already reduced string, so there is no internal pair left to rescan.

**Pattern.** Stack reduction.

##### What to choose and what to skip

**What this reduces to and when to commit.** Local reduction with cascading adjacency. Commit when you see that each new character can form a pair only with the last survivor, and that simultaneously removable pairs cannot overlap.

**Where to save time.** Skip repeated `replace` passes because each one rescans or rebuilds the string. Skip searching deletion orders after proving these rules allow disjoint deletions to commute. If the rules allowed overlapping matches, revisit whether eager removal is safe.

**How I’d explain it aloud.** “I’ll keep the fully reduced prefix on a stack. A new character either forms a removable pair with the top or joins the prefix. The rules have no overlapping matches, so choosing an available deletion is safe. `AABB` tests the chain reaction.”

**Trade-off.** Repeated string replacement is short but may rescan the string for every round. A stack or writable character buffer spends linear storage to preserve the only prefix that still matters. The character buffer can avoid boxing. Greedy removal depends on these exact deletion rules.

##### Java solution

```java
public static int minimumLengthAfterRemovingSubstrings(String s) {
    Deque<Character> stack = new ArrayDeque<>();
    for (char current : s.toCharArray()) {
        if (!stack.isEmpty()
                && (stack.peekLast() == 'A' && current == 'B'
                || stack.peekLast() == 'C' && current == 'D')) {
            stack.removeLast();
        } else {
            stack.addLast(current);
        }
    }
    return stack.size();
}
```

**Complexity.** `O(n)` time, `O(n)` auxiliary space.

**Checks.** The second pair is `CD`. Test an input where one deletion exposes another pair, and an input with no deletions.

#### 844. Backspace String Compare

Easy · [LeetCode 844](https://leetcode.com/problems/backspace-string-compare/)

**Problem.** A `#` deletes the most recent surviving character, if any. Compare the two strings after all deletions.

**Example.** `"xy##a"` and `"#a" → true` because both become `"a"`.

##### How to derive it in an interview

1. **Notice.** Imagine typing into an editor. An ordinary character goes at the end. `#` removes the last character that is still there. That is push and pop.
2. **Rule out.** Comparing raw positions can reject two strings that become equal after later edits. Simulate the edits on each string first.
3. **Build.** Read left to right. Use `Deque<Character> stack = new ArrayDeque<>()`. Call `push(c)` for a normal character. Call `pop()` for `#` when the stack has a character. Compare the two stacks by size, then pop and compare one character from each.
4. **Verify.** After each input character, the stack holds exactly what the editor would show so far. In `"xy##a"`, the stack goes `"x"` → `"xy"` → `"x"` → `""` → `"a"`. In `"#a"`, the first `#` leaves the empty stack alone, then `a` is pushed.

**Pattern.** Stack simulation.

##### What to choose and what to skip

**What this reduces to and when to commit.** Each edit affects the end of the text so far. Use the stack as soon as you see that only the last surviving character can be removed.

**Where to save time.** Use one helper to apply the edits to both strings. The top is the last surviving character, so popping from both stacks compares the results in the same right-to-left order. Compare the characters by value.

**How I’d explain it aloud.** “I’ll simulate typing each string. A normal character pushes onto the stack. A backspace pops when the stack has a character. The stack holds the edited text after every step, so I’ll compare the two final texts.”

**Trade-off.** The stack stores both edited strings in linear time and uses `O(n+m)` extra space. For an `O(1)` space follow-up, scan from right to left with a pending-backspace count and compare the next surviving characters.

##### Version 1 — Java stack solution using `push` and `pop`

```java
import java.util.ArrayDeque;
import java.util.Deque;

public static boolean backspaceCompare(String first, String second) {
    Deque<Character> firstStack = applyBackspaces(first);
    Deque<Character> secondStack = applyBackspaces(second);
    if (firstStack.size() != secondStack.size()) {
        return false;
    }
    while (!firstStack.isEmpty()) {
        if (!firstStack.pop().equals(secondStack.pop())) {
            return false;
        }
    }
    return true;
}

private static Deque<Character> applyBackspaces(String text) {
    Deque<Character> stack = new ArrayDeque<>();
    for (int i = 0; i < text.length(); i++) {
        char c = text.charAt(i);
        if (c == '#') {
            if (!stack.isEmpty()) {
                stack.pop();
            }
        } else {
            stack.push(c);
        }
    }
    return stack;
}
```

**Version 1 complexity.** `O(n+m)` time and `O(n+m)` worst-case auxiliary space for the stacks.

##### Version 2 — Reverse scan with constant space

`previousVisibleIndex` walks backwards, counting backspaces until it finds a character that survives or reaches the start. Advance the two strings independently. If either runs out, they match only if both have run out.

```java
public static boolean backspaceCompareConstantSpace(String first, String second) {
    int i = first.length() - 1;
    int j = second.length() - 1;
    while (i >= 0 || j >= 0) {
        i = previousVisibleIndex(first, i);
        j = previousVisibleIndex(second, j);
        if (i < 0 || j < 0) {
            return i == j;
        }
        if (first.charAt(i--) != second.charAt(j--)) {
            return false;
        }
    }
    return true;
}

private static int previousVisibleIndex(String value, int index) {
    int skipped = 0;
    while (index >= 0) {
        if (value.charAt(index) == '#') {
            skipped++;
            index--;
        } else if (skipped > 0) {
            skipped--;
            index--;
        } else {
            break;
        }
    }
    return index;
}
```

**Version 2 complexity.** `O(n+m)` time and `O(1)` auxiliary space. The indices only move left.

**Checks.** `"a##"` and `"#"` both become empty. `"a#"` and `"a"` differ. `"ab#c"` and `"ad#c"` both become `"ac"`.

### Stretch 9

#### 160. Intersection of Two Linked Lists

Easy · [LeetCode 160](https://leetcode.com/problems/intersection-of-two-linked-lists/) · [Intersection.java](../../src/main/java/org/chijai/day4/LinkedList/session1/Intersection.java)

**Problem.** Given the heads of two acyclic singly linked lists, return the shared node where the lists merge, or `null` when they do not share a node.

**Example.** If `1 → X` and `2 → 3 → X` both point to the same object `X`, return `X`. Equal values in separate objects do not count.

##### How to derive it in an interview

1. **Notice.** Clarify that intersection is reference identity. Once acyclic lists share a node, the rest of their path is identical because each node has one `next` pointer.
2. **Rule out.** A set of node references solves it with extra memory. Walking both pointers from their heads can miss the start of the shared tail when their prefixes have different lengths. Counting lengths and advancing the longer list is a valid constant-space option.
3. **Build.** Cancel the length difference without counting. At `null`, send each pointer to the other head. If the exclusive prefixes have lengths `a` and `b` and the shared suffix length is `c`, the switched paths reach the merge after `a+c+1+b` and `b+c+1+a` steps respectively, unless the pointers meet sooner.
4. **Verify.** Compare references at each step. Switching equalizes the distance to the merge, or to the final `null` if there is no shared node. Equal-valued nodes in different lists never qualify.

**Pattern.** Linked-list pointer switching.

##### What to choose and what to skip

**What this reduces to and when to commit.** Shared node identity in two acyclic lists. The easiest way to see the alignment is to count both lengths, advance the longer list by the difference, then walk together. The two pointers now have the same distance to the end. Return the first pair that satisfies `left == right`, or `null`.

**Where to save time.** Skip comparing values and mutating pointers in the lists. A reference set works with extra space. Counting lengths and advancing the longer list is a sound fallback if the switch-on-null proof does not come quickly.

**How I’d explain it aloud.** “After two lists share a node, their tails are identical. Switching each pointer to the other head makes them spend the same total distance on the unequal prefixes. They meet at the first shared reference or at `null`.”

**Trade-off.** A reference set skips alignment reasoning but stores up to one whole list. Both length alignment and pointer switching use constant space and linear time. Pick length alignment when it makes the proof clearer. Switch heads to avoid a separate counting pass.

##### Complete algorithm

```text
Version 1: count both list lengths
advance the longer pointer by the difference
while the two references differ, advance both pointers
return their shared reference, which may be null

Version 2: start one pointer at each head
while the two references differ:
    advance each pointer, switching it to the other list's head when it is null
return their shared reference, which may be null
```

Both complete implementations are in the Java file linked above.

| Version | Java entry point | Time | Auxiliary space |
|---|---|---|---|
| **1. Align by length** | `LengthAlignmentSolution.getIntersectionNode` | `O(n+m)` | `O(1)` |
| **2. Switch heads** | `OptimalSolution.getIntersectionNode` | `O(n+m)` | `O(1)` |

**Checks.** Use reference equality (`==`). The judge supplies its `ListNode` type, so keep only the method when adapting the local snippet.

#### 253. Meeting Rooms II

Medium · [LeetCode 253](https://leetcode.com/problems/meeting-rooms-ii/) · [IntervalActiveMinHeap.java](../../src/main/java/org/chijai/day1/Arrays/session4/Intervals/IntervalActiveMinHeap.java)

**Problem.** Given meeting intervals `[start, end)`, return the minimum number of rooms needed. A room becomes available at its meeting’s end time.

**Example.** `[[0,8],[3,5],[5,9]] → 2`. The last meeting can reuse the room freed at 5.

##### How to derive it in an interview

1. **Notice.** Process meetings in start order. The answer is the busiest overlap, and room identities can be ignored. At each start, count the meetings that have started and have yet to finish.
2. **Rule out.** Trying every room for each meeting can be quadratic. A chronological sweep of start and end events is another valid solution. With a heap, the earliest remaining end tells you whether more meetings can be removed.
3. **Build.** Store end times in a min-heap. Before processing each meeting, remove every end at or before its start. Insert the current end, then update the largest heap size seen.
4. **Verify.** After insertion the heap represents exactly the meetings active at the current start. Each needs one room. Expired meetings free those rooms, so the highest heap size is both necessary and sufficient.

**Pattern.** Min-heap scheduling.

##### What to choose and what to skip

**What this reduces to and when to commit.** The count is the peak number of meetings running at once. For a count-only question, the timeline version is easy to derive. Sort starts and ends separately. Advance the next event in time order, adding `1` at a start and subtracting `1` at an end. Process an end first when times tie. Keep the peak of that counter.

**Where to save time.** Merging ranges loses counts. Either an event sweep or an active heap is enough. If you use the active heap, remove all finished meetings and retain the maximum size, because the final size can be smaller.

**How I’d explain it aloud.** “I’ll process meetings in start order and remove all end times at or before the next start. Then I add that meeting and update the peak. The heap holds exactly the meetings running together. I’ll test a finish at 5 followed by a start at 5, and a later meeting after the peak has dropped.”

**Trade-off.** The linked heap tracks active end times, removes all finished meetings, and records the peak. Sorting start and end arrays separately also works for a count. If actual room IDs are required, keep `(end, roomId)` per allocated room and reuse one available room per meeting. Each variant has a different heap-size interpretation. The same file has the sorted start/end variant, `MeetingRoomsIISortedStartsEnds`.

##### Complete algorithm

```text
Version 1: sort start times and end times separately
startIndex = endIndex = active = peak = 0
while a start remains:
    if nextStart < nextEnd: add one active meeting, record peak and advance startIndex
    else: remove one active meeting and advance endIndex
return peak

Version 2: sort meetings by start and keep a min-heap of active end times
for each meeting:
    remove every end time <= this start
    insert this end and update peak with the heap size
return peak
```

Both complete count implementations are in the Java file linked above. For assigned room IDs, extend the heap version to retain room identity.

| Version | Java entry point | Time | Auxiliary space |
|---|---|---|---|
| **1. Sweep sorted starts and ends** | `MeetingRoomsIISortedStartsEnds.minMeetingRooms` | `O(n log n)` | `O(n)` for the endpoint arrays |
| **2. Track active ends in a min-heap** | `MeetingRoomsIIActiveHeap.minMeetingRooms` | `O(n log n)` | `O(n)` in the worst case |

**Checks.** Retire ends with `<= start` and return the recorded peak. The linked method accepts `Interval[]` and sorts that array in place. Use the file’s adapter or the judge’s `int[][]` input when recreating it.

#### 146. LRU Cache

Medium · [LeetCode 146](https://leetcode.com/problems/lru-cache/) · [LruCache.java](../../src/main/java/org/chijai/day4/LinkedList/session3/LruCache.java)

**Problem.** Implement an LRU cache with fixed capacity, `get(key)` returning the value or `-1`, and `put(key,value)` inserting or updating. A hit or update makes a key most recent. When inserting into a full cache, evict the least recently used key. Aim for average constant-time operations.

**Example.** Capacity 2. `put(1,10)`, `put(2,20)`, `get(1) → 10`, `put(3,30)`, `get(2) → -1`.

##### How to derive it in an interview

1. **Notice.** Extract the three operations inside the contract. Find a node by key, move a known node to most recent, and remove the least recent. They all need to be fast.
2. **Rule out.** A map alone does not track recency. An array or singly linked list can maintain order but may need a scan to find an entry or its predecessor before unlinking. Sorting by a timestamp on eviction also misses the time target.
3. **Build.** Use a map to turn a key into a node reference. Give the node both neighbor links so moving it takes a fixed number of pointer updates. Keep the least recent and most recent ends accessible.
4. **Verify.** The map and list represent exactly the same entries. A successful get or update moves a node to the most-recent end. Only inserting a new key into a full cache evicts the first real node at the least-recent end.

**Pattern.** Hash map + doubly linked list.

##### What to choose and what to skip

**What this reduces to and when to commit.** You need fast lookup and access order. Ask whether `LinkedHashMap` is allowed. With access order enabled, a hit refreshes the entry and `removeEldestEntry` can evict when `size() > capacity`. For an implementation-from-scratch prompt, use the hash map and doubly linked list described above.

**Where to save time.** Skip timestamps plus a scan or heap if the requirement is average `O(1)`. An access-ordered `LinkedHashMap` is viable if library shortcuts are allowed. Use the explicit map-and-list version when the interview is testing the internals.

**How I’d explain it aloud.** “The map locates a node by key, and the list tells me which key is least recent. A hit or update moves that node to the recent end in constant time. Only a new insert at capacity evicts. I’ll test that updating an existing key changes recency without removing another key.”

**Trade-off.** The manual list makes recency and pointer mutation explicit. Access-ordered `LinkedHashMap` gives the same average time and space with less code if the interviewer allows it. Both have mutable recency on reads, so a concurrent map alone cannot preserve the combined lookup-and-recency invariant. The same file has the library variant, `LRUCacheJava`.

##### Complete algorithm

```text
Version 1: use an access-ordered LinkedHashMap and a capacity
get(key) returns the value or -1; a hit refreshes its recency
put(key, value) inserts or updates and refreshes recency
remove the eldest entry whenever the map grows past capacity

Version 2: use a hash map from key to node and a doubly linked recency list
get(key): on a hit, unlink the node and move it to the most-recent end
         return its value, or -1 if absent
put(key, value): if present, update and move the existing node
                 otherwise insert a new node at the most-recent end
                 when over capacity, unlink the least-recent node and remove its map key
```

Both complete implementations are in the Java file linked above.

| Version | Java class | Time per `get` or `put` | Space |
|---|---|---|---|
| **1. Access-ordered `LinkedHashMap`** | `LRUCacheJava` | Average `O(1)` | `O(capacity)` |
| **2. Manual map and doubly linked list** | `LRUCache` | Average `O(1)` | `O(capacity)` |

**Checks.** Updating an existing key refreshes its position without allocating a second node or evicting a peer. In the linked implementation, `head.next` is most recent and `tail.prev` is least recent.

#### 696. Count Binary Substrings

Easy · [LeetCode 696](https://leetcode.com/problems/count-binary-substrings/)

**Problem.** Count contiguous substrings where zeros and ones appear in exactly two consecutive runs of equal length. Count occurrences at different positions separately.

**Example.** `"00011" → 2` (`"01"` and `"0011"`).

##### Draw the runs first

Put a divider every time the digit changes. A valid substring takes some characters immediately to the left of **one** divider and the same number immediately to its right.

```text
000 | 11 | 0
 3     2   1   run lengths
```

| Divider | Take one from each side | Take two from each side | Count |
|---|---|---|---:|
| `000 \| 11` | `01` | `0011` | 2 |
| `11 \| 0` | `10` | The right side has one digit | 1 |

The total is `2 + 1 = 3`. With run lengths `3` and `2`, the shorter side gives you two choices for the size, `1` and `2`. That is where `min(3, 2)` comes from. Each size determines exactly one substring at that divider.

##### How to derive it in an interview

1. **Notice.** A valid substring changes digit exactly once. Mark every change in the input.
2. **Rule out.** Equal totals alone would accept `0101`. Its three changes show why the run boundaries matter.
3. **Build.** Write the run lengths. For each adjacent pair, take the smaller count and add it to the answer.
4. **Verify.** Every valid occurrence uses one divider and one size. Since the divider and size determine the start and end, each occurrence is counted once.

**Pattern.** Adjacent run lengths.

##### What to choose and what to skip

**What this reduces to and when to commit.** Count the matching sizes around each divider. Start with the run list because the two passes follow the drawing directly.

**Where to save time.** Skip prefix balance because `0101` also has equal counts but crosses multiple boundaries. Skip a general sliding window because valid answers are determined by the neighboring runs.

**How I’d explain it aloud.** “I’ll split the string into runs of the same digit. A valid substring crosses one divider. Around each divider I can take one from each side, then two, until I run out on the shorter side. I’ll add the shorter run length for every pair.”

**Trade-off.** The run list makes the adjacent pairs visible and uses space for every run. The constant-space version counts a valid substring as soon as it reaches that substring’s last digit. If the task asks you to return the matching substrings, retain each divider’s position and account for the output size.

##### Version 1 — List the runs, then add the smaller lengths

```java
import java.util.ArrayList;
import java.util.List;

public static int countBinarySubstringsByRuns(String s) {
    List<Integer> runs = new ArrayList<>();
    int start = 0;
    while (start < s.length()) {
        int end = start + 1;
        while (end < s.length() && s.charAt(end) == s.charAt(start)) {
            end++;
        }
        runs.add(end - start);
        start = end;
    }

    int answer = 0;
    for (int i = 1; i < runs.size(); i++) {
        answer += Math.min(runs.get(i - 1), runs.get(i));
    }
    return answer;
}
```

**Version 1 complexity.** `O(n)` time because the first pass visits each character and the second pass visits each run. `O(r)` auxiliary space for `r` runs, or `O(n)` when every digit alternates.

##### Version 2 — Count at each ending position

At each position, ask **“Do I have enough characters on the left to match the characters I’ve taken on the right?”** The latest divider fixes where the right half starts. `currentGroupLength` is how many characters you **require** on the left, and `previousGroupLength` is how many are **available**. If available is at least required, the substring is uniquely determined. Start at index `1` because an answer needs at least two digits.

For `AAA | BBBB` (think `000 | 1111`), there are three characters available on the left throughout the right run.

| Right half so far | Required from the left | Check | New substring |
|---|---:|---|---|
| `B` | 1 | `3 >= 1` | `AB` |
| `BB` | 2 | `3 >= 2` | `AABB` |
| `BBB` | 3 | `3 >= 3` | `AAABBB` |
| `BBBB` | 4 | `3 >= 4` is false | — |

The three matches are counted as soon as they end. The fourth `B` would require a fourth `A` on the left.

```java
public int countBinarySubstrings(String s) {
    int previousGroupLength = 0;
    int currentGroupLength = 1;
    int validSubstringCount = 0;

    for (int i = 1; i < s.length(); i++) {
        char currentChar = s.charAt(i);
        char previousChar = s.charAt(i - 1);

        if (currentChar == previousChar) {
            // Extend the current consecutive group
            currentGroupLength++;
        } else {
            // Remember the completed group
            previousGroupLength = currentGroupLength;

            // Start a new group
            currentGroupLength = 1;
        }

        int availableCharacters = previousGroupLength;
        int requiredCharacters = currentGroupLength;
        // For AAA | BBBB, availableCharacters stays at 3.
        // requiredCharacters = 1 -> 3 >= 1 -> count AB
        // requiredCharacters = 2 -> 3 >= 2 -> count AABB
        // requiredCharacters = 3 -> 3 >= 3 -> count AAABBB
        // requiredCharacters = 4 -> 3 >= 4 is false -> count stays at 3
        if (availableCharacters >= requiredCharacters) {
            validSubstringCount++;
        }
    }

    return validSubstringCount;
}
```

**Version 2 complexity.** `O(n)` time and `O(1)` auxiliary space.

**Checks for both.** `"000110" → 3`, `"000" → 0`, and `"0101" → 3`. In `"0101"`, the three length-two occurrences count. The whole string crosses three dividers.

#### 2062. Count Vowel Substrings

Easy · [LeetCode 2062](https://leetcode.com/problems/count-vowel-substrings-of-a-string/)

**Problem.** Count contiguous substrings that contain only lowercase vowels and include all five distinct vowels at least once. The input has at most 100 characters.

**Example.** `"baeioua" → 3` (`"aeiou"`, `"aeioua"`, `"eioua"`).

##### How to derive it in an interview

1. **Notice.** A substring is determined by its start and end. With at most 100 characters there are at most 5,050 pairs to examine. A consonant makes every longer substring from that start invalid.
2. **Rule out.** Counting vowels alone gives a false positive for `"aaaaa"`. Track which distinct vowels you have seen.
3. **Build.** For each start, extend the end. Stop at a consonant. Record the current vowel in a five-element array. Once you have all five, add one to the answer for this end.
4. **Verify.** The array describes exactly `word[start..end]` so far. Each valid pair contributes once. If the next character is still a vowel, that longer substring also counts.

**Pattern.** Enumerate start and end with a fixed-size presence array.

##### What to choose and what to skip

**What this reduces to and when to commit.** Count vowel-only ranges containing every vowel. The published bound makes a direct scan a good first answer.

**Where to save time.** Carry the five flags forward as the end moves. This lets you test a longer substring without scanning its prefix again.

**How I’d explain it aloud.** “I’ll try each start and extend until a consonant. I’ll record distinct vowels as I go and count each end that gives me all five. The string is short enough to check those pairs directly.”

**Trade-off.** The direct scan is easy to dry-run. For a larger input, use the two linear sliding-window passes in Version 2.

##### Version 1 — Direct scan with five flags

```java
public static int countVowelSubstrings(String word) {
    int answer = 0;
    for (int start = 0; start < word.length(); start++) {
        boolean[] seen = new boolean[5];
        int distinct = 0;
        for (int end = start; end < word.length(); end++) {
            int vowel = "aeiou".indexOf(word.charAt(end));
            if (vowel < 0) {
                break;
            }
            if (!seen[vowel]) {
                seen[vowel] = true;
                distinct++;
            }
            if (distinct == 5) {
                answer++;
            }
        }
    }
    return answer;
}
```

**Version 1 complexity.** `O(n²)` time and `O(1)` auxiliary space. Each start uses five flags.

##### Version 2 — Linear sliding windows

Count vowel-only substrings with at most five distinct vowels, then subtract the number with at most four. For a window satisfying the limit, all its suffixes satisfy it too, so add `right - left + 1`. Reset the window at every consonant.

```java
public static int countVowelSubstringsLinear(String word) {
    return countVowelWindowsAtMostDistinct(word, 5) - countVowelWindowsAtMostDistinct(word, 4);
}

private static int countVowelWindowsAtMostDistinct(String word, int limit) {
    Map<Character, Integer> frequencies = new HashMap<>();
    int answer = 0;
    int left = 0;
    for (int right = 0; right < word.length(); right++) {
        char current = word.charAt(right);
        if (!isVowel(current)) {
            frequencies.clear();
            left = right + 1;
            continue;
        }
        frequencies.merge(current, 1, Integer::sum);
        while (frequencies.size() > limit) {
            char removed = word.charAt(left++);
            frequencies.compute(removed, (ignored, count) -> count == 1 ? null : count - 1);
        }
        answer += right - left + 1;
    }
    return answer;
}

private static boolean isVowel(char value) {
    return value == 'a' || value == 'e' || value == 'i' || value == 'o' || value == 'u';
}
```

**Version 2 complexity.** `O(n)` time across both passes and `O(1)` auxiliary space because the frequency map has at most five keys.

**Checks.** `"aaaaa" → 0`, `"aeiouu" → 2`, and `"aeibou" → 0`. The last example has all five vowels across the full string, with a consonant between them.

#### 2904. Shortest and Lexicographically Smallest Beautiful String

Medium · [LeetCode 2904](https://leetcode.com/problems/shortest-and-lexicographically-smallest-beautiful-string/)

**Problem.** Given a binary string and a positive `k`, return the shortest substring containing exactly `k` ones. Break length ties lexicographically and return `""` if there is no candidate.

**Example.** `s="11001011", k=3 → "1011"`. Among length-four substrings, only `"1011"` qualifies. For a tie, `s="1101011", k=3 → "1011"` beats `"1101"`.

##### How to derive it in an interview

1. **Notice.** Translate the objective into a comparison rule. First minimize length, then compare lexicographically among equal-length candidates. A few ones close together can beat an earlier valid substring.
2. **Rule out.** Checking every substring by recounting its ones repeats work. For a fixed start, keep a running count. Once it reaches `k`, any later end would be longer for that same start, even if the added characters are all zeros.
3. **Build.** Enumerate starts and stop each scan at its kth one. Keep one best candidate and compare lengths before lexicographic order. The quadratic approach fits this problem’s small input bound. It also lets you reason about both tie rules directly.
4. **Verify.** The global winner must be among the shortest valid candidates for individual starts. Test `1101011` with `k=3`. Both `1101` and `1011` have length four, so `1011` wins on the tie-break.

**Pattern.** Substring enumeration.

##### What to choose and what to skip

**What this reduces to and when to commit.** Optimization with two priorities under a small input bound. Commit to bounded enumeration once you prove that for each start only the first end reaching `k` can win.

**Where to save time.** Skip optimizing before checking the size bound. Skip sorting candidates or comparing lexicographically before length. If the input grows, tracking consecutive groups of `k` ones can reduce the candidate search. Tie comparison still needs separate analysis.

**How I’d explain it aloud.** “I’ll rank candidates by length first and lexicographic order second. For any start, the first time I reach `k` ones produces its shortest candidate. The bound is small, so I’ll enumerate those candidates and test an equal-length tie.”

**Trade-off.** Quadratic enumeration is simple and fits the given bound. Tracking the positions of ones reduces candidate generation to groups of consecutive ones when the input grows. Equal-length lexicographic comparisons can still be costly, so a faster candidate scan alone does not establish an overall linear bound.

##### Java solution

```java
public static String shortestBeautifulSubstring(String s, int k) {
    if (k == 0) {
        return "";
    }
    String best = null;
    for (int left = 0; left < s.length(); left++) {
        int ones = 0;
        for (int right = left; right < s.length(); right++) {
            ones += s.charAt(right) == '1' ? 1 : 0;
            if (ones == k) {
                String candidate = s.substring(left, right + 1);
                if (best == null || candidate.length() < best.length()
                        || candidate.length() == best.length() && candidate.compareTo(best) < 0) {
                    best = candidate;
                }
                break;
            }
        }
    }
    return best == null ? "" : best;
}
```

**Complexity.** `O(n²)` time including substring copying and tie comparisons, since there is at most one candidate per start. `O(n)` peak extra space for live candidate and best strings.

**Checks.** Check fewer than `k` ones and equal-length candidates. Stop at the kth one for each start.

#### 93. Restore IP Addresses

Medium · [LeetCode 93](https://leetcode.com/problems/restore-ip-addresses/)

**Problem.** Insert three dots into a digit string to produce every valid IPv4 address without changing digit order. Each of the four segments must be `0` through `255`. Multi-digit segments cannot start with zero.

**Example.** `"1010" → ["1.0.1.0"]`. `"0000" → ["0.0.0.0"]`.

##### How to derive it in an interview

1. **Notice.** Think of placing three cuts, or equivalently choosing lengths for four segments. The digit order is fixed. At each position the only choices are one, two, or three digits.
2. **Rule out.** Making every cut combination and validating at the end works, but invalid prefixes cannot recover. A multi-digit segment beginning with zero and a segment already over 255 can be discarded immediately.
3. **Build.** Backtrack by selecting one segment, recursing on the remaining suffix, then removing that choice. If `p` segments remain, prune whenever the remaining digit count falls outside `[p, 3p]`.
4. **Verify.** The selected segments are valid and cover a contiguous prefix. Emit only when four segments consume the whole string. This is why `0000` has one answer and `00` can never be a single segment.

**Pattern.** Backtracking with pruning.

##### What to choose and what to skip

**What this reduces to and when to commit.** Generate every valid placement of three dots, with bounded segment length. Commit to depth-four backtracking once your choices and the two segment rejection rules are explicit.

**Where to save time.** Skip DP that only counts whether a suffix can finish, since the output needs the actual addresses. Testing all cut triples is also valid. Pruning by remaining digits and segment validity keeps the search simple.

**How I’d explain it aloud.** “Each step picks one to three digits for the next segment. I’ll reject leading zeros in multi-digit segments and values above 255. If there are `p` segments left, I need between `p` and `3p` digits. I’ll emit only after four segments consume the whole input.”

**Trade-off.** Checking all three cut positions is easy to audit with such a small search. Backtracking prunes impossible lengths and invalid segments earlier and keeps validation local. If the output were only a count under generalized segment rules, a memoized count could avoid materializing results.

##### Java solution

```java
public static List<String> restoreIpAddresses(String digits) {
    List<String> answer = new ArrayList<>();
    restoreIp(digits, 0, new ArrayList<>(), answer);
    return answer;
}

private static void restoreIp(String digits, int index, List<String> parts, List<String> answer) {
    int partsRemaining = 4 - parts.size();
    int charactersRemaining = digits.length() - index;
    if (charactersRemaining < partsRemaining || charactersRemaining > 3 * partsRemaining) {
        return;
    }
    if (parts.size() == 4) {
        answer.add(String.join(".", parts));
        return;
    }
    for (int length = 1; length <= 3 && index + length <= digits.length(); length++) {
        if (length > 1 && digits.charAt(index) == '0') {
            break;
        }
        String part = digits.substring(index, index + length);
        if (Integer.parseInt(part) > 255) {
            break;
        }
        parts.add(part);
        restoreIp(digits, index + length, parts, answer);
        parts.remove(parts.size() - 1);
    }
}
```

**Complexity.** Constant-size search bounded by `O(3⁴)` branches, `O(4)` recursion depth plus output. Segment parsing is bounded to three digits.

**Checks.** `"01"` is invalid as one segment. Stop extending a segment once it exceeds 255.

#### 2008. Maximum Earnings From Taxi

Medium · [LeetCode 2008](https://leetcode.com/problems/maximum-earnings-from-taxi/)

**Problem.** A taxi travels forward along points `1` through `n`. Each ride `[start,end,tip]` earns `end-start+tip`. Carry at most one passenger at a time, with drop-off and next pickup allowed at the same point. Return the highest total earnings.

**Example.** `n=8, rides=[[1,4,2],[4,8,1],[2,8,3]] → 10`. The first two rides together beat the overlapping ride’s 9.

##### How to derive it in an interview

1. **Notice.** The taxi moves only forward. When you reach point `x` without a passenger, your last action was either driving empty from `x - 1` or finishing a ride at `x`.
2. **Rule out.** Greedy earliest end can take a cheap short ride that blocks a valuable long one. Greedy highest individual reward can lose to several compatible rides. For example, rewards 5 and 5 on touching rides beat a conflicting ride worth 9.
3. **Build.** Define `best[x]` as the most money you can have at point `x` without a passenger. Start from `best[x - 1]`. For every ride `[start, x, tip]` ending here, compare that with `best[start] + (x - start + tip)`. Group rides by endpoint so each ride is examined once.
4. **Verify.** Every ride starts before it ends, so `best[start]` is already computed. It can include another ride that ends exactly at `start`, which is why touching rides are compatible.

**Pattern.** Dynamic programming over road points.

##### What to choose and what to skip

**What this reduces to and when to commit.** Best earnings by the time you reach each point. With at most 100,000 points in this problem, use a `long[]` indexed by the road point and work left to right.

**Where to save time.** Use the endpoint as the bucket key and the start as the DP lookup. For the example, `best[4] = 5`. The ride from `4` to `8` adds `5`, so `best[8] = 10`, beating the alternative worth `9`.

**How I’d explain it aloud.** “At each point I’ll carry forward my best earnings or finish a ride. For a ride that ends here, I add its fare to the best amount I had at pickup. Every pickup is earlier on the road, so I already know that amount.”

**Trade-off.** Road-point DP fits the published bound. If coordinates grow very large and rides are sparse, use the ride-indexed DP in Version 2. It sorts by end and binary-searches the compatible prefix. Use `long` for total earnings in either version. The same sparse-interval idea applies to jobs with explicit profits. [Related weighted-job implementation](../../src/main/java/org/chijai/day1/Arrays/session4/Intervals/WeightedIntervalScheduling.java)

##### Version 1 — DP indexed by road point

```java
public static long maximumTaxiEarnings(int destination, int[][] rides) {
    Map<Integer, List<int[]>> ridesByEnd = new HashMap<>();
    for (int[] ride : rides) {
        ridesByEnd.computeIfAbsent(ride[1], ignored -> new ArrayList<>()).add(ride);
    }

    long[] best = new long[destination + 1];
    for (int point = 1; point <= destination; point++) {
        best[point] = best[point - 1];
        for (int[] ride : ridesByEnd.getOrDefault(point, List.of())) {
            int start = ride[0];
            long reward = (long) point - start + ride[2];
            best[point] = Math.max(best[point], best[start] + reward);
        }
    }
    return best[destination];
}
```

**Version 1 complexity.** `O(n+r)` expected time with hash buckets and `O(n+r)` auxiliary space for `n` road points and `r` rides.

##### Version 2 — DP indexed by ride

`best[i]` is the maximum earnings using the first `i` rides in end-time order. For ride `i`, either keep `best[i]` or take its fare plus the best prefix whose ends are `<= start`. Search only indices before `i`. The code sorts the input array in place.

```java
public static long maximumTaxiEarningsByRide(int[][] rides) {
    Arrays.sort(rides, Comparator.comparingInt(ride -> ride[1]));
    int[] end = new int[rides.length];
    long[] best = new long[rides.length + 1];
    for (int i = 0; i < rides.length; i++) {
        end[i] = rides[i][1];
        int compatibleCount = upperBound(end, i, rides[i][0]);
        long earning = (long) rides[i][1] - rides[i][0] + rides[i][2];
        best[i + 1] = Math.max(best[i], best[compatibleCount] + earning);
    }
    return best[rides.length];
}

private static int upperBound(int[] values, int length, int target) {
    int left = 0;
    int right = length;
    while (left < right) {
        int middle = left + (right - left) / 2;
        if (values[middle] <= target) {
            left = middle + 1;
        } else {
            right = middle;
        }
    }
    return left;
}
```

**Version 2 complexity.** `O(r log r)` time and `O(r)` auxiliary space. The DP and binary search depend on the number of rides.

**Checks.** Take both touching rides in the example. Try two competing rides ending at the same point and a gap with no rides. Use `long` for a long chain of high-tip rides.

#### 460. LFU Cache

Hard · [LeetCode 460](https://leetcode.com/problems/lfu-cache/)

**Problem.** Implement an LFU cache with `get` and `put`. A new key starts at frequency 1, and a hit or update increments frequency. On a full-cache insert, evict the least frequent key, breaking frequency ties by least recent use. Missing keys return `-1`. Aim for average constant-time operations.

**Example.** Capacity 2. `put(1,10)`, `put(2,20)`, `get(1) → 10`, `put(3,30)`, `get(2) → -1`. With no preceding `get(1)`, the same insert would evict key 1 on recency.

##### How to derive it in an interview

1. **Notice.** Read eviction as a two-part ordering. Frequency comes first and recency breaks ties. Also spot that a successful get or an update moves a key from frequency `f` to exactly `f+1`.
2. **Rule out.** Scanning all keys on eviction is a simple baseline with linear cost. A heap can maintain the global ordering, but maintaining priority after hits adds logarithmic work. A single LRU list handles recency but loses frequency priority.
3. **Build.** Separate the two priorities. Use a map for values and frequencies. For each frequency keep an insertion-ordered set to find the oldest key and remove a known key quickly. On a hit, move the key to the back of the next bucket.
4. **Verify.** Keep the smallest nonempty frequency in `minimumFrequency`. If its last key is promoted, the key itself makes `f+1` nonempty. On a new insert the minimum resets to 1. Remove empty buckets to keep metadata bounded by capacity.

**Pattern.** Hash maps + frequency buckets.

##### What to choose and what to skip

**What this reduces to and when to commit.** Eviction ordered by frequency, then by recency inside a tie. Commit to frequency buckets when you see that a hit raises one key’s frequency by exactly one and you need average constant-time operations.

**Where to save time.** Drop a single LRU list because recency alone chooses the wrong victim. Scanning on eviction is a baseline. An indexed heap adds update cost on hits. Leave out a balanced tree once you can maintain the smallest nonempty frequency from the permitted operations.

**How I’d explain it aloud.** “I’ll separate frequency from recency. A map tells me a key’s frequency, and each frequency bucket keeps its keys oldest first. A hit moves the key to the next bucket. If that empties the minimum bucket, the next one is now the minimum. New inserts reset it to one.”

**Trade-off.** Scanning for the victim is easier to implement and can suffice for a tiny cache, but eviction is linear in capacity. A heap buys logarithmic reprioritization. Frequency buckets meet the average constant-time target because promotion always advances by one. Empty-bucket cleanup keeps metadata tied to capacity.

##### Java solution

```java
public static final class LFUCache {
    private final int capacity;
    private final Map<Integer, Integer> values = new HashMap<>();
    private final Map<Integer, Integer> frequencies = new HashMap<>();
    private final Map<Integer, LinkedHashSet<Integer>> keysByFrequency = new HashMap<>();
    private int minimumFrequency;

    public LFUCache(int capacity) {
        this.capacity = capacity;
    }

    public int get(int key) {
        if (!values.containsKey(key)) {
            return -1;
        }
        promote(key);
        return values.get(key);
    }

    public void put(int key, int value) {
        if (capacity == 0) {
            return;
        }
        if (values.containsKey(key)) {
            values.put(key, value);
            promote(key);
            return;
        }
        if (values.size() == capacity) {
            LinkedHashSet<Integer> leastFrequent = keysByFrequency.get(minimumFrequency);
            int evicted = leastFrequent.iterator().next();
            leastFrequent.remove(evicted);
            values.remove(evicted);
            frequencies.remove(evicted);
        }
        values.put(key, value);
        frequencies.put(key, 1);
        keysByFrequency.computeIfAbsent(1, ignored -> new LinkedHashSet<>()).add(key);
        minimumFrequency = 1;
    }

    private void promote(int key) {
        int frequency = frequencies.get(key);
        LinkedHashSet<Integer> oldBucket = keysByFrequency.get(frequency);
        oldBucket.remove(key);
        if (frequency == minimumFrequency && oldBucket.isEmpty()) {
            minimumFrequency++;
        }
        int next = frequency + 1;
        frequencies.put(key, next);
        keysByFrequency.computeIfAbsent(next, ignored -> new LinkedHashSet<>()).add(key);
    }
}
```

**Complexity.** Average `O(1)` per operation, `O(capacity)` space with empty frequency buckets removed.

**Checks.** Update counts as a use. Remove empty buckets on both promotion and eviction so metadata cannot grow with the number of operations.

### Additional Java drills

Use these seven drills for extra pattern practice. The Core 10 and Stretch 9 above are the 19 problems from the screenshot.

#### Find the Safest Path in a Grid

Find the largest minimum distance from a thief along any path from the top-left to the bottom-right. Both versions start with a multi-source BFS that labels each cell with its distance from the nearest thief. Use the shared helper with either Java version below.

##### Shared Java helper — distance from the nearest thief

```java
private static final int[][] DIRECTIONS = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};

private static int[][] nearestThiefDistances(List<List<Integer>> grid) {
    int size = grid.size();
    int[][] distance = new int[size][size];
    for (int[] row : distance) {
        Arrays.fill(row, -1);
    }
    Deque<int[]> queue = new ArrayDeque<>();
    for (int row = 0; row < size; row++) {
        for (int column = 0; column < size; column++) {
            if (grid.get(row).get(column) == 1) {
                distance[row][column] = 0;
                queue.addLast(new int[]{row, column});
            }
        }
    }
    while (!queue.isEmpty()) {
        int[] current = queue.removeFirst();
        for (int[] direction : DIRECTIONS) {
            int row = current[0] + direction[0];
            int column = current[1] + direction[1];
            if (row >= 0 && row < size && column >= 0 && column < size && distance[row][column] == -1) {
                distance[row][column] = distance[current[0]][current[1]] + 1;
                queue.addLast(new int[]{row, column});
            }
        }
    }
    return distance;
}
```

##### Version 1 — Binary search and ordinary BFS

For a candidate threshold, BFS can enter only cells at distance `>= threshold`. If BFS can reach the destination, every lower threshold is also feasible. Search for the largest feasible threshold. The endpoint distances give an upper bound.

```java
public static int maximumSafenessFactorByThreshold(List<List<Integer>> grid) {
    int[][] distance = nearestThiefDistances(grid);
    int last = grid.size() - 1;
    int low = 0;
    int high = Math.min(distance[0][0], distance[last][last]);

    while (low < high) {
        int threshold = low + (high - low + 1) / 2;
        if (canReachAtSafeness(distance, threshold)) {
            low = threshold;
        } else {
            high = threshold - 1;
        }
    }
    return low;
}

private static boolean canReachAtSafeness(int[][] distance, int threshold) {
    int size = distance.length;
    if (distance[0][0] < threshold || distance[size - 1][size - 1] < threshold) {
        return false;
    }

    boolean[][] visited = new boolean[size][size];
    Deque<int[]> queue = new ArrayDeque<>();
    visited[0][0] = true;
    queue.addLast(new int[]{0, 0});
    while (!queue.isEmpty()) {
        int[] current = queue.removeFirst();
        if (current[0] == size - 1 && current[1] == size - 1) {
            return true;
        }
        for (int[] direction : DIRECTIONS) {
            int row = current[0] + direction[0];
            int column = current[1] + direction[1];
            if (row >= 0 && row < size && column >= 0 && column < size
                    && !visited[row][column] && distance[row][column] >= threshold) {
                visited[row][column] = true;
                queue.addLast(new int[]{row, column});
            }
        }
    }
    return false;
}
```

**Version 1 complexity.** `O(n² log(n+1))` time and `O(n²)` auxiliary space for an `n × n` grid. Each feasibility check visits at most `n²` cells.

##### Version 2 — Max-heap over path safeness

Each cell records the best bottleneck seen so far. Extending a path to a neighbor changes its score to the minimum of the current score and that neighbor’s distance from a thief. Explore the highest score first. When the destination comes out of the heap with its best score, return it.

```java
public static int maximumSafenessFactor(List<List<Integer>> grid) {
    int size = grid.size();
    int[][] distance = nearestThiefDistances(grid);
    int[][] best = new int[size][size];
    for (int[] row : best) {
        Arrays.fill(row, -1);
    }
    PriorityQueue<int[]> widestFirst = new PriorityQueue<>((left, right) -> Integer.compare(right[0], left[0]));
    best[0][0] = distance[0][0];
    widestFirst.offer(new int[]{best[0][0], 0, 0});
    while (!widestFirst.isEmpty()) {
        int[] current = widestFirst.poll();
        int safeness = current[0];
        int currentRow = current[1];
        int currentColumn = current[2];
        if (safeness != best[currentRow][currentColumn]) {
            continue;
        }
        if (currentRow == size - 1 && currentColumn == size - 1) {
            return safeness;
        }
        for (int[] direction : DIRECTIONS) {
            int row = currentRow + direction[0];
            int column = currentColumn + direction[1];
            if (row < 0 || row >= size || column < 0 || column >= size) {
                continue;
            }
            int candidate = Math.min(safeness, distance[row][column]);
            if (candidate > best[row][column]) {
                best[row][column] = candidate;
                widestFirst.offer(new int[]{candidate, row, column});
            }
        }
    }
    return 0;
}
```

**Version 2 complexity.** `O(n² log(n+1))` time and `O(n²)` auxiliary space. The grid has a constant number of edges per cell.

**Checks for both.** A thief at either endpoint forces `0`. A one-cell grid containing a thief also returns `0`. Test a grid with two routes whose minimum distances differ.

#### Longest substring with a per-character limit

Return the longest substring in which each character occurs at most `k` times. Maintain counts in a sliding window and shrink only while the newly added character exceeds the limit.

```java
public static String longestSubstringWithCharacterLimit(String s, int k) {
    if (k <= 0 || s.isEmpty()) {
        return "";
    }
    Map<Character, Integer> frequencies = new HashMap<>();
    int left = 0;
    int bestStart = 0;
    int bestLength = 0;
    for (int right = 0; right < s.length(); right++) {
        char added = s.charAt(right);
        frequencies.merge(added, 1, Integer::sum);
        while (frequencies.get(added) > k) {
            char removed = s.charAt(left++);
            frequencies.compute(removed, (ignored, count) -> count == 1 ? null : count - 1);
        }
        int length = right - left + 1;
        if (length > bestLength) {
            bestLength = length;
            bestStart = left;
        }
    }
    return s.substring(bestStart, bestStart + bestLength);
}
```

#### LCM of permutation cycle lengths

Find the least common multiple of all cycle lengths modulo `1_000_000_007`. The input is a permutation of `1..n`. Factor each length and keep the largest exponent of each prime before multiplying modulo the target.

```java
private static final long MOD = 1_000_000_007L;

public static long permutationCycleLcmModulo(int[] permutation) {
    boolean[] visited = new boolean[permutation.length];
    Map<Integer, Integer> maximumPrimeExponent = new HashMap<>();
    for (int start = 0; start < permutation.length; start++) {
        if (visited[start]) {
            continue;
        }
        int length = 0;
        int current = start;
        while (!visited[current]) {
            visited[current] = true;
            int next = permutation[current];
            if (next < 1 || next > permutation.length) {
                throw new IllegalArgumentException("permutation values must be in [1,n]");
            }
            current = next - 1;
            length++;
        }
        factorIntoMaximumExponents(length, maximumPrimeExponent);
    }
    long answer = 1;
    for (Map.Entry<Integer, Integer> factor : maximumPrimeExponent.entrySet()) {
        answer = answer * modularPower(factor.getKey(), factor.getValue()) % MOD;
    }
    return answer;
}

private static void factorIntoMaximumExponents(int value, Map<Integer, Integer> maximumPrimeExponent) {
    for (int prime = 2; prime * prime <= value; prime++) {
        int exponent = 0;
        while (value % prime == 0) {
            value /= prime;
            exponent++;
        }
        if (exponent > 0) {
            maximumPrimeExponent.merge(prime, exponent, Math::max);
        }
    }
    if (value > 1) {
        maximumPrimeExponent.merge(value, 1, Math::max);
    }
}

private static long modularPower(long base, int exponent) {
    long answer = 1;
    while (exponent > 0) {
        if ((exponent & 1) == 1) {
            answer = answer * base % MOD;
        }
        base = base * base % MOD;
        exponent >>= 1;
    }
    return answer;
}
```

#### Binary search

Find the index of a target in a sorted array, or return `-1`. Maintain inclusive bounds and exclude the midpoint on each mismatch.

```text
lo = 0; hi = length - 1
while lo <= hi:
    mid = lo + (hi - lo) / 2
    if array[mid] matches, return mid
    if array[mid] is too small, advance lo to mid + 1
    else, reduce hi to mid - 1
return -1
```

`O(log n)` time and `O(1)` auxiliary space.

**Java entry point.** `BinarySearchOptimal.search`. [BinarySearch.java](../../src/main/java/org/chijai/day2/session1/BinarySearch.java)

#### Longest Common Prefix

Find the prefix shared by every input string. The linked trie walks down a single-child path and stops at a word ending or branch. For a one-off query, shrinking a candidate prefix by scanning the input is a simpler alternative.

```text
if there are no strings, return an empty prefix
prefix = the first string
for each other string:
    while it does not start with prefix, remove the last character of prefix
    if prefix is empty, return it
return prefix
```

A trie is useful for reusable indexed prefix queries. For the direct approach, compare horizontally or character by character. Repeated immutable prefix shortening may copy characters.

**Java entry point.** `LongestCommonPrefix.longestCommonPrefix`. [TriePrefix.java](../../src/main/java/org/chijai/day10/session1/trie/TriePrefix.java)

#### Missing Number

Given distinct values from `0..n` with one missing, XOR the expected and actual values so matching pairs cancel.

```text
missing = n
for i from 0 through n - 1:
    missing = missing XOR i XOR input[i]
return missing
```

`O(n)` time and `O(1)` auxiliary space.

**Java entry point.** `MissingNumber.missingNumber`. [MissingNumber.java](../../src/main/java/org/chijai/day10/session2/MissingNumber.java)

#### Maximum Subarray

On a nonempty array, track the best sum ending at this index and the best sum seen so far. Initialize from the first value so all-negative input works.

```text
endingHere = best = first value
for each remaining value x:
    endingHere = max(x, endingHere + x)
    best = max(best, endingHere)
return best
```

`O(n)` time and `O(1)` auxiliary space.

**Java entry point.** `Optimal.maxSubArray`. [KadaneMaxSubArray.java](../../src/main/java/org/chijai/day9/dp/session1/KadaneMaxSubArray.java)

## Stop here before the live assessment

If six tasks appear and you can switch between them, try a first split of **5 minutes to scan, 20 for two approachable Java tasks, 12 for SQL, 23 for REST, 22 for the remaining Java tasks, and 8 for final checks**. Adjust to the actual points, task sizes, and section timers. Use the initial scan to identify the REST task shape and get a basic path working before the last stretch. If an improvement stalls, keep the working baseline and move on.

**Red flags to clear before submitting.**

- **Java and DSA.** Preserve the supplied signature and exact output. Compile. Test a smallest valid input and a case with duplicates, ties or a boundary value. Cast before multiplying when `int` can overflow. If running out of time, keep your best working baseline.
- **REST.** Identify the task during the first scan and reserve time for a working path. For a server task, match the verb, path, status and JSON, and run a failure case. For an API-client task, verify that you visited the last page and returned the required order.
- **SQL.** Name what one result row represents. Check for join multiplication, `NULL`, tie semantics and stable ordering. Compare your output against one hand-worked example.
- **Machine coding, if present.** Dry-run a rejected operation and a repeated call. Verify they leave state correct.

Follow the assessment’s resource rules and keep the setup buffer. The later interview chapters can wait until the OA is finished.

Rows 19–22 are your final recall. Leave row 23 for rest and test setup.

## Recent candidate reports — checked 28 November 2026

These accounts describe different tracks or stages. The recruiter’s anecdote is the closest role match available here. The dated public accounts inform breadth and practice priorities. I found no public account confirming the question list for this AVP electronic-trading invitation.

| Source | What the candidate reported | What to practise |
|---|---|---|
| Recruiter conversation shared 24 Nov 2026 | Prior same-role candidate reportedly saw four Java tasks, one REST task and one SQL task. The recruiter was unsure whether the format would repeat. | Use the six-task shape for pacing. |
| [Glassdoor, 3 Nov 2026](https://www.glassdoor.com/Interview/Wells-Fargo-Interview-Questions-E8876.htm?filter.jobTitleExact=Sr.+Software+Engineer) | Senior Software Engineer, Bengaluru, interviewed in October. Described three medium-to-hard DSA tasks, an API implementation and a difficult SQL query in the OA. | Protect DSA, REST and SQL time. |
| [Glassdoor, 24 Sep 2026](https://api.glassdoor.com/Interview/Wells-Fargo-Interview-E8876-RVW105727666.htm) | Senior Software Engineer, Chandler. Described a coding challenge, object-oriented design and Kafka fundamentals in a panel. | Practise the reservation tracker. Keep Kafka for the technical round. |
| [LeetCode, 14 Aug 2026](https://leetcode.com/discuss/post/8460138/) | Senior Software Engineer. Reported a screening task with Spring GET/POST/PUT and a SQL problem involving subqueries. Discussed Kafka consumer groups and API pagination in the technical round. | Read the CRUD walkthrough and correlated subquery. |
| [LeetCode, 13 Jun 2026](https://leetcode.com/discuss/post/8331139/wells-fargo-senior-software-engineer-sel-ghef/) | A candidate with 4.5 years of experience reported three rounds for a Senior Software Engineer role. | Use the round-by-round notes below. |

### June 13 report by round

| Round | Reported questions and topics | What to rehearse |
|---|---|---|
| **OA** | Java/Spring Boot backend, SQL, Kafka and microservices in 90 minutes. | Use the existing Java, Booking and SQL drills first. Review Kafka and microservices concepts if the test description includes them. |
| **Technical** | Current project and individual contribution, interface vs abstract class, Java version features, implemented patterns with a Bridge follow-up, SOLID, Spring Security, Kafka topics/partitions/brokers/ordering, and project CI/CD. Design an API that calls three services, combines their documents and persists the result. | Explain the problem your pattern solved. For aggregation, draw the orchestrator, calls and database. Decide what happens when one call fails, then discuss timeouts, circuit breaking and retry or dead-letter handling. Explain when a read replica or CQRS would help. |
| **Hiring manager** | Whiteboard the current project, Spring filter vs interceptor and pre-authorization, load balancer vs API gateway, AI tool use, LLMs, RAG, fine-tuning and RAG optimization. Code maximum employee salary with Streams. Explain how you would handle an unhelpful lead and why you want to switch. | Recreate a project diagram and identify your contribution. Reuse the inline salary exercise. Use the Deep Dive below for the remaining answers and truthful STAR follow-ups. |

## Questions and answers from the June 13 interview report

The report identifies topics and one design prompt. Use these as rehearsal answers and adjust the examples to your own work. The detailed interview answers below sit outside the timed OA checklist.

### Technical round — Java, design and delivery

**Q. Interface or abstract class?** Use an interface when unrelated classes need to satisfy a common contract, such as `Policy.evaluate()`. A class can implement multiple interfaces. Use an abstract class when subclasses share instance state, a constructor or a common algorithm with steps to override. Prefer composition when the behavior can vary independently of the object’s type.

**Q. Which Java version features matter?** Java 8 brought lambdas, Streams and `Optional`. Java 11 has the standardized `HttpClient`. Java 17 includes records and sealed classes. Java 21 adds virtual threads and finalized pattern matching for `switch`. Name the version you actually used and one concrete use. For example, records are convenient for data carriers and virtual threads can simplify concurrent blocking I/O. Downstream connection limits still need an explicit bound.

**Q. Which pattern did you implement? Explain Bridge.** Answer with the problem, the variation you isolated, the interface or boundary you wrote, and one consequence you verified. For Bridge, think of two independent axes. An immediate or scheduled `DeliveryWorkflow` holds a `DeliveryTransport`, such as email or a queue. Adding a workflow or a transport does not require a subclass for every combination. If only the algorithm varies, a single Strategy may suffice. Use this as a design example and name your own verified example when asked about experience.

**Q. Explain SOLID with practical examples.** Single responsibility gives each component a clear reason to change. Open/closed lets you plug in a new policy through an existing interface. Liskov substitution means every implementation preserves the promises its callers rely on. Interface segregation keeps a consumer dependent on a small contract. Dependency inversion makes domain policy depend on an abstraction, with infrastructure supplied from outside. In the aggregator, keep fetch, normalization and persistence separately testable without adding an interface to every class.

**Q. How does Spring Security work?** A security filter chain runs before MVC. It establishes or checks authentication and applies URL-level authorization before the controller receives the request. A controller or service can also have method authorization. Describe one request across the chain, including who supplies credentials, how authentication is established, where permission is checked, and what `401` or `403` means for that API.

**Q. What are a Kafka topic, partition and broker? How is ordering preserved?** A topic is a named stream. A partition is an ordered log within a topic. Brokers host and serve those partitions. Kafka preserves record order within a partition. Use a suitable stable key, such as `orderId`, to route related events together. The consumer must also preserve that order when applying effects, or explicitly handle parallel completion. Within a standard consumer group, each partition is assigned to at most one consumer at a time. More partitions help concurrency across keys and give no total ordering across the topic.

**Q. What goes wrong when services call other services?** Network calls can time out, fail or succeed while their response is lost. Define a deadline, use bounded concurrency, and retry only safe operations within that deadline. A circuit breaker stops repeated calls to an unhealthy dependency. A bulkhead prevents one dependency from exhausting shared capacity. For retried writes, use an idempotency key and a durable uniqueness guarantee. Test the timeout and duplicate paths as well as success.

**Q. Walk through your CI/CD.** Start at a real change you owned. Describe PR checks, unit and integration tests, artifact creation, the environments the same artifact is promoted through, deployment gates, post-deploy checks and rollback. For a compatibility-sensitive change, describe a migration or schema strategy and what would trigger rollback. Name which stages you changed and what you observed. If you supported a stage without owning it, say what you contributed.

### Worked design — fetch, aggregate and persist documents from three services

**Prompt.** There are three upstream document APIs. Build a service that calls all three, aggregates the documents and persists the result for clients. Explain what happens under failure and load.

**Clarify first.** Are all three documents mandatory? Can a result be partial? What are the response deadline, expected load and data freshness? How does a client retry an ambiguous submission? For the first design, assume all three documents are mandatory and results may be read after the request succeeds.

```mermaid
flowchart LR
    C[Client] --> O[Aggregation API and orchestrator]
    O --> A[Document API A]
    O --> B[Document API B]
    O --> D[Document API C]
    O --> M[Validate and merge results]
    M --> DB[(Aggregate and request status)]
    DB --> R[Client read API]
    O -.-> Q[Retry queue and dead-letter handling when async]
```

**Answer.** Scope an idempotency key to the caller and input. Store the request state so a repeated key can return the existing result or status. Fetch the three independent documents concurrently with a shared deadline and bounded per-upstream concurrency. Validate schemas and merge by an agreed identity and precedence rule. In one database transaction, save the aggregate and mark the request complete. Keep remote calls outside the database transaction. Return a complete result only after the commit.

| Follow-up | Answer |
|---|---|
| One upstream times out | With all documents required, the request is incomplete. Return a retriable failure or persist a pending state if the client contract allows asynchronous completion. Record which dependency failed and keep any partial result clearly marked. |
| Need a response when the work exceeds the budget | Return `202 Accepted` with a request ID and status endpoint. A worker retries safe calls with backoff, jitter and a retry cap. Use a dead-letter queue for exhausted asynchronous jobs and include enough context for investigation or controlled replay. |
| Circuit breaker and retries | A breaker sheds established failures. Apply jittered retries only within the deadline and budget, and bound calls per upstream so traffic spikes do not exhaust the pool. |
| Commit succeeds and response is lost | A retry with the same key reads the completed status. Enforce uniqueness in the database so concurrent retries cannot create duplicate aggregates. |
| Reads start dominating | Add an indexed read path first. Read replicas help when replica lag is acceptable. Use CQRS if read projections and the write model must evolve or scale independently. Spell out how a client gets read-after-write when required. |
| What to test and measure | Test three successes, a slow upstream, a bad document, concurrent retries and a lost response after commit. Track per-upstream latency and failures, total deadline misses, queue age and repeat requests. |

### Hiring-manager round — spoken and coding answers

**Q. Whiteboard your current project and your contribution.** Draw the caller, entry point, one core service, authoritative state and downstream output. Trace one successful request and one failure. Then say which component or boundary you designed, implemented or changed, how you tested it, and which evidence showed the outcome. Use only work you can defend under cross-questioning.

**Q. Filter vs interceptor vs `@PreAuthorize`?** A servlet filter wraps the request before it reaches Spring MVC and can be applied to more than controller calls. An MVC interceptor works around a selected MVC handler and has handler context. `@PreAuthorize` is method authorization, enabled with `@EnableMethodSecurity`, and checks a rule before invocation. If the interviewer uses “pre-auth” to mean pre-authentication, clarify where a trusted upstream verifies the caller and how the application receives that identity. For a protected request, describe authentication and the resource- or method-level permission check.

**Q. Load balancer vs API gateway?** A load balancer distributes requests across healthy instances. An API gateway is a shared API entry point that can route by path, enforce access and quotas, and manage API policies. A gateway may use or include load balancing. For a single internal service, simple balancing can suffice. A shared external API may justify gateway policy and its extra operational cost.

**Q. Which AI tools have you used?** Name only tools and tasks you actually used. One answer structure is tool → task → what you reviewed and tested → what you kept or corrected. For example, if true, explain how you used a coding assistant to draft test cases, reviewed each assertion and ran the tests before keeping it. Be ready to say how you handled sensitive code or data.

**Q. Explain an LLM simply.** An LLM learns patterns from large amounts of text and generates text one piece at a time. It can explain or summarize based on those patterns and the context you give it. Its fluent output still needs verification when the answer matters.

**Q. LLM, RAG or fine-tuning?** The LLM generates the answer. In retrieval-augmented generation, the system looks up relevant passages at request time and adds them to the model’s context. That is useful for fresh or private facts and source citations. Fine-tuning changes model behavior through additional training, which is useful for consistent format or task behavior. For frequently changing facts, use retrieval and measure whether the supporting passage actually reaches the model.

**Q. How do you improve a RAG pipeline?** Build a small test set with known relevant passages and answers. Measure retrieval separately from answer quality. If relevant passages are missing, improve chunking, metadata filters, hybrid keyword/vector search or query rewriting. If they are retrieved but buried, adjust top-k and rerank. Check grounding and citations after generation. Compare answer quality, latency and cost after each change.

**Q. Find the highest salary using only Streams.** First clarify whether the caller wants the number or the employee. Assume a `long` salary, with an empty result represented by `OptionalLong` or `Optional<Employee>`.

```java
OptionalLong maxSalary = employees.stream()
        .mapToLong(Employee::getSalary)
        .max();

Optional<Employee> highestPaid = employees.stream()
        .max(Comparator.comparingLong(Employee::getSalary));
```

One pass gives `O(n)` time and constant extra space for a sequential stream. Test an empty list and equal salaries. If ties must prefer the smaller ID or the input must be filtered to active employees, use the worked comparator in the Java section above.

**Q. You joined a team and the lead is unhelpful. What do you do?** Read the available material, make a specific attempt, and ask a narrow question with what you tried and the decision you need. Use the team’s normal support channels and agree on a time to unblock the work. If delivery is at risk, escalate the specific dependency with impact and alternatives. Close the loop by documenting what you learned. Use a real situation if asked for a STAR story.

**Q. Why are you switching?** Give a positive reason linked to the role and a verified example that shows the direction you want. For example, explain why you want more ownership of latency-sensitive Java systems, then name a real system, improvement or learning project that shaped that interest. Describe the next responsibility you want to take on.

## Open only for a gap or after the OA

| File | When to open it |
|---|---|
| [Java interview pack SQL templates](../../src/main/java/org/chijai/java/java-interview-pack/sql-database.md) | Find **Query templates** for another form of a query you could not reconstruct. |
| [Master Revision](WellsFargo_Master_Revision_DSA_LLD_HLD.md) | For technical rounds, use Java/JVM/concurrency, low latency, protocols and the trading designs. Start hands-on with position aggregation, pre-trade risk and matching. |
| [AVP Deep Dive](WellsFargo_AVP_Electronic_Trading_HackerRank_Interview_Experience_Deep_Dive.md) | Open for reported questions, alternative OA mocks, additional DSA such as Safest Path, project cross-questions and the STAR rehearsal. |
