#!/bin/bash

echo "Building Ride Sharing Microservices..."

# Build each service
cd user-service && mvn clean package -DskipTests && cd ..
cd ride-service && mvn clean package -DskipTests && cd ..
cd location-service && mvn clean package -DskipTests && cd ..
cd api-gateway && mvn clean package -DskipTests && cd ..

echo "Build completed successfully!"
