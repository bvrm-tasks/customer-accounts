#!/bin/bash
set -e

APP_NAME="customer-accounts"
IMAGE_TAG="latest"
PORT=8080
SWAGGER_URL="http://localhost:${PORT}/swagger-ui/index.html"

echo "---------------------------------------"
echo " Cleaning and packaging application..."
echo "---------------------------------------"
mvn clean package

echo "---------------------------------------"
echo " Building Docker image using Spring Boot Buildpacks..."
echo "---------------------------------------"
mvn spring-boot:build-image -Dspring-boot.build-image.imageName=${APP_NAME}:${IMAGE_TAG}

echo "---------------------------------------"
echo " Running Docker container on port ${PORT}..."
echo "---------------------------------------"
docker run -d --name ${APP_NAME}-container -p ${PORT}:8080 ${APP_NAME}:${IMAGE_TAG}

echo "......... Waiting for application to start..."
sleep 10

echo "---------------------------------------"
echo " Opening Swagger UI..."
echo "---------------------------------------"

if command -v xdg-open &> /dev/null; then
  sleep 10
    xdg-open "${SWAGGER_URL}"
sleep 10
elif command -v open &> /dev/null; then
    sleep 10
    open "${SWAGGER_URL}"
        sleep 10
elif command -v start &> /dev/null; then
  sleep 10
    start "${SWAGGER_URL}"
    sleep 10
else
    echo "Please open your browser manually and visit: ${SWAGGER_URL}"
fi

echo " Application is up and running at ${SWAGGER_URL}"
