# gRPC Demo

This is a simple gRPC demo application built with Spring Boot and Java. It demonstrates a basic gRPC service using Protocol Buffers.

## Prerequisites

- Java 21
- Maven 3.6 or higher

## Project Structure

- `src/main/proto/greeter.proto`: Protocol Buffer definition for the gRPC service.
- `src/main/java/dev/uday/grpc_demo/service/GreeterService.java`: Implementation of the gRPC service.
- `src/main/java/dev/uday/grpc_demo/config/GrpcServerRunner.java`: Configuration to start the gRPC server.
- `src/main/java/dev/uday/grpc_demo/GRpcDemoApplication.java`: Main Spring Boot application class.

## Building the Project

1. Clone the repository.
2. Navigate to the project directory.
3. Run the following command to compile the project and generate gRPC code from the proto file:

   ```bash
   mvn clean compile
   ```

   This will generate the necessary Java classes from `greeter.proto` in the `target/generated-sources/protobuf` directory.

## Running the Application

To run the application, use one of the following methods:

### Using Maven

```bash
mvn spring-boot:run
```

### Using the JAR file

First, build the JAR:

```bash
mvn clean package
```

Then run:

```bash
java -jar target/gRPC_demo-0.0.1-SNAPSHOT.jar
```

The gRPC server will start on port 7070. You should see a log message: "gRPC server started on port 7070".

## Testing the gRPC Service

You can test the gRPC service using tools like `grpcurl` or by creating a simple client.

### Using grpcurl

Install `grpcurl` if you haven't already:

```bash
# On macOS
brew install grpcurl

# On Linux
# Download from https://github.com/fullstorydev/grpcurl/releases
```

Then, run the following command to call the `SayHello` method:

```bash
grpcurl -plaintext -d '{"name": "World"}' localhost:7070 dev.uday.grpc_demo.proto.Greeter/SayHello
```

Expected response:

```json
{
  "message": "Hello, World",
  "randomNumber": 42,
  "nested": {
    "id": 1,
    "info": "Sample nested message"
  },
  "array": ["item1", "item2", "item3"]
}
```

### Using a gRPC Client

You can also create a simple Java client or use other gRPC clients to interact with the service.

## Configuration

The application uses Spring Boot's default configuration. You can customize settings in `src/main/resources/application.properties`.

## Dependencies

Key dependencies include:

- Spring Boot Starter Web
- gRPC Java libraries (grpc-netty, grpc-protobuf, grpc-stub)
- Spring gRPC
- Lombok (for annotations)

## License

This project is for demonstration purposes.
