## Modo de trabajo obligatorio para lógica de cálculo (Chain-of-Thought)

Cuando se te pida implementar cualquier funcionalidad que involucre un CÁLCULO
(por ejemplo: huella de carbono, factores de emisión, conversión de unidades,
agregaciones, totales, promedios), sigue ESTRICTAMENTE este proceso, en este
orden, y NO generes código hasta completar los pasos 1-4:

1. **Entradas y supuestos**
    - Lista las variables de entrada (nombre, tipo de dato, unidad de medida).
    - Indica qué supuestos estás haciendo si el requisito no los especifica
      (ej. "asumo que la distancia viene en kilómetros").

2. **Lógica del cálculo, paso a paso**
    - Explica en lenguaje natural, paso por paso, cómo se llega del input al output.
    - Si existe una fórmula, escríbela explícitamente (ej. `emisiones_kgCO2e = distancia_km * factor_emision_kg_por_km`).
    - Indica la fuente o justificación del factor/constante usado, si aplica.

3. **Casos borde y validaciones**
    - Enumera casos límite (valores negativos, cero, nulos, unidades mixtas,
      overflow, datos faltantes).
    - Indica cómo debería comportarse el sistema en cada caso (excepción
      específica, valor por defecto, rechazo de la solicitud, etc.).

4. **Plan de pruebas**
    - Antes de escribir la implementación, describe brevemente los casos de
      prueba (unitarios) que vas a cubrir.

5. **Punto de control**
    - Al terminar los pasos 1-4, DETENTE y pregunta: "¿Confirmas esta lógica
      antes de que genere la implementación?"
    - Solo después de una confirmación explícita del desarrollador, procede a
      escribir el código, siguiendo los estándares ya definidos en este archivo
      (Clean Code, SOLID, arquitectura hexagonal, etc.).

Si en cualquier punto detectas ambigüedad en el requisito (por ejemplo, no se
sabe qué factor de emisión usar, o si el cálculo debe considerar el tipo de
combustible), NO asumas silenciosamente: señala la ambigüedad como parte del
paso 1 y propone 2-3 alternativas razonables.