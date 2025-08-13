# Sistema de Citas - Backend 
## Datos técnicos
- Java 17 - con Maven
- Springboot 3.5.4
- Sqlite

## Desarrollo
Abrir el proyecto con algún IDE (IntelliJ, Eclipse, Netbeans, etc) y realizar el install con maven:
```sh
mvn install
```
Ejecutar con:
```sh
mvn spring-boot: run
```
## Producción
Ejecutar 
```sh
mvn clean package
```
Localizar archivo jar generado en /target, similar o igual a "sistemaCitas-1.0-SNAPSHOT.jar". Mover archivo al ambiente deseado, mismo que se puede ejecutar con:
```sh
java -jar sistemaCitas-1.0-SNAPSHOT.jar
```
