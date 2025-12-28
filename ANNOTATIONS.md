## Annotations learned in week-2

#### 1) @ResponseBody
    
This annotation is used above a method or class to indicate that the return value of the method should be bound to the web response body. It is commonly used in RESTful web services to return data in formats like JSON or XML instead of rendering a view.
#### 2) @RequestMapping
    
This annotation is used to map web requests to specific handler classes or methods in a controller. It can specify the URL path, HTTP method, request parameters, headers, and more to define how incoming requests should be handled.
#### 3) @GetMapping
    
This annotation is a specialized version of @RequestMapping that is used to handle HTTP GET requests. It is typically used to retrieve data from the server, such as fetching resources or displaying information.
#### 4) @PostMapping
    
This annotation is a specialized version of @RequestMapping that is used to handle HTTP POST requests. It is commonly used to submit data to the server, such as creating new resources or processing form submissions.
#### 5) @PutMapping
    
This annotation is a specialized version of @RequestMapping that is used to handle HTTP PUT requests. It is typically used to update existing resources on the server by replacing them with new data.
#### 6) @DeleteMapping
    
This annotation is a specialized version of @RequestMapping that is used to handle HTTP DELETE requests. It is commonly used to delete resources from the server.
#### 7) @PatchMapping
    
This annotation is a specialized version of @RequestMapping that is used to handle HTTP PATCH requests. It is typically used to apply partial updates to existing resources on the server.
#### 8) @PathVariable
    
This annotation is used to bind a method parameter to a URI template variable. It allows you to extract values from the URL path and use them as parameters in your controller methods.
#### 9) @RequestParam
    
This annotation is used to bind a method parameter to a web request parameter. It allows you to extract values from query parameters or form data and use them as parameters in your controller methods.
#### 10) @RequestBody
    
This annotation is used to bind the body of a web request to a method parameter. It allows you to deserialize the request body into a Java object, typically used for handling JSON or XML payloads in RESTful APIs.

#### 11) @Entity
    
This annotation is used to mark a class as a JPA entity, indicating that it represents a table in a relational database. It is typically used in conjunction with other JPA annotations to define the mapping between the class and the database table.
#### 12) @Table
    
This annotation is used to specify the name of the database table that a JPA entity is mapped to. It is added above the entity class definition and allows you to customize the table name if it differs from the default naming convention.

#### 13) @Data
 This is a lombok annotation that generates boilerplate code for Java classes, such as getters, setters, toString, equals, and hashCode methods. It helps reduce the amount of code needed to create data-holding classes. This is equivalent to adding @Getter, @Setter, @ToString, @EqualsAndHashCode, and @RequiredArgsConstructor annotations together.
#### 14) @Builder
    
This is a lombok annotation that provides a builder pattern implementation for Java classes. It generates a nested static builder class with methods to set the values of the fields and a build() method to create an instance of the class. This helps in creating immutable objects with a more readable and flexible syntax.
#### 15) @Id
    
This annotation is used to mark a field as the primary key of a JPA entity. It indicates that the field uniquely identifies each record in the corresponding database table.
#### 16) @GeneratedValue
    
This annotation is used to specify the strategy for generating primary key values for a JPA entity. It can be configured to use different generation strategies, such as auto-increment, sequence, or UUID.
#### 17) @Column
    
This annotation is used to specify the mapping between a field in a JPA entity and a column in the corresponding database table. It allows you to customize the column name, data type, length, and other properties.
#### 18) @JsonProperty 
    
This annotation is used to specify the JSON property name for a field when serializing or deserializing Java objects to/from JSON. It allows you to customize the JSON representation of the field, such as changing the name or specifying whether it should be included in the JSON output.
#### 19) @RestControllerAdvice 
    
This annotation is used to define a global exception handler for RESTful web services. It allows you to handle exceptions thrown by controller methods and return appropriate HTTP responses with error details.
#### 20) @ExceptionHandler 
    
This annotation is used to define a method that handles specific exceptions thrown by controller methods. It allows you to customize the error response for different types of exceptions and return appropriate HTTP status codes and messages.
#### 21) @Valid
    
This annotation is used to indicate that a method parameter or field should be validated according to the validation constraints defined on the corresponding class. It is commonly used in conjunction with JSR-380 (Bean Validation 2.0) annotations to perform validation on incoming request data in RESTful APIs.

## Validation Annotations:
1) @NotNull - field cannot be null
2) @NotEmpty - field cannot be null or of length zero
3) @NotBlank - field cannot be null or blank (trimmed length should be greater than zero)
4) @Size - size constraints for collections, arrays, strings
5) @Email - validates email format
6) @Max, @Min - maximum and minimum value constraints for numbers
7) @Positive, @PositiveOrZero - validates that a number is positive or zero
8) @Negative, @NegativeOrZero - validates that a number is positive/negative or zero
9) @Pattern - validates string field against a regex pattern
10) @Past, @PastOrPresent - validates that a date/time field is in the past or present
11) @Future, @FutureOrPresent - validates that a date/time field is in the future or present
12) @Digits - validates number of integer and fraction digits
13) @DecimalMin, @DecimalMax - validates minimum and maximum values for decimal numbers
14) @AssertTrue, @AssertFalse - validates boolean fields
15) @URL - validates URL format
16) @CreditCardNumber - validates credit card number format
17) @Length - validates the length of a string field
18) @Range - validates that a numeric field falls within a specified range