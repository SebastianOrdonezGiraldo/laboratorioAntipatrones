# laboratorioAntipatrones

Proyecto de ejemplo refactorizado por capas (dominio, aplicación, infraestructura, interfaces) con repositorios en memoria y un CLI simple.

## Requisitos
- Java 17+
- Maven 3.8+

## Compilación
```bash
mvn -q -e -DskipTests package
```

## Ejecución (CLI)
```bash
mvn -q -DskipTests exec:java -Dexec.mainClass="com.inventory.interfaces.cli.Main"
```

Si no usas el plugin exec, puedes ejecutar compilando y luego:
```bash
java -cp target/laboratorioAntipatrones-1.0-SNAPSHOT.jar com.inventory.interfaces.cli.Main
```

## Estructura
- `com.inventory.domain`: modelos y excepciones
- `com.inventory.application`: servicios de aplicación
- `com.inventory.infrastructure`: repositorios en memoria y email gateway
- `com.inventory.interfaces.cli`: punto de entrada para demo

