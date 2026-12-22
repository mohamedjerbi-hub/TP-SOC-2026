# TPs SOC 2026 — SOAP, REST & GraphQL

Ce dépôt regroupe les trois travaux pratiques réalisés dans le cadre du module **Service-Oriented Computing (SOC)** :

| Dossier | Protocole | Technologie | Port | Description |
| :--- | :--- | :--- | :--- | :--- |
| [`ClientSOAP2026`](./ClientSOAP2026) | **SOAP** | Java 8 + JAX-WS (`jaxws-maven-plugin`) | Client (`9090` côté serveur) | Client SOAP généré depuis le WSDL `BanqueService?wsdl` (`convert`, `getCompte`, `getComptes`) |
| [`banqueWSREST`](./banqueWSREST) | **REST** | Spring Boot 3.5.6 + Jersey (JAX-RS) + Spring Data REST + H2 | `8089` | API REST bancaire exposant les comptes en **JSON** et **XML** |
| [`BookDetails`](./BookDetails) | **GraphQL** | Spring Boot 3.5.7 + `spring-boot-starter-graphql` | `8081` | Service GraphQL de gestion de livres, auteurs et catégories avec GraphiQL |

---

## 1. `ClientSOAP2026` (Client SOAP)

Client JAX-WS (`ma.ensc.client.ClientWS`) consommant le service SOAP `BanqueService` via le proxy généré dans `ma.ensc.proxy`.

- **Opérations appelées :** `convert(4500)`, `getCompte(3)`, `getComptes()`.
- **Compilation :**
  ```bash
  cd ClientSOAP2026
  mvn clean compile
  ```

---

## 2. `banqueWSREST` (Service REST)

Service web REST Spring Boot avec base H2 en mémoire (`jdbc:h2:mem:banque`) et support JSON/XML (`jackson-dataformat-xml`).

- **Lancement :**
  ```bash
  cd banqueWSREST
  ./mvnw spring-boot:run
  ```
- **Endpoints principaux (`http://localhost:8089`) :**
  - Jersey (JAX-RS, JSON & XML via en-tête `Accept`) :
    - `GET /banque/comptes`
    - `GET /banque/comptes/{id}`
  - Spring Data REST : `/api`
  - Console H2 : `http://localhost:8089/h2-console`

---

## 3. `BookDetails` (Service GraphQL)

Service web **GraphQL** Spring Boot (aucun gRPC dans ce TP) exposant le schéma `src/main/resources/graphql/schema.graphqls` et l'interface **GraphiQL**.

- **Lancement :**
  ```bash
  cd BookDetails
  mvn spring-boot:run
  ```
- **Interface GraphiQL :** `http://localhost:8081/graphiql`
- **Endpoint GraphQL :** `POST http://localhost:8081/graphql`
- **Exemples de requêtes :**
  ```graphql
  query {
    bookById(id: "book-1") {
      id
      name
      pageCount
      author {
        firstName
        lastName
      }
      category {
        type
        description
      }
    }
  }
  ```
  ```graphql
  mutation {
    addBook(
      id: "book-6"
      name: "Clean Code"
      pageCount: 464
      authorId: "author-5"
      categoryId: "cat-5"
    ) {
      id
      name
    }
  }
  ```
