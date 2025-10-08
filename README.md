# Registrar cita médica — Demo (Swing)

## Requisitos
- JDK 17+
- Maven 3.9+ (opcional, para generar .jar)

## Ejecutar con Maven
```bash
mvn -q -DskipTests package
java -jar target/registrar-cita-1.0-SNAPSHOT.jar
```

## Ejecutar sin Maven (javac/java)
```bash
# Desde la raíz del proyecto
javac -d out $(find src/main/java -name "*.java")
java -cp out app.Main
```

## Flujo demo
1. Ingrese `1234567890` como NSS y presione **Buscar**.
2. Seleccione un médico en la lista.
3. Presione **Apartar slot demo** para crear la cita de ejemplo.
