# Session Normale 2 - Microservice

## Noms & Prénoms : OLAMA OMGBA François Xavier
## Classe : Bachelor 3 GLDST

---

## LABO ACADEMY : Architecture microservices Java avec Spring Boot, Spring Cloud (Eureka, Gateway, OpenFeign) et Spring Data JPA sur MySQL

---

## Projets et ordre de démarrage

**1. eureka-serveur**
- Port : 8761
- Rôle : serveur de découverte — doit être démarré en premier
- Interface de supervision : http://localhost:8761

**2. service-produit**
- Port : 8081
- Base de données : produit (MySQL)
- Endpoints :
  - GET  /produits
  - GET  /produits/{id}
  - POST /produits
  - PUT  /produits/{id}
  - DELETE /produits/{id}

**3. service-commande**
- Port : 8082
- Base de données : commande (MySQL)
- Endpoints :
  - POST /commandes
  - GET  /commandes/{id}

**4. gateway**
- Port : 8080
- Rôle : point d'entrée unique — à démarrer en dernier
- Routes (toutes préfixées par /api, StripPrefix=1 retire ce préfixe avant transmission) :
  - /api/produits/**  -> service-produit
  - /api/commandes/** -> service-commande

---

## Questions théoriques

**1. Expliquez le rôle de Eureka et Gateway dans votre architecture.**

Eureka est le serveur de découverte de services. Chaque microservice s'y enregistre au démarrage avec son nom et son adresse. Les autres services consultent Eureka pour trouver l'adresse d'un service sans la coder en dur.

Gateway est le point d'entrée unique de l'architecture. Il reçoit toutes les requêtes des clients, consulte Eureka pour résoudre l'adresse du service cible, puis redirige la requête vers ce service via le préfixe d'URL.

**2. Quels sont les avantages et inconvénients des microservices par rapport à un monolithe ?**

Avantages :
- Déploiement indépendant de chaque service
- Scalabilité ciblée (on ne scale que le service sous charge)
- Isolation des pannes (une panne d'un service n'arrête pas tout)
- Liberté de choix technologique par service

Inconvénients :
- Complexité d'orchestration accrue (Eureka, Gateway, Docker Compose, etc.)
- Communication réseau entre services, source de latence et d'erreurs
- Gestion de plusieurs bases de données distinctes
- Débogage et traçabilité distribués plus difficiles

**3. Pourquoi avoir utilisé StripPrefix=1 dans la configuration du Gateway ?**

Toutes les routes du gateway sont préfixées par `/api` (ex : `/api/produits/**`, `/api/commandes/**`). Le filtre `StripPrefix=1` retire ce segment `/api` avant de transmettre la requête au service cible, qui ne connaît que `/produits/**` ou `/commandes/**`. Cela permet d'isoler les URLs publiques exposées par le gateway des URLs internes propres à chaque microservice.

**4. Qu'est-ce que l'auto-configuration de Spring Boot ? Citez un exemple dans votre projet.**

L'auto-configuration de Spring Boot détecte automatiquement les dépendances présentes dans le classpath et configure les beans nécessaires sans code explicite.

Exemple dans ce projet : la présence de `spring-boot-starter-data-jpa` et de `mysql-connector-java` dans le `pom.xml` déclenche automatiquement la configuration d'une `DataSource`, d'un `EntityManagerFactory` et du gestionnaire de transactions Hibernate. Il suffit de renseigner l'URL, l'identifiant et le mot de passe dans `application.properties` — tout le reste est configuré par Spring Boot.

**5. Si un service produit tombe en panne, comment le système se comporte-t-il (Eureka, Gateway, Feign) ?**

- Eureka : détecte l'absence de heartbeat du service-produit et retire son instance du registre après environ 90 secondes (expiration du lease).
- Gateway : les requêtes vers `/api/produits/**` reçoivent une erreur 503 (Service Unavailable), le service n'étant plus résolvable dans Eureka.
- Feign (dans service-commande) : les appels à `getProductById` et `updateProduct` lèvent une `FeignException`. Sans circuit breaker (Resilience4j ou Hystrix) configuré, les requêtes POST `/commandes` échouent avec une erreur 500 côté service-commande.
