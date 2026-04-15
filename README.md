# Lab de rendimiento con Docker

Este laboratorio permite simular carga real de CPU, memoria y red utilizando distintos servicios.

## Servicios incluidos

- Java → carga CPU (multi-thread estilo JVM)
- Node → carga CPU (single-thread)
- Python → carga CPU
- Nginx → proxy
- Postgres → base de datos

## Levantar el laboratorio

```bash
docker compose up -d
```

## Ver consumo en tiempo real
```bash
docker stats
```
## Ver contenedores
```
docker ps
```
## Parar laboratorio
```
docker compose down
```

