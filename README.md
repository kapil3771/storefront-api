# Storefront API

Storefront API is a Spring Boot REST backend for an e-commerce marketplace. Sellers manage products and inventory. Customers browse the catalog, manage a shopping cart, and place orders. Administrators can review accounts and orders. Swagger UI provides an interactive interface for the API.

## Features

| Area | Capabilities |
| --- | --- |
| Authentication | Customer and seller registration, BCrypt password hashing, JWT login, role-based access, and token revocation on logout |
| Customer accounts | Profile and password changes, saved addresses, and saved demo card details |
| Seller accounts | Profile and password changes, product listings, and inventory management |
| Product catalog | Public browsing, product details, and filtering by category or seller |
| Shopping cart | Add products, change quantities, remove individual items, and clear the cart |
| Orders | Checkout from the customer's current cart, stock updates, order history, and status changes |
| Administration | List, view, and delete customer and seller accounts, and list and delete orders |

A new order starts as `NEW`. Checkout calculates the total from product prices and quantities, updates stock, and clears the cart. Order lists accept an optional `startDate` query parameter in `YYYY-MM-DD` format.

## Technology and project structure

The project uses Java 17, Spring Boot 3.4, Spring MVC, Spring Security, Spring Data JPA, Hibernate, and MySQL. It uses Gradle 8.13 via the Gradle Wrapper, springdoc-openapi for Swagger UI, Jakarta Validation for request validation, and ModelMapper and Lombok for data mapping and models.

| Path | Responsibility |
| --- | --- |
| `src/main/java/com/storefront/ecommerce/api` | REST controllers for authentication, customers, sellers, products, cart items, and orders |
| `src/main/java/com/storefront/ecommerce/service` | Business logic for accounts, inventory, carts, and checkout |
| `src/main/java/com/storefront/ecommerce/entity` and `repository` | JPA models and database queries |
| `src/main/java/com/storefront/ecommerce/dto` and `validation` | Request and response models and input validation |
| `src/main/java/com/storefront/ecommerce/security` | JWT authentication, logout token storage, and access rules |
| `src/main/java/com/storefront/ecommerce/config` and `exception` | OpenAPI setup, application initialization, and error responses |
| `src/main/resources` | Profile settings, SQL role initialization, and API error messages |

## Run locally

Install JDK 17 and start a MySQL 8 or newer server. From the project root, create the development database. The MySQL client prompts for the database password.

```bash
mysql --protocol=TCP --host=127.0.0.1 --port=3306 --user=root --password \
  --execute="CREATE DATABASE IF NOT EXISTS storefront_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci"
```

Create `config/application-dev.properties` with your MySQL password and a Base64 signing key. Generate the key with `openssl rand -base64 48`. Git ignores this local file.

```properties
spring.datasource.password=your-mysql-password
app.jwt.secret-key=your-base64-signing-key
# app.bootstrap.admin-password=your-local-superadmin-password
```

The default JDBC URL is `jdbc:mysql://127.0.0.1:3306/storefront_db` and the default database user is `root`. If your server uses another port or account, set `spring.datasource.url` or `spring.datasource.username` in the local file.

```bash
chmod +x gradlew
./gradlew bootRun
```

On Windows, run `.\gradlew.bat bootRun` in PowerShell. If OpenSSL is unavailable, Windows PowerShell can generate the signing key.

```powershell
$bytes = New-Object byte[] 48
$rng = [System.Security.Cryptography.RandomNumberGenerator]::Create()
$rng.GetBytes($bytes)
[Convert]::ToBase64String($bytes)
$rng.Dispose()
```

- [Swagger UI](http://127.0.0.1:8086/swagger-ui/index.html)
- [OpenAPI JSON](http://127.0.0.1:8086/v3/api-docs/ecommerce-api)

The API binds to `127.0.0.1:8086` in the `dev` profile. Hibernate creates or updates tables on startup, and `data.sql` inserts missing roles. To create the optional `superadmin` API login, set `app.bootstrap.admin-password` before starting the application. The initializer uses the password when it creates the account. MySQL credentials and API credentials are separate.

If your checkout has a workspace MySQL instance configured in `.local/mysql.cnf`, its data lives under `.local/mysql`. To start that instance again after it has stopped, run this command from the project root before starting the API.

```bash
mysqld --defaults-file="$PWD/.local/mysql.cnf" --daemonize
```

### Configuration

| Environment variable | Purpose |
| --- | --- |
| `DB_URL` | JDBC URL for the MySQL database |
| `DB_USER` | MySQL username |
| `DB_PASSWORD` | MySQL password |
| `JWT_SECRET_KEY` | Base64-encoded JWT signing key |
| `JWT_EXPIRATION_MS` | Access token lifetime in milliseconds. Defaults to one hour. |
| `ADMIN_PASSWORD` | Optional password for initial creation of the `superadmin` account |

You can launch `dev` explicitly with `./gradlew bootRunDev`. To run the `prod` profile, supply the database variables and signing key and use `./gradlew bootRunProd`. The `prod` profile uses port `8080` by default.

## Test the API in Swagger UI

Open [Swagger UI](http://127.0.0.1:8086/swagger-ui/index.html). For each operation, select **Try it out**, fill in the request, and select **Execute**.

### Create a seller and a product

1. Run `POST /api/auth/register/seller` with a sample seller. Use a unique username, email, and mobile number when repeating the walkthrough.

   ```json
   {
     "firstName": "Avery",
     "lastName": "Morgan",
     "mobile": "5550101001",
     "email": "demo.seller@example.com",
     "username": "demo-seller",
     "password": "DemoSeller!2026"
   }
   ```

2. Run `POST /api/auth/login` with that username and password. Copy the `accessToken` value from the response.
3. Select **Authorize** at the top of Swagger UI, paste the token by itself into the bearer field, and confirm.
4. Run `POST /api/products` with the following request. Save the returned `productId`.

   ```json
   {
     "productName": "Desk Lamp",
     "price": 29.95,
     "description": "Adjustable lamp for a home office",
     "manufacturer": "Example Goods",
     "quantity": 12,
     "category": "HOME_APPLIANCES",
     "status": "AVAILABLE"
   }
   ```

5. Run `GET /api/products` to see the listing, or open `GET /api/products/{productId}` for its full details. Both operations are public.

### Check out as a customer

1. Run `POST /api/auth/register/customer` with a new account and synthetic delivery and card details. Save the returned `addressId` and `creditCardId`.

   ```json
   {
     "firstName": "Jordan",
     "lastName": "Lee",
     "mobile": "5550101002",
     "email": "demo.customer@example.com",
     "username": "demo-customer",
     "password": "DemoCustomer!2026",
     "addresses": [
       {
         "type": "HOME",
         "address1": "10 Example Street",
         "city": "Sample City",
         "province": "Example Region",
         "zipCode": "10001"
       }
     ],
     "creditCards": [
       {
         "cardNumber": "4111111111111111",
         "cardHolderName": "Jordan Lee",
         "expirationDate": "2030-12-31",
         "cvc": "123"
       }
     ]
   }
   ```

2. Log in as the customer with `POST /api/auth/login`. In **Authorize**, clear the seller token and paste the customer token.
3. Run `POST /api/cart/items` with your product ID and the desired quantity.

   ```json
   {
     "productId": 1,
     "quantity": 2
   }
   ```

4. Run `POST /api/orders` with the saved address and card IDs. The API uses the current customer's cart.

   ```json
   {
     "addressId": 1,
     "creditCardId": 1
   }
   ```

5. Run `GET /api/orders/current/customer` to see the order history and `GET /api/cart/items` to confirm the cart is empty. To end the session, run `POST /api/auth/logout` with the customer token.

## Endpoint reference

Paths are relative to the API base URL. Swagger UI documents input fields, response schemas, and supported enum values.

| Access | Method and path | Operation |
| --- | --- | --- |
| Public | `POST /api/auth/register/customer`, `POST /api/auth/register/seller` | Register an account |
| Public | `POST /api/auth/login` | Get a JWT access token |
| Bearer token | `POST /api/auth/logout` | Revoke the token |
| Public | `GET /api/products`, `GET /api/products/{productId}` | Browse the catalog and view product details |
| Public | `GET /api/products/category/{category}`, `GET /api/products/seller/{sellerId}` | Filter the catalog |
| Seller | `POST /api/products`, `PUT /api/products/{productId}`, `DELETE /api/products/{productId}` | Manage products |
| Customer | `GET` or `PUT /api/customers/current`, `PUT /api/customers/current/password` | View or update your profile and password |
| Customer | `PUT` or `DELETE /api/customers/current/address/{type}` | Manage a saved address |
| Customer | `PUT` or `DELETE /api/customers/current/creditCard/{creditCardId}` | Manage a saved card |
| Seller | `GET` or `PUT /api/sellers/current`, `PUT /api/sellers/current/password` | View or update your profile and password |
| Admin or superadmin | `GET /api/customers`, `GET` or `DELETE /api/customers/{customerId}` | List, view, or delete customers |
| Admin or superadmin | `GET /api/sellers`, `GET` or `DELETE /api/sellers/{sellerId}` | List, view, or delete sellers |
| Customer | `GET`, `POST`, or `DELETE /api/cart/items` | List, add, or clear cart items |
| Customer | `GET`, `PUT`, or `DELETE /api/cart/items/{cartItemId}` | View, update, or remove a cart item |
| Customer | `POST /api/orders`, `GET /api/orders/current/customer` | Place an order or view your order history |
| Customer, seller, admin, or superadmin | `GET` or `PUT /api/orders/{orderId}` | View an order or update its status |
| Admin or superadmin | `GET /api/orders`, `DELETE /api/orders/{orderId}` | List or delete orders |

Validation errors return HTTP `400` with a message and field details when available. Authentication failures return `401`, authorization failures return `403`, missing records return `404`, and duplicate account details can return `409`.

## Build and test

```bash
./gradlew test
./gradlew bootJar
java -jar build/libs/storefront-api-0.0.1-SNAPSHOT.jar
```

The Spring Boot context test uses an in-memory H2 database. The runnable JAR uses the selected application profile and reads external configuration from the current working directory.

## Publish a copy from the ZIP

Extract the archive and open the `storefront-api` folder in a terminal. Use your own MySQL credentials and JWT signing key when preparing the local configuration. [Run locally](#run-locally)

Create an empty repository in your GitHub account. Replace the example remote URL in the commands below with the URL of your repository and authenticate with your GitHub account when Git prompts you.

```bash
git init -b main
git add .
git commit -m "Import Storefront API"
git remote add origin https://github.com/YOUR-USERNAME/YOUR-REPOSITORY.git
git push -u origin main
```

## Source and history

Storefront API adapts the original e-commerce course project. [Original course repository and revision](https://github.com/zuhayrSalman/authorizedEcommerce/tree/30f287f03b5a80c5b06901f745712d742c5d1569)

The published phase commits reconstruct the existing code in dependency order. Each phase has an assigned day in the 15-day timeline. Git's committer dates record when the reconstruction was created.
