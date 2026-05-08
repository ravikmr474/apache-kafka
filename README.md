# Spring Boot Apache Kafka Demo

This project demonstrates a simple Apache Kafka integration using Spring Boot with Java-based configuration.

The application includes:

* Kafka Producer
* Kafka Consumer
* JSON Message Serialization/Deserialization
* Java-Based Kafka Configuration
* REST API to publish messages

---

# Technologies Used

* Java 17
* Spring Boot
* Apache Kafka
* Spring Kafka
* Maven

---

# Project Architecture

```text
REST API
   ↓
Producer Service
   ↓
Kafka Topic (orders)
   ↓
Consumer Service
   ↓
Message Processing
```

---

# Project Structure

```text
src/main/java
│
├── controller
│   └── OrderController.java
│
├── producer
│   └── OrderProducer.java
│
├── consumer
│   └── PaymentConsumer.java
│
├── config
│   └── KafkaConsumerConfig.java
│
├── entity
│   └── Order.java
│
└── KafkaServiceApplication.java
```

---

# Kafka Setup

## Download Kafka

Download Apache Kafka from:

[https://kafka.apache.org/downloads](https://kafka.apache.org/downloads)

---

# Start Kafka (KRaft Mode)

## Step 1: Generate Cluster ID

```bash
bin/windows/kafka-storage.bat random-uuid
```

---

## Step 2: Format Storage

```bash
bin/windows/kafka-storage.bat format -t YOUR_CLUSTER_ID -c config/server.properties --standalone
```

---

## Step 3: Start Kafka Server

```bash
bin/windows/kafka-server-start.bat config/server.properties
```

---

# Create Kafka Topic

```bash
bin/windows/kafka-topics.bat --create --topic orders --bootstrap-server localhost:9092 --partitions 3 --replication-factor 1
```

---

# Verify Topic

```bash
bin/windows/kafka-topics.bat --list --bootstrap-server localhost:9092
```

---

# Application Properties

```properties
spring.application.name=kafka-service

server.port=8080
```

---

# Kafka Consumer Java Config

```java
@Configuration
public class KafkaConsumerConfig {

    @Bean
    public ConsumerFactory<String, Order> consumerFactory() {

        JsonDeserializer<Order> deserializer =
                new JsonDeserializer<>(Order.class);

        deserializer.addTrustedPackages("*");

        deserializer.ignoreTypeHeaders();

        Map<String, Object> config = new HashMap<>();

        config.put(
                ConsumerConfig.BOOTSTRAP_SERVERS_CONFIG,
                "localhost:9092"
        );

        config.put(
                ConsumerConfig.GROUP_ID_CONFIG,
                "group-new-1"
        );

        config.put(
                ConsumerConfig.AUTO_OFFSET_RESET_CONFIG,
                "earliest"
        );

        return new DefaultKafkaConsumerFactory<>(
                config,
                new StringDeserializer(),
                deserializer
        );
    }

    @Bean
    public ConcurrentKafkaListenerContainerFactory<String, Order>
    kafkaListenerContainerFactory() {

        ConcurrentKafkaListenerContainerFactory<String, Order> factory =
                new ConcurrentKafkaListenerContainerFactory<>();

        factory.setConsumerFactory(
                consumerFactory()
        );

        return factory;
    }
}
```

---

# Order Entity

```java
public class Order {

    private Long id;
    private String product;
    private Double amount;

    public Order() {
    }

    public Order(Long id, String product, Double amount) {
        this.id = id;
        this.product = product;
        this.amount = amount;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getProduct() {
        return product;
    }

    public void setProduct(String product) {
        this.product = product;
    }

    public Double getAmount() {
        return amount;
    }

    public void setAmount(Double amount) {
        this.amount = amount;
    }
}
```

---

# Producer Example

```java
@Service
public class OrderProducer {

    @Autowired
    private KafkaTemplate<String, Object> kafkaTemplate;

    public void sendOrder(Order order) {

        kafkaTemplate.send(
                "orders",
                order.getId().toString(),
                order
        );

        System.out.println(
                "Order Sent: " + order.getId()
        );
    }
}
```

---

# Consumer Example

```java
@Component
public class PaymentConsumer {

    @KafkaListener(topics = "orders")
    public void consume(Order order) {

        System.out.println(
                "Received Order: " + order.getId()
        );
    }
}
```

---

# REST API

## Send Order

### Request

```http
POST /orders
```

### Sample JSON

```json
{
  "id": 101,
  "product": "Mobile",
  "amount": 50000
}
```

---

# Expected Output

```text
Order Sent: 101
Received Order: 101
```

---

# Common Kafka Issues Solved

This project also demonstrates fixes for:

* Kafka broker connection issues
* JsonSerializer and JsonDeserializer configuration
* Trusted packages exception
* Type header mismatch
* Consumer deserialization issues
* Kafka listener container factory setup
* Producer/Consumer serialization mismatch

---

# Run the Application

## Start Spring Boot App

```bash
mvn spring-boot:run
```

---

# Useful Kafka Commands

## List Topics

```bash
bin/windows/kafka-topics.bat --list --bootstrap-server localhost:9092
```

## Consume Messages from Console

```bash
bin/windows/kafka-console-consumer.bat --topic orders --from-beginning --bootstrap-server localhost:9092
```

## Produce Messages from Console

```bash
bin/windows/kafka-console-producer.bat --topic orders --bootstrap-server localhost:9092
```

---

# Future Improvements

* Retry Mechanism
* Dead Letter Queue (DLQ)
* Multiple Consumers
* Partitioning Strategy
* Kafka Transactions
* Avro Serialization
* Schema Registry
* Docker Setup
* Kubernetes Deployment

---

# Author

Ravi Kumar
