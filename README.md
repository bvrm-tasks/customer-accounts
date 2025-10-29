
### Problem: Customer Account & Transactions
* A customer has an account. For each operation performed by the customer, a transaction is created and associated with their respective account.
* Transactions are specified by an identifier, a type, an amount, and a creation date. The available types are purchase, installment purchase, withdrawal, and payments.
* Purchase, installment purchase, and withdrawal transaction types are stored with  negative amounts (debt transactions), while payments are stored with positive
amounts (credit transactions)

1 - Implement a REST endpoint for creating accounts.

    1.1 - The request body should receive a document number that uniquely identifies the account owner;

    1.2 - The response body should return the account object if successful, or an error message otherwise;

2 - Implement a REST endpoint for retrieving existing accounts.

    2.1 - The endpoint should receive the accountId as a query parameter;

    2.2 - An invalid accountId value should return an error message;

3 - Implement a REST endpoint for creating transactions.

    3.1 - The request body should receive the account owner ID, the operation type and the amount for the transaction;

    3.2 - The system should validate whether an existing account owner and operation type were informed;

    3.3 - The response body should return the transaction object if successful, or an error message otherwise;

### Build & Run

🔹 Prerequisites

        Java 21
        
        Maven 3.9+
        
        Docker (version: 4.34.3 (170107)
### Using script to build and run the application
You can use the provided `run_customer_app.sh` script to automate the build and run process of the application.
Use the following steps from root project directory:
```bash
chmod +x run_customer_app.sh
./run_customer_app.sh
``` 
### Using the script to stop and remove the Docker container
You can use the provided `stop_customer_app.sh` script to stop and remove the Docker container.
Use the following steps from root project directory:
```bash
chmod +x stop_customer_app.sh
./stop_customer_app.sh
```
### Manual steps to build and run the application
### Build Application (JAR)
    mvn clean package
### Build Docker Image
The following command builds a Docker image for your Spring Boot application using the **Spring Boot Maven plugin**:

    mvn spring-boot:build-image

### Run Application
    docker run -p 8080:8080 customer-accounts:latest
### API Documentation
Once the application is running, you can access the API documentation at:
http://localhost:8080/swagger-ui/index.html
### Monitor logs
To monitor the application logs, you can use the following command to view the logs of the running Docker container:

```bash
docker logs -f $(docker ps -q --filter ancestor=customer-accounts:latest)
```

## Test Application
You can use the following `curl` commands to test the application:
### Create Account
```bash
curl -X POST "http://localhost:8080/accounts" -H "Content-Type: application/json" -d '{"document_number": "12345678900"}'
```
### Get Account by ID
```bash
curl -X GET "http://localhost:8080/accounts/{accountId}"
```
### Create Transaction
```bash
curl -X POST "http://localhost:8080/transactions" -H "Content-Type: application/json" -d '{"account_id": 1, "operation_type_id": 1, "amount": 100.00}'
```   
### Use below command to stop and remove the Docker container and image
```bash
docker stop $(docker ps -q --filter ancestor=customer-accounts:latest) 
docker rm $(docker ps -a -q --filter ancestor=customer-accounts:latest)
```