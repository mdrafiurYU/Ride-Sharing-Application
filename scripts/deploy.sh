#!/bin/bash

echo "Deploying Ride Sharing Application..."

# Build images
docker-compose build

# Start services
docker-compose up -d

echo "Application deployed successfully!"
echo "API Gateway: http://localhost:8080"
echo "User Service: http://localhost:8081"
echo "Ride Service: http://localhost:8082"
echo "Location Service: http://localhost:8083"
