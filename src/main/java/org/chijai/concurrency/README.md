# LeetCode Concurrency Solutions

Java 17 solutions for every problem currently listed in LeetCode's
[Concurrency problem list](https://leetcode.com/problem-list/concurrency/).

| # | Problem | Repository class | Main synchronization idea |
|---:|---|---|---|
| 1114 | [Print in Order](https://leetcode.com/problems/print-in-order/) | Foo | CountDownLatch phase gates |
| 1115 | [Print FooBar Alternately](https://leetcode.com/problems/print-foobar-alternately/) | FooBar | Two semaphores pass the turn |
| 1116 | [Print Zero Even Odd](https://leetcode.com/problems/print-zero-even-odd/) | ZeroEvenOdd | Three semaphores route the turn |
| 1117 | [Building H2O](https://leetcode.com/problems/building-h2o/) | H2O | Permits plus a reusable barrier |
| 1188 | [Design Bounded Blocking Queue](https://leetcode.com/problems/design-bounded-blocking-queue/) | BoundedBlockingQueue | Lock with notEmpty/notFull conditions |
| 1195 | [Fizz Buzz Multithreaded](https://leetcode.com/problems/fizz-buzz-multithreaded/) | FizzBuzz | Predicate-based condition waiting |
| 1226 | [The Dining Philosophers](https://leetcode.com/problems/the-dining-philosophers/) | DiningPhilosophers | Four-seat gate breaks circular wait |
| 1242 | [Web Crawler Multithreaded](https://leetcode.com/problems/web-crawler-multithreaded/) | WebCrawlerMultithreaded | Concurrent visited set plus dynamic task phaser |
| 1279 | [Traffic Light Controlled Intersection](https://leetcode.com/problems/traffic-light-controlled-intersection/) | TrafficLight | One fair intersection lock |
| Extra | Odd/Even Printer | OddEvenPrinter | Lock and condition alternate two worker threads |
| Extra | Print 1–n with M Threads | PrintNumbersWithMThreads | Semaphore ring passes each worker's turn |
| Extra | Ping/Pong Printer | PingPongSemaphore | Two semaphores alternate ping and pong |
| Extra | ABC Printer | ABCSemaphorePrinter | Three-semaphore ring enforces A, B, C order |

## Copying to LeetCode

The nine judge-defined classes already use LeetCode's required class and
method names; remove the package line before pasting. For problem 1242,
rename WebCrawlerMultithreaded to Solution, remove the nested HtmlParser
interface, and use the HtmlParser supplied by LeetCode.

The implementations deliberately use explicit coordination primitives rather
than timing, sleeps, or spin loops. Conditions are always checked in while
loops so spurious wakeups cannot violate an invariant.
