# Bài tập 5: Testing Coverage với JaCoCo cho ProductController

## Chạy project

```bash
mvn spring-boot:run
```

## Chạy test và tạo báo cáo JaCoCo

```bash
mvn clean verify
```

Mở báo cáo tại:

```text
target/site/jacoco/index.html
```

## Endpoint

- GET `/api/products`
- GET `/api/products/{id}`
- POST `/api/products`
- PUT `/api/products/{id}`
- DELETE `/api/products/{id}`

API hỗ trợ JSON và XML thông qua content negotiation.
