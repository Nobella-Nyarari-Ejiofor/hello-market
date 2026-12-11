<<<<<<< HEAD
# hello-market
=======
# hello-market

Minimal Spring Boot app showing per-market profile selection (znz / dnr / pwt),
with the active market supplied by a Kubernetes ConfigMap at startup.

## Run locally (pick a market)
    SPRING_PROFILES_ACTIVE=znz mvn spring-boot:run
    # or after packaging:
    mvn -DskipTests package
    java -jar target/hello-market-0.0.1.jar --spring.profiles.active=pwt

    curl localhost:8080/
    # -> Hello World - I am here, it's PWT  [market=PWT, activeProfile=pwt]

## How the market is selected
- application-<market>.yml files are bundled in the jar (one per market).
- SPRING_PROFILES_ACTIVE decides which one wins. It is read ONCE at startup.
- In Kubernetes that value comes from a ConfigMap (k8s/configmap-<market>.yaml).
- Changing the ConfigMap requires a pod restart to take effect.
>>>>>>> d0017d4 (hello-market)
