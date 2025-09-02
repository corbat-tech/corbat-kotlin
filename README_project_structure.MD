# 🧱 Order Platform — Kotlin Hexagonal Architecture Example

Este proyecto educativo demuestra cómo aplicar **Arquitectura Hexagonal**, **Domain-Driven Design (DDD)**, y **eventos asincrónicos (Kafka)** en un sistema modular Kotlin con Spring Boot.

Está diseñado para ser **simple en lógica de negocio pero riguroso arquitectónicamente**, ideal como referencia para construir sistemas escalables y desacoplados.

---

## 🧠 Principios aplicados

- **DDD (Domain-Driven Design)**: Separación clara entre *dominio*, *casos de uso* y *infraestructura*. Se refleja en las capas `domain`, `application` e `infrastructure`.
- **Hexagonal Architecture (Ports & Adapters)**: El core del negocio no depende de tecnología externa (Spring, Kafka, JPA) gracias al uso de puertos (interfaces).
- **Maven multi-módulo**: Cada microservicio es autónomo, permitiendo despliegue y escalado independiente.
- **Kafka para comunicación asincrónica**: Los servicios reaccionan a eventos como `order.created` o `order.ready`.
- **Preparado para Kubernetes**: Incluye estructura de despliegue con Kustomize por entorno.

---

## 🗂 Estructura general del proyecto (adaptada a domain/application/infrastructure)

```
order-platform/
├── pom.xml
├── README.md
├── docker-compose.yml
│
├── common/
│   ├── pom.xml
│   └── src/main/kotlin/com/corbat/common/
│       ├── dto/
│       │   ├── OrderRequestDTO.kt
│       │   ├── OrderResponseDTO.kt
│       │   └── RatingDTO.kt
│       ├── event/
│       │   ├── OrderCreatedEvent.kt
│       │   ├── OrderReadyEvent.kt
│       │   └── OrderDeliveredEvent.kt
│       ├── exception/
│       │   ├── BusinessException.kt
│       │   └── NotFoundException.kt
│       └── util/
│           └── DateUtils.kt
│
├── order-service/
│   ├── pom.xml
│   ├── src/main/resources/application.yml
│   └── src/main/kotlin/com/corbat/order/
│       ├── OrderApplication.kt
│       ├── domain/
│       │   ├── model/
│       │   │   ├── Order.kt
│       │   │   ├── OrderItem.kt
│       │   │   ├── OrderStatus.kt
│       │   │   └── OrderId.kt
│       │   └── exception/InvalidOrderException.kt
│       ├── application/
│       │   ├── port/
│       │   │   ├── input/CreateOrderUseCase.kt
│       │   │   └── output/
│       │   │       ├── OrderRepository.kt
│       │   │       └── OrderEventPublisher.kt
│       │   └── usecase/CreateOrderUseCaseImpl.kt
│       └── infrastructure/
│           ├── controller/OrderController.kt
│           ├── persistence/
│           │   ├── OrderEntity.kt
│           │   ├── OrderJpaRepository.kt
│           │   └── OrderRepositoryImpl.kt
│           ├── messaging/KafkaOrderEventPublisher.kt
│           ├── mapper/OrderMapper.kt
│           └── config/
│               ├── KafkaConfig.kt
│               └── SwaggerConfig.kt
│
├── kitchen-processor/
│   ├── pom.xml
│   └── src/main/kotlin/com/corbat/kitchen/
│       ├── KitchenProcessorApplication.kt
│       ├── domain/model/KitchenTask.kt
│       ├── infrastructure/
│       │   ├── messaging/
│       │   │   ├── OrderCreatedListener.kt
│       │   │   └── KafkaOrderReadyPublisher.kt
│       │   ├── config/KafkaConsumerConfig.kt
│       │   └── mapper/KitchenMapper.kt
│
├── rating-consumer/
│   ├── pom.xml
│   └── src/main/kotlin/com/corbat/rating/
│       ├── RatingConsumerApplication.kt
│       ├── domain/model/Rating.kt
│       └── infrastructure/
│           ├── messaging/OrderDeliveredListener.kt
│           └── config/KafkaConsumerConfig.kt
│
├── docker/
│   ├── order-service/Dockerfile
│   ├── kitchen-processor/Dockerfile
│   └── rating-consumer/Dockerfile
│
├── k8s/
│   ├── base/
│   │   ├── order-service/deployment.yaml
│   │   ├── kitchen-processor/deployment.yaml
│   │   └── rating-consumer/deployment.yaml
│   └── overlays/
│       ├── dev/kustomization.yaml
│       └── prod/kustomization.yaml
│
└── scripts/init-kafka-topics.sh
```

---

## 🧪 Testing y buenas prácticas

- Tests unitarios con JUnit + Mockito
- Separación estricta de capas (`domain`, `application`, `infrastructure`)
- Lógica de negocio completamente aislada del framework
- Interfaces como contratos (puertos) para inversión de dependencias

---

## 🛠 Comandos útiles

```bash
# Build de todos los módulos
mvn clean install

# Levantar Kafka + PostgreSQL localmente
docker-compose up -d

# Desplegar entorno dev en Kubernetes con Kustomize
kubectl apply -k k8s/overlays/dev

# Ver logs de un microservicio (ej. order-service)
kubectl logs -l app=order-service
```

---

## 📚 Referencias de arquitectura

Inspirado por:
- *Clean Architecture* — Robert C. Martin
- *Implementing Domain-Driven Design* — Vaughn Vernon
- *Software Architecture: The Hard Parts* — Ford & Richards

---

## 🎯 Ideal para:

✅ Entender DDD + Hexagonal en la práctica con Kotlin  
✅ Aprender cómo se separan claramente `domain`, `application` e `infrastructure`  
✅ Practicar eventos Kafka y REST en una arquitectura sólida  
✅ Escalar microservicios de forma progresiva y mantenible
