## Bitácora de Prompts

Registro literal de los prompts principales enviados a GitHub Copilot durante
el desarrollo, y un resumen de la decisión clave tomada a partir de cada
respuesta.

### Fase 1 — Diseño y Definición de Prompts

**1. Prompt de contexto** — `.github/copilot-instructions.md` (completo, ver archivo).
Define rol, stack tecnológico y estándares de codificación (SOLID, Clean
Code, Clean Architecture/Hexagonal).

**2. Prompt de Chain-of-Thought** — `.github/carbon-calculation.prompt.md`
(completo, ver archivo). Obliga a explicar entradas/supuestos, lógica paso a
paso, casos borde y plan de pruebas antes de escribir código, y a esperar
confirmación explícita.

---

### Fase 2 — Implementación Asistida

**Prompt 1 — Esqueleto del microservicio:**
> "Basado en las instrucciones de este proyecto (.github/copilot-instructions.md),
> necesito que generes el esqueleto inicial del microservicio
> 'carbon-tracker-service': pom.xml con Spring Boot 3.x, Java 21, y las
> dependencias ya listadas en las instrucciones (Spring Web, Validation,
> JUnit 5, Mockito, springdoc-openapi). Clase principal
> @SpringBootApplication. Estructura de carpetas inicial siguiendo Clean
> Architecture / Arquitectura Hexagonal (domain, application,
> infrastructure), aunque estén vacías por ahora. application.yml básico
> (puerto, nombre de la app). Antes de crear los archivos, explícame
> brevemente qué estructura de carpetas vas a usar y por qué, según los
> principios definidos en las instrucciones."

**Respuesta clave (resumen):** propuso `domain / application / infrastructure`
justificando bajo acoplamiento, alta cohesión y testabilidad. Aceptado sin cambios.

**Prompt 2 — Función principal de cálculo (vía `/carbon-calculation`):**
> "/carbon-calculation
> Necesito la lógica de dominio para calcular las emisiones de CO2e de un
> trayecto en vehículo.
> Entradas: distanciaKm (double), tipoVehiculo (GASOLINA, DIESEL, ELECTRICO).
> Fórmula: emisionesKgCO2e = distanciaKm * factorEmision(tipoVehiculo)
> Factores (kgCO2e/km): GASOLINA=0.192, DIESEL=0.171, ELECTRICO=0.053
> Sigue el proceso definido en el prompt: primero entradas y supuestos, luego
> la lógica paso a paso, luego casos borde, luego plan de pruebas. NO generes
> código todavía — espera mi confirmación. Ubica esta lógica en la capa
> 'domain', sin dependencias de Spring."

**Respuesta clave (resumen):** razonamiento CoT completo con 9 casos de prueba
y casos borde (distancia 0/negativa/NaN/Infinity, tipo nulo/no soportado).

**Prompt de confirmación:**
> "Confirmo la lógica con estas precisiones: 1. distanciaKm = 0 es válida →
> resultado 0.0 kgCO2e. Solo se rechazan valores negativos, NaN o Infinity.
> 2. El resultado se mantiene como double, redondeado a 2 decimales
> (documenta esto como decisión técnica, no lo dejes implícito). 3. Usa
> excepciones de dominio específicas (no genéricas): InvalidDistanceException
> y UnsupportedVehicleTypeException, ambas en el paquete domain.exception.
> Procede con la implementación en la capa domain (...)."

**Prompt 3 — Capas application e infrastructure:**
> "Ya tenemos el dominio (Trip, VehicleType, excepciones) validado y probado.
> Ahora necesito construir el caso de uso y el controlador REST, manteniendo
> la separación de responsabilidades definida en Clean Architecture. Antes de
> escribir código: 1. Explícame qué clases vas a crear en 'application' (...)
> 2. Explícame qué clases vas a crear en 'infrastructure' (...) 3. Indica
> cómo el controlador va a manejar las excepciones de dominio (...). Espera
> mi confirmación antes de generar los archivos."

**Respuesta clave (resumen):** propuso `CalculateTripEmissionsUseCase` (sin
Spring), `TripController`, DTOs, `TripMapper`, `GlobalExceptionHandler`;
decidió no introducir un puerto/repository por no haber persistencia aún.

**Prompt de confirmación con ajustes:**
> "Confirmo la propuesta de capas (...) con estos ajustes: 1. En
> CalculateTripRequestDto, agrega validación con Jakarta Bean Validation:
> @NotNull y @PositiveOrZero en distanciaKm, @NotNull en tipoVehiculo (...).
> 2. Usa el formato de error con timestamp/status/error/message/path (...).
> 3. Agrega un caso en el GlobalExceptionHandler para
> MethodArgumentNotValidException (...)."

---

### Fase 3 — Calidad y Pruebas

**Prompt 1 — Auditoría de cobertura:**
> "Revisa la suite de pruebas actual (TripTest, CalculateTripEmissionsUseCaseTest,
> TripControllerIntegrationTest) contra esta lista de casos de borde: distancia
> cero, negativa, NaN, Infinity; tipo de vehículo nulo o no soportado; payload
> JSON malformado o con campos faltantes; respuesta de error con formato
> incorrecto; concurrencia. Indica qué casos YA están cubiertos y cuáles
> faltan. No generes código todavía, solo el diagnóstico."

**Respuesta clave (resumen):** identificó huecos reales — campos faltantes,
tipo inválido como string, JSON malformado, verificación parcial del formato
de error.

**Prompt 2 — Generación priorizada de tests faltantes:**
> "Prioriza y genera las siguientes pruebas faltantes, en este orden: 1.
> request con distanciaKm ausente → 400. 2. request con tipoVehiculo ausente
> → 400. 3. request con tipoVehiculo como string no válido → 400. 4. JSON
> sintácticamente malformado → 400. 5. Refuerza el test existente de formato
> de error (...). 6. Agrega el caso de distanciaKm=Infinity en el use case.
> No agregues pruebas de concurrencia: el caso de uso es stateless y Trip es
> inmutable, así que no aplica — documenta esto como decisión técnica."

**Prompt 3 — Code review en sesión nueva:**
> "Actúa como un revisor de código senior, especializado en seguridad y
> rendimiento de aplicaciones Spring Boot. No conoces el contexto previo de
> este proyecto (...). Enfócate específicamente en: 1. Seguridad (...) 2.
> Rendimiento (...) 3. Cualquier violación de los principios SOLID o Clean
> Code (...). Sé crítico y específico."

**Respuesta clave (resumen):** detectó falta de límite máximo en `distanceKm`,
mensajes de excepción sin sanitizar expuestos al cliente, dependencia muerta
(`TripMapper` no usado en el controlador), y nombrado incorrecto de
`UnsupportedVehicleTypeException` para el caso de valor nulo.

**Decisión final:** se aceptaron las correcciones de seguridad y limpieza de
código; se rechazaron dos sugerencias de micro-optimización (evitar crear la
entidad `Trip`, separar validación/cálculo dentro de `Trip`) por representar
sobre-ingeniería sin beneficio real en el alcance actual del proyecto.