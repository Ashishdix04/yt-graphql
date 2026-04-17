

# yt-graphql

This project is built using **GraphQL** with Java and Spring Boot. GraphQL is a modern way to build APIs that makes it easy to get exactly the data you need, and nothing more.

## Why GraphQL?
GraphQL is different from traditional REST APIs. Here’s why it’s important:
- **Flexible queries:** Clients can ask for exactly the data they want, no more and no less.
- **Fewer requests:** You can get all related data in a single request, instead of making multiple API calls.
- **Strongly typed:** The schema defines what data is available, making it easy to understand and use.
- **Easy to evolve:** You can add new fields and types without breaking existing queries.

This makes GraphQL a great choice for modern applications, especially when you have complex data or want to give clients more control.

## What does this project do?
- Lets you create, read, update, and delete Users and Orders using GraphQL queries and mutations.
- Has a web page (Altair) where you can easily test your GraphQL queries.

## How is the project organized?
```
yt-graphql/
├── pom.xml                  # Project settings (Maven)
├── src/
│   ├── main/
│   │   ├── java/com/yt/graphql/yt_graphql/
│   │   │   ├── controllers/    # Handles web/API requests
│   │   │   ├── entities/       # User and Order data
│   │   │   ├── repositories/   # Talks to the database
│   │   │   ├── services/       # Business logic
│   │   │   ├── serviceimpl/    # Service code
│   │   │   └── helper/         # Helper code
│   │   └── resources/
│   │       ├── application.properties
│   │       ├── graphql/schema.graphqls  # GraphQL schema (API structure)
│   │       └── static/altair.html       # Altair GraphQL UI
│   └── test/
│       └── java/com/yt/graphql/yt_graphql/
│           └── YtGraphqlApplicationTests.java
```

## What do you need before running?
- Java 17 or newer
- Maven (or use the provided `mvnw`/`mvnw.cmd` files)

## How to run this project (step by step)
1. **Download the code**
   - If you have Git:
     ```sh
     git clone https://github.com/your-username/yt-graphql.git
     cd yt-graphql
     ```
   - Or just download the ZIP from GitHub and unzip it.

2. **Build the project**
   - On Windows:
     ```sh
     mvnw.cmd clean install
     ```
   - On Mac/Linux:
     ```sh
     ./mvnw clean install
     ```

3. **Start the application**
   - On Windows:
     ```sh
     mvnw.cmd spring-boot:run
     ```
   - On Mac/Linux:
     ```sh
     ./mvnw spring-boot:run
     ```

4. **Open the GraphQL UI**
   - Go to [http://localhost:8080/altair.html](http://localhost:8080/altair.html) in your web browser.
   - You can now try out GraphQL queries and mutations as shown in the `schema.graphqls` file.

## How to run tests
Run this command:
- On Windows:
  ```sh
  mvnw.cmd test
  ```
- On Mac/Linux:
  ```sh
  ./mvnw test
  ```

## How to put this project on GitHub
1. Open a terminal in the project folder.
2. Run these commands:
   ```sh
   git init
   git add .
   git commit -m "First commit"
   ```
3. Go to GitHub, create a new repository, and follow the instructions to push your code:
   ```sh
   git remote add origin https://github.com/your-username/yt-graphql.git
   git branch -M main
   git push -u origin main
   ```

## License
Add your license here if you have one.

---

*You can update this README as your project grows!*
