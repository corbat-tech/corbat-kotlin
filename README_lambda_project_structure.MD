# 🧱 Order Platform — Estructura Extendida con AWS Lambda y Reutilización Segura

Este ejemplo amplía el proyecto original para incluir **despliegues en AWS Lambda** como módulos independientes y reutilización de lógica de negocio sin arrastrar dependencias innecesarias.

---

## 🚀 ¿Por qué incluir Lambdas?

- Reducen coste al ejecutarse bajo demanda
- Escalado automático
- Buenas para tareas simples de infraestructura o procesamiento

---

## 🧩 Estructura modular para reutilización de `useCases` sin dependencias pesadas

```
order-platform/
├── order-domain/                         → Solo entidades y lógica pura (sin dependencias externas)
│   └── model/Order.kt, OrderItem.kt, exceptions...
│
├── order-application/                   → Interfaces de casos de uso y lógica orquestadora
│   └── port/input/ProcessEventUseCase.kt
│
├── order-application-impl-db/           → Implementación Spring/JPA para microservicios
│   └── usecase/ProcessEventUseCaseImpl.kt
│
├── order-application-impl-lambda/       → Implementación ligera para AWS Lambda
│   └── usecase/ProcessEventUseCaseImpl.kt
│
├── lambda-order-created-consumer/       → Lambda que escucha eventos `order.created`
│   ├── pom.xml
│   ├── template.yaml
│   └── src/
│       ├── main/kotlin/com/corbat/lambda/ordercreated/
│       │   ├── handler/OrderCreatedHandler.kt
│       │   └── infrastructure/
│       │       ├── messaging/KafkaDeserializer.kt
│       │       └── persistence/OrderDbWriter.kt
│       └── test/kotlin/com/corbat/lambda/ordercreated/OrderCreatedHandlerTest.kt
│
├── lambda-shared-infrastructure/        → Módulo común opcional (DynamoDB, tracing...)
│   └── config/AWSSecretsConfig.kt
```

---

## 📄 Ejemplo de Lambda Handler

```kotlin
package com.corbat.lambda.ordercreated.handler

import com.amazonaws.services.lambda.runtime.Context
import com.amazonaws.services.lambda.runtime.RequestHandler
import com.corbat.order.domain.model.Order
import com.corbat.order.application.port.input.ProcessEventUseCase
import com.corbat.order.application.impllambda.ProcessEventUseCaseImpl

class OrderCreatedHandler : RequestHandler<Order, Unit> {
    private val useCase: ProcessEventUseCase = ProcessEventUseCaseImpl()

    override fun handleRequest(input: Order, context: Context) {
        useCase.process(input)
    }
}
```

---

## 📄 `template.yaml` básico (AWS SAM)

```yaml
AWSTemplateFormatVersion: '2010-09-09'
Transform: AWS::Serverless-2016-10-31
Resources:
  OrderCreatedConsumer:
    Type: AWS::Serverless::Function
    Properties:
      Handler: com.corbat.lambda.ordercreated.handler.OrderCreatedHandler
      Runtime: java21
      CodeUri: .
      MemorySize: 512
      Timeout: 10
      Events:
        OrderCreatedKafka:
          Type: Kafka
          Properties:
            Topics: ["order.created"]
            BootstrapServers: !Ref KafkaBootstrap
```

---

## 📦 Maven padre debe incluir los módulos

```xml
<modules>
  <module>order-domain</module>
  <module>order-application</module>
  <module>order-application-impl-db</module>
  <module>order-application-impl-lambda</module>
  <module>lambda-order-created-consumer</module>
  <module>lambda-shared-infrastructure</module>
</modules>
```

---

## ✅ Beneficios de esta arquitectura

- 🧩 **Reutilización real**: `useCases` compartidos entre microservicios y Lambdas
- 🎯 **Modularidad estricta**: cada implementación está desacoplada
- 🪶 **Lambdas ligeras**: no arrastran Spring o JPA si no lo necesitan
- 🛠 **Testabilidad**: puedes testear `domain` y `application` en aislamiento
- 🔁 **Escalable**: fácil añadir nuevos handlers o implementaciones sin romper otros módulos

---

## 🧪 Testing

- `order-application` se testea con mocks de sus puertos
- Lambdas testean su handler de forma aislada
- Implementaciones (`impl-*`) pueden testear integración con infraestructura (Dynamo, PostgreSQL...)

---

## 🏗 Despliegue

- Lambdas con `template.yaml` vía SAM o CDK
- Microservicios Spring en contenedores/Kubernetes

---

Esta arquitectura permite que cada componente (Lambda, servicio REST, consumer Kafka) use la lógica común **de forma desacoplada, testeable y optimizada para cada contexto de ejecución**.
