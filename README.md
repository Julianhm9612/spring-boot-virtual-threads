# spring-boot-virtual-threads
Understanding Virtual Threads in Spring Boot

https://codefarm0.medium.com/understanding-virtual-threads-in-spring-boot-a-practical-guide-fdf9e25d5172

## Start the Application
mvn spring-boot:run

## Test Traditional Threads with 200 concurrent requests (should see some failures)
seq 1 200 | xargs -n1 -P200 curl -s "http://localhost:8080/api/test/traditional"

## Test Virtual Threads with 5000 concurrent requests (should all succeed)
seq 1 5000 | xargs -n1 -P5000 curl -s "http://localhost:8080/api/test/virtual"
