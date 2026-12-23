# NexCart - E-Commerce Platform

## Project Overview

NexCart is an e-commerce platform developed using a phased engineering approach.

The project focuses on building a scalable system while following industry practices such as:

- Domain-driven design
- Test-driven development (TDD)
- Contract-first collaboration
- Incremental migration from core Java domain logic to production-ready architecture

---

# Development Approach

The project will be implemented phase-wise.

The current phase focuses only on the core domain implementation using:

- Pure Java
- In-memory repositories
- Unit testing

External frameworks and infrastructure components will be introduced in later phases.

---

# Team Ownership

## Junior A - Catalog, Inventory & Discovery

Responsibilities:

- Product management
- SKU management
- Inventory tracking
- Stock reservation and release lifecycle
- Inventory concurrency handling


## Junior B - Cart, Checkout & Payments

Responsibilities:

- Shopping cart management
- Cart item handling
- Pricing calculation
- Checkout workflow
- Order lifecycle management
- Payment abstraction

---

# Current Phase: Core Domain Implementation

## Scope

The first milestone focuses on implementing and testing the business domain without external dependencies.

## Included

- Domain models
- Business logic
- DTOs
- Repository interfaces
- In-memory repositories
- Unit tests


## Not Included

The following are intentionally excluded from this phase:

- Spring Boot
- REST APIs
- PostgreSQL / SQL database
- Hibernate / JPA
- Redis / caching
- Real payment gateway integration
- Deployment

---

# Functional Requirements

## Cart Management

The system shall:

- Create and maintain shopping carts.
- Add products to carts.
- Remove products from carts.
- Update item quantities.
- Merge duplicate SKU entries.
- Validate quantity constraints.

---

## Pricing

The system shall:

- Calculate cart subtotal.
- Calculate final checkout amount.
- Maintain consistent pricing during checkout.

---

## Checkout

The system shall:

- Initiate checkout from a valid cart.
- Validate cart contents.
- Generate an order.
- Prevent duplicate checkout submissions.
- Support idempotent checkout requests.

---

## Order Management

The system shall:

- Create orders from cart information.
- Maintain order lifecycle states.
- Prevent invalid state transitions.

---

## Payment

For the current phase:

- Payment processing is considered successful by default.
- Payment is treated as an external system.
- A replaceable payment abstraction will be maintained for future integration.

---

# Timeline

## Week 1

Goals:

- Setup project structure.
- Define domain models.
- Define DTO contracts.
- Define repository interfaces.
- Implement cart and inventory domain logic.
- Create initial unit tests.


## Week 2

Goals:

- Complete checkout workflow.
- Implement pricing logic.
- Add order state management.
- Add payment abstraction.
- Complete edge-case testing.
- Finalize Phase 1 documentation.

---

# Git Branching Strategy

Development follows a branch-based workflow.

main\
|\
|-- junior-a\
|\
|-- junior-b



## Architecture Overview

The project follows a Model View Controller (MVC) inspired architecture.

During the current Phase 1 implementation, only the Model layer is being developed using pure Java.

The architecture is divided into:

- Model Layer:
  - Domain entities
  - Business logic
  - Services
  - Repository interfaces

- Controller Layer:
  - Will be introduced in future phases using Spring Boot REST APIs.

- View Layer:
  - Not part of the current phase.


  ## Phase 1 Layered Architecture

```mermaid
flowchart TD

A[Unit Tests]

A --> B[Service Layer]

B --> C[Domain Model]

C --> D[Repository Interfaces]

D --> E[In-Memory Repository Implementations]
```



## Domain Model UML

```mermaid
classDiagram

class Cart {
    +String cartId
    +String customerId
    +List<CartItem> items
    +addItem()
    +removeItem()
    +updateQuantity()
}

class CartItem {
    +String productId
    +int quantity
    +double unitPrice
}

class Order {
    +String orderId
    +double totalAmount
    +OrderStatus status
}

class Payment {
    +String paymentId
    +PaymentStatus status
}

class CheckoutService {
    +checkout()
}

class PricingCalculator {
    +calculateTotal()
}

class PaymentService {
    +processPayment()
}

class CartRepository {
    <<interface>>
}

class OrderRepository {
    <<interface>>
}

Cart "1" --> "*" CartItem

CheckoutService --> Cart
CheckoutService --> PricingCalculator
CheckoutService --> PaymentService
CheckoutService --> OrderRepository
CheckoutService --> CartRepository

Order --> Payment

PaymentService --> Payment
```