![Docker](https://img.shields.io/badge/Docker-Lab-blue)
![Linux](https://img.shields.io/badge/Linux-Sysadmin-green)
![Java](https://img.shields.io/badge/Java-JVM-orange)
![Python](https://img.shields.io/badge/Python-Backend-yellow)
![Node.js](https://img.shields.io/badge/Node.js-Runtime-brightgreen)
![Nginx](https://img.shields.io/badge/Nginx-Proxy-darkgreen)
![PostgreSQL](https://img.shields.io/badge/PostgreSQL-Database-blueviolet)
![Performance](https://img.shields.io/badge/Performance-Testing-critical)

# Laboratorio de rendimiento con Docker

Este laboratorio simula un entorno real con múltiples servicios para analizar comportamiento de CPU, memoria y red bajo carga controlada.

Está pensado para práctica de troubleshooting y análisis de rendimiento a nivel sistema y aplicación.

---

## Quick Start

```bash
git clone https://github.com/walternoguera/lab-performance.git
cd lab-performance
docker compose up -d --build
```

---

## Servicios incluidos

- Java → carga CPU (multi-thread estilo JVM)
- Node → carga CPU (single-thread)
- Python → carga CPU
- Nginx → proxy inverso
- PostgreSQL → base de datos
- Loader → generador de tráfico

---

## Uso

### Levantar el laboratorio

```bash
docker compose up -d --build
```

### Ver contenedores en ejecución

```bash
docker ps
```

### Monitorizar consumo de recursos

```bash
docker stats
```

### Acceder al sistema

```bash
curl http://localhost:8080
```

El tráfico será balanceado entre los distintos servicios.

---

## Generar carga manual

### Acceder al contenedor loader

```bash
docker exec -it lab-loader sh
```

### Instalar herramientas básicas

```bash
apk add curl
```

### Generar tráfico continuo

```bash
while true; do curl http://lab-nginx; done
```

---

## Parar el laboratorio

```bash
docker compose down
```

---

## Debugging rápido

```bash
docker logs lab-nginx
docker exec -it lab-node sh
docker stats
```

---

## Casos de uso

Este laboratorio permite practicar:

- Análisis de consumo de CPU en distintos runtimes
- Comparación de comportamiento entre Java, Node.js y Python
- Observación de métricas en tiempo real con `docker stats`
- Identificación de cuellos de botella
- Simulación de carga en entornos controlados
- Pruebas de proxy y balanceo con Nginx

---

## Notas técnicas

- Cada servicio se ejecuta en un contenedor independiente
- Se utiliza una red interna de Docker para la comunicación entre servicios
- PostgreSQL utiliza volumen persistente
- Nginx actúa como punto de entrada del sistema
- El laboratorio está pensado para ser simple, extensible y reproducible

---

## Arquitectura

Cliente (loader) → Nginx → Aplicaciones (Java / Node / Python) → PostgreSQL

- Nginx actúa como proxy inverso
- Las aplicaciones generan distintos tipos de carga
- PostgreSQL representa la capa de persistencia
- Loader genera tráfico controlado

---

## Estructura del proyecto

```
lab-performance/
├── app-java/
├── app-node/
├── app-python/
├── docker-compose.yml
├── README.md
└── LICENSE
```

---

## Troubleshooting

### Error: Cannot connect to Docker daemon

```bash
sudo systemctl start docker
```

### Error en build de Dockerfile

```bash
docker compose build --no-cache
```

### Ver logs de un servicio

```bash
docker logs lab-java
```

---

## Posibles mejoras

- Añadir herramientas de benchmarking (wrk, ab)
- Incorporar métricas con Prometheus y Grafana
- Configurar límites de CPU y memoria por contenedor
- Simular fallos y degradación de servicios
- Añadir tracing distribuido

---

## Enfoque

Este laboratorio no busca ser una aplicación productiva, sino un entorno controlado para experimentar, provocar problemas y entender el comportamiento del sistema en condiciones reales.
