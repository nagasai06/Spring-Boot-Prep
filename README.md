# Spring Boot Interview Prep – Hands-on Repo

This repository is structured to **practice mid-to-senior level Spring Boot concepts**.  
Each topic is implemented in its **own branch**, so you can quickly switch, run, and demo during interviews.

---

## 📚 Topics Covered (Branches)

| Topic | Branch | What to Practice |
|-------|--------|------------------|
| Core Boot & Config | `boot-autoconfig` | Custom auto-config, profiles, `@ConfigurationProperties`, Actuator basics |
| Data JPA: N+1 & Fetching | `data-n-plus-one` | Reproduce & fix N+1, use `JOIN FETCH` / `@EntityGraph` |
| Data JPA: Projections | `data-projections` | DTO, interface & dynamic projections |
| Transactions | `tx-propagation` | Propagation modes (`REQUIRES_NEW`, `NESTED`), isolation levels |
| REST & Validation | `rest-validation` | Bean validation, `@ControllerAdvice`, exception handling, versioning |
| Security: JWT | `security-jwt` | Stateless auth with JWT, roles/authorities |
| Security: OAuth2 | `security-oauth2` | Resource server, scopes, OpenID basics |
| Reactive APIs | `webflux-demo` | CRUD API with `Flux`/`Mono`, blocking vs non-blocking |
| Messaging: Kafka | `kafka-retry-dlq` | Producer/consumer, retry, DLQ, consumer groups |
| Caching: Redis | `cache-redis` | `@Cacheable`, `@CacheEvict`, TTLs, RedisTemplate |
| Resilience | `resilience4j-circuitbreaker` | Circuit breaker, retry, fallback, metrics |
| Observability | `observability-otel` | Actuator, Micrometer, Prometheus, OpenTelemetry tracing |
| Testing | `testing-testcontainers` | Testcontainers (Postgres, Kafka), slices, WireMock |
| Deployment | `deploy-docker-k8s` | Buildpacks, Dockerfile, K8s manifests, liveness/readiness probes |

---

## ✅ Practice Checklist

Use this checklist to track your progress:

- [ ] Understand and explain **Spring Boot auto-configuration**
- [ ] Fix an **N+1 problem** using `@EntityGraph`
- [ ] Implement **dynamic projections** in Spring Data JPA
- [ ] Show **transaction propagation/isolation** in action
- [ ] Secure an API with **JWT** (stateless)
- [ ] Expose a **custom Actuator endpoint**
- [ ] Build a **WebFlux** endpoint and explain reactive vs MVC
- [ ] Consume messages from **Kafka** with retries & DLQ
- [ ] Use **Redis caching** with TTL + eviction
- [ ] Add **circuit breaker & retry** around an external API
- [ ] Collect **metrics & traces** with Micrometer + OTel
- [ ] Write an integration test with **Testcontainers**
- [ ] Deploy app to K8s with **probes & configs**

---

## 🔧 How to Use

1. Clone the repo:
   ```bash
   git clone https://github.com/nagasai06/Spring-Boot-Prep.git
   cd spring-boot-prep
