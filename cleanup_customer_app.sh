#!/bin/bash
set -e

APP_NAME="customer-accounts"
IMAGE_TAG="latest"
CONTAINER_NAME="${APP_NAME}-container"

echo "---------------------------------------"
echo " Stopping the container and cleaning up Docker container and image..."
echo "---------------------------------------"

# Stop container if it exists
if [ $(docker ps -aq -f name=${CONTAINER_NAME}) ]; then
    echo "Stopping container ${CONTAINER_NAME}..."
    docker stop ${CONTAINER_NAME}
    echo "Removing container ${CONTAINER_NAME}..."
    docker rm ${CONTAINER_NAME}
else
    echo "No container named ${CONTAINER_NAME} found."
fi

# Remove image if it exists
if [ $(docker images -q ${APP_NAME}:${IMAGE_TAG}) ]; then
    echo "Removing image ${APP_NAME}:${IMAGE_TAG}..."
    docker rmi ${APP_NAME}:${IMAGE_TAG}
else
    echo "No image named ${APP_NAME}:${IMAGE_TAG} found."
fi

echo "Docker cleanup completed."
