# Java Concurrency and Rate Limiting Demo Application

A Spring Boot application demonstrating thread synchronization, rate limiting, and reflection capabilities in Java. The project showcases practical implementations of concurrent programming patterns and API rate limiting mechanisms.

This application provides a comprehensive example of handling concurrent operations in Java, implementing rate limiting using the token bucket algorithm, and exploring Java reflection capabilities. It features synchronized thread execution for ordered number printing, configurable rate limiting for API requests, and dynamic class inspection using reflection.

## Repository Structure
```
.
├── src/main/java/
│   ├── com/example/demo/           # Core application components
│   │   ├── ConcurrentThreads.java  # Thread synchronization implementation
│   │   ├── controller.java         # REST endpoints
│   │   ├── DemoApplication.java    # Spring Boot entry point
│   │   └── Employee.java           # Employee data model
│   ├── TokenBucket.java            # Rate limiting implementation
│   ├── Example.java                # Interface implementation examples
│   ├── MyObject.java              # Serialization demonstration
│   └── ReflectionExample.java      # Reflection API usage
├── pom.xml                         # Maven project configuration
└── mvnw/mvnw.cmd                   # Maven wrapper scripts
```

## Usage Instructions
### Prerequisites
- Java 22 or higher
- Maven 3.9.x or higher
- Spring Boot 3.3.1
- Lombok library

### Installation

1. Clone the repository:
```bash
git clone <repository-url>
cd <project-directory>
```

2. Build the project:
```bash
./mvnw clean install
```

3. Run the application:
```bash
./mvnw spring-boot:run
```

### Quick Start

1. Using the Concurrent Threads Example:
```java
ConcurrentThreads threads = new ConcurrentThreads(10);
Thread t1 = new Thread(() -> threads.printOddNumber());
Thread t2 = new Thread(() -> threads.printEvenNumber());
t1.start();
t2.start();
```

2. Implementing Rate Limiting:
```java
TokenBucket limiter = new TokenBucket(100, 10); // capacity: 100, rate: 10/sec
if (limiter.allowRequest(1)) {
    // Process request
} else {
    // Request denied due to rate limit
}
```

### More Detailed Examples

1. Employee Data Processing:
```java
@RestController
@RequestMapping("/v1")
public class controller {
    @GetMapping("/fetchEmployees")
    public List<String> getEmployees() {
        return Arrays.asList("Archit", "Anshika");
    }
}
```

### Troubleshooting

1. Thread Synchronization Issues
- Problem: Threads not alternating properly
- Solution: Ensure proper usage of wait() and notify() methods
```java
synchronized void printNumber() {
    while (condition) {
        try {
            wait();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
    // Process
    notify();
}
```

2. Rate Limiting Issues
- Check token bucket configuration
- Monitor token replenishment rate
- Verify thread safety of TokenBucket implementation

## Data Flow
The application implements synchronized thread execution and rate limiting through coordinated components.

```ascii
[Client Request] -> [Rate Limiter] -> [Thread Manager] -> [Synchronized Execution]
                                                      -> [Resource Access]
```

Component interactions:
1. Client requests are first validated by the TokenBucket rate limiter
2. Approved requests are processed by synchronized thread handlers
3. ConcurrentThreads manages thread coordination using wait/notify mechanism
4. Resources are accessed in a thread-safe manner
5. Results are returned through synchronized channels