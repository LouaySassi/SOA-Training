# Architecture Diagrams

## Before (Monolith)
[PHP Client] -> [Monolithic PHP Code] -> [MySQL]

## After (SOA Microservices)
[React Frontend] -> [API Gateway Kong] 
                     -> [Auth Service]
                     -> [Academic Service]
                     -> [Exam Service]
                     -> [Media Service]

Each service has its own isolated database PostgreSQL.