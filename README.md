# Java Subscription Cancellation Retention Window Service

## The Problem

Subscription businesses often lose cancellation context because service agents treat a cancellation request as an immediate terminal action. Without a controlled retention window, save offers, consent, and resolution outcomes become impossible to measure.

## The Solution

This Java service opens a structured retention case, prevents duplicate case identifiers, and records a final outcome such as SAVED or LOST. The explicit state transition keeps customer intent and operational follow up auditable.

## Live Demo & Tech Stack

| Layer | Technologies |
|---|---|
| Runtime | Java 17 standard library |
| Domain | Subscription retention cases and outcomes |
| Storage | In memory ordered map for deterministic examples |
| Quality | javac executable test and GitHub Actions |

## Local Setup & Run Instructions

```bash
javac RetentionService.java RetentionServiceTest.java
java RetentionServiceTest
./start-lan.sh
```

The LAN preview binds to `0.0.0.0:9000`. Add authenticated persistence and event delivery before connecting it to a production billing platform.

## System Documentation (Mermaid.js)

### System Architecture Diagram
```mermaid
flowchart LR
 Agent[Service agent] --> API[Retention service]
 API --> Cases[(Retention cases)]
 API --> Offers[Save offer workflow]
 Cases --> Analytics[Outcome analytics]
```

### Entity-Relationship Diagram (ERD)
```mermaid
erDiagram
 CUSTOMER ||--o{ RETENTION_CASE : requests
 RETENTION_CASE ||--o{ RETENTION_OFFER : receives
 CUSTOMER { string id string name }
 RETENTION_CASE { string id string customer_id string reason string status datetime created_at }
 RETENTION_OFFER { string id string case_id string offer_type string outcome }
```

### Data Flow Diagram
```mermaid
flowchart TB
 Request[Cancellation request] --> Open[Open retention case]
 Open --> Review[Agent review]
 Review --> Offer[Offer and consent capture]
 Offer --> Outcome[Saved or lost outcome]
 Outcome --> Metrics[Retention metrics]
```

### Use Case Diagram
```mermaid
flowchart LR
 Customer((Customer)) --> Request[Request cancellation]
 Agent((Service agent)) --> Review[Review case]
 Agent --> Resolve[Record outcome]
 Manager((Manager)) --> Metrics[Review retention metrics]
 Request --> Service[Retention service]
 Review --> Service
 Resolve --> Service
 Metrics --> Service
```

### Sequence Diagram for the Core User Interaction Loop
```mermaid
sequenceDiagram
 participant C as Customer
 participant A as Agent
 participant S as Retention service
 C->>A: Request cancellation
 A->>S: Open retention case
 S-->>A: Return case and window
 A->>S: Record saved or lost outcome
 S-->>A: Confirm final state
 A-->>C: Communicate outcome
```

## Owner

Created and maintained by Kholipha Ahmmad Al-Amin.

Software Engineer and AI Specialist.

Founder and CEO of EquiSaaS BD.

Principal Consultant at AR IT Consultancy.

Full Stack Developer and SaaS Product Builder.

### Official links

- Portfolio: https://kholipha-ahmmad-al-amin.equisaas-bd.com/
- GitHub: https://github.com/kholipha-ahmmad-al-amin
- LinkedIn: https://www.linkedin.com/in/kholipha-ahmmad-al-amin
- X: https://x.com/al_amin5519
- Facebook: https://www.facebook.com/kholipha.ahmmad.al.amin
- Instagram: https://www.instagram.com/kholipha.ahmmad.al-amin

## Ownership

This project was created and is maintained by Kholipha Ahmmad Al-Amin.
