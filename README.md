# Smart Food Ordering System

A simple REST API project built with Java 17, Spring Boot, and Spring Core dependency injection.

## Features

- Displays vegetarian and non-vegetarian food details.
- Uses Spring beans and dependency injection.
- Demonstrates `@Component`, `@Autowired`, `@Primary`, `@Qualifier`, `@Lazy`, and `@ComponentScan`.
- Exposes four REST endpoints using `@RestController` and `@GetMapping`.

## Technologies

- Java 17
- Spring Boot 3.4.5
- Spring Web
- Maven

## Project structure

```text
SmartFoodOrdering
├── pom.xml
├── README.md
├── .gitignore
└── src
    └── main
        ├── java
        │   └── com
        │       └── example
        │           └── food
        │               ├── SmartFoodOrderingApplication.java
        │               ├── controller
        │               │   └── FoodController.java
        │               └── service
        │                   ├── FoodService.java
        │                   ├── FoodDetails.java
        │                   ├── VegFoodService.java
        │                   ├── NonVegFoodService.java
        │                   └── FoodRecommendationService.java
        └── resources
            └── application.properties
```

## Run the application

1. Open this project in IntelliJ IDEA.
2. Make sure Project SDK is set to Java 17.
3. Allow IntelliJ to load the Maven dependencies.
4. Run `SmartFoodOrderingApplication.java`.
5. The server starts at `http://localhost:8080`.

You can also run it from a terminal:

```bash
mvn spring-boot:run
```

## REST API endpoints

| HTTP method | Endpoint | Description |
|---|---|---|
| GET | `/food/default` | Shows the default food service (vegetarian). |
| GET | `/food/veg` | Shows vegetarian food details. |
| GET | `/food/nonveg` | Shows non-vegetarian food details. |
| GET | `/food/recommendation` | Shows the recommended food item. |

### Example responses

`GET http://localhost:8080/food/veg`

```json
{
  "foodType": "Vegetarian",
  "foodName": "Paneer Butter Masala",
  "price": 220,
  "availability": "Available"
}
```

`GET http://localhost:8080/food/nonveg`

```json
{
  "foodType": "Non-Vegetarian",
  "foodName": "Chicken Biryani",
  "price": 280,
  "availability": "Available"
}
```

## Spring annotations used

| Annotation | How it is used |
|---|---|
| `@Component` | Registers the service implementations and recommendation service as Spring beans. |
| `@Autowired` | Injects the required dependencies. |
| `@Primary` | Makes `VegFoodService` the default `FoodService` implementation. |
| `@Qualifier` | Selects a specific food service implementation. |
| `@Lazy` | Delays creation of the non-vegetarian service until it is needed. |
| `@ComponentScan` | Scans the `com.example.food` package for Spring components. |
| `@RestController` | Marks the REST controller. |
| `@GetMapping` | Maps HTTP GET requests to the API methods. |

## Notes

- The default implementation is vegetarian because `VegFoodService` uses `@Primary`.
- The recommendation endpoint uses the non-vegetarian service as the sample recommendation.
- The non-vegetarian service is lazily initialized and is requested only when its endpoint or the recommendation endpoint needs it.
