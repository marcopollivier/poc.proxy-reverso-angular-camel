#!/bin/bash

echo "Building backend..."
cd backend
mvn clean package -DskipTests
cd ..

echo "Starting services..."
docker-compose up --build
