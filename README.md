# Microservices Elastic Demo

Proyecto base con:
- Spring Boot 3.2.5
- PostgreSQL
- Kafka
- Elasticsearch
- Kibana
- Docker Compose

## Servicios incluidos
- `catalog-service`: guarda productos en PostgreSQL y publica eventos a Kafka.
- `search-service`: consume eventos Kafka e indexa documentos en Elasticsearch.
- `order-service`: placeholder.
- `inventory-service`: placeholder.
- `api-gateway`: placeholder.

## Arranque
1. Levanta infraestructura:
   ```bash
   docker compose up -d
   ```
2. Arranca `catalog-service`.
3. Arranca `search-service`.
4. Crea un producto:
   ```bash
   curl -X POST http://localhost:8081/products \
     -H "Content-Type: application/json" \
     -d '{
       "id":"p1",
       "name":"Teclado mecánico RGB",
       "description":"Switch blue, formato TKL",
       "category":"peripherals",
       "brand":"KeyPro",
       "price":89.99,
       "available":true
     }'
   ```
5. Busca en Elasticsearch vía `search-service`:
   ```bash
   curl "http://localhost:8082/search/products?q=Teclado"
   ```
6. Abre Kibana en `http://localhost:5601`.

## Crear índice sugerido
```json
PUT /products
{
  "mappings": {
    "properties": {
      "productId": { "type": "keyword" },
      "name": {
        "type": "text",
        "fields": {
          "keyword": { "type": "keyword" }
        }
      },
      "description": { "type": "text" },
      "category": { "type": "keyword" },
      "brand": { "type": "keyword" },
      "price": { "type": "double" },
      "available": { "type": "boolean" }
    }
  }
}
```

## Nota
Es una base didáctica. Para producción conviene añadir:
- Outbox Pattern
- validaciones DTO
- tests
- observabilidad
- seguridad
- versionado de eventos
