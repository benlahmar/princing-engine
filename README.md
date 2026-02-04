# Pricing Engine (Hexagonal / Clean) - Skeleton

This project is a **structure-only** Spring Boot 3 / Java 17+ skeleton aligned with a hexagonal architecture:
- `interfaces` : inbound controllers + DTOs
- `application` : use cases + ports
- `domain` : pure business model (no Spring)
- `infrastructure` : outbound adapters + persistence

No business implementation is included.
