# Apache Aeron Pub/Sub Lab

A complete testing laboratory for Apache Aeron publish/subscribe messaging system.

## Overview

This project provides a comprehensive setup for testing Apache Aeron's high-performance, low-latency messaging capabilities. It includes:

- **Media Driver Launcher** - Standalone Aeron Media Driver
- **Publisher** - Sends messages to an Aeron channel
- **Subscriber** - Receives messages from an Aeron channel
- **Maven Build** - Easy compilation and execution

## Prerequisites

- **Java 11+** (JDK)
- **Maven 3.6+**
- **Linux/macOS or Windows** with network stack support

## Quick Start

### 1. Clone and Build

```bash
git clone https://github.com/samthaku/aeron-lab.git
cd aeron-lab
mvn clean install
```

### 2. Run Subscriber (Terminal 1)

```bash
mvn exec:java -Dexec.mainClass="com.aeron.lab.Subscriber"
```

Expected output:
```
✓ Subscriber listening on aeron:udp?endpoint=localhost:40123
✓ Stream ID: 1001
✓ Waiting for messages... (Press Ctrl+C to exit)
```

### 3. Run Publisher (Terminal 2)

```bash
mvn exec:java -Dexec.mainClass="com.aeron.lab.Publisher"
```

Expected output:
```
Publisher connected to aeron:udp?endpoint=localhost:40123
Waiting for subscribers...
[0] Published: Message 0 from Publisher
[1] Published: Message 1 from Publisher
...
✓ Publisher completed successfully.
```

### 4. Verify Reception

Check Terminal 1 for:
```
[RECEIVED] Message 0 from Publisher
[RECEIVED] Message 1 from Publisher
...
```

## Project Structure

```
aeron-lab/
├── pom.xml                          # Maven configuration
├── README.md                        # This file
└── src/
    └── main/java/com/aeron/lab/
        ├── MediaDriverLauncher.java # Standalone Media Driver
        ├── Publisher.java           # Message Publisher
        └── Subscriber.java          # Message Subscriber
```

## Configuration

### Channel Format

The default channel configuration is:

```
aeron:udp?endpoint=localhost:40123
```

- **Protocol**: UDP
- **Endpoint**: localhost:40123
- **Stream ID**: 1001

### Customize Channel

To use a different endpoint, modify the `CHANNEL` constant in:
- `Publisher.java`
- `Subscriber.java`

Example for multicast:
```java
private static final String CHANNEL = "aeron:udp?endpoint=224.1.1.1:40123|interface=localhost";
```

## Advanced Usage

### Using Media Driver Launcher

For production-like setups, run Media Driver separately:

```bash
mvn exec:java -Dexec.mainClass="com.aeron.lab.MediaDriverLauncher"
```

## Troubleshooting

| Issue | Solution |
|-------|----------|
| **`Publication.NOT_CONNECTED`** | Subscriber not listening. Start Subscriber first. |
| **`Publication.BACK_PRESSURED`** | Subscriber can't keep up. Increase buffer size or slow down publishing. |
| **`Offer failed`** | Media Driver not running or not enough space in buffer. |
| **Port already in use** | Change port in CHANNEL constant (e.g., 40124). |

## Performance Tuning

### JVM Options

For better latency:

```bash
export MAVEN_OPTS="-Xms1G -Xmx1G -XX:+UseG1GC -XX:MaxGCPauseMillis=5"
```

## References

- [Apache Aeron Official](https://aeron.io/)
- [Aeron GitHub Repository](https://github.com/real-logic/aeron)
- [Aeron Samples](https://github.com/real-logic/aeron/tree/master/samples)
- [Aeron Documentation](https://github.com/real-logic/aeron/wiki)

## License

This lab is provided as educational material. Aeron is licensed under the Elastic License 2.0.

---

**Questions?** Open an issue on GitHub or consult the Aeron documentation.
