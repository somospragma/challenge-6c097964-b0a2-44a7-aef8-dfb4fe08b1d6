# Implementa y evalúa operaciones CRUD en un sistema NoSQL

En un sistema de gestión de inventario para una tienda en línea, necesitas implementar operaciones CRUD (Crear, Leer, Actualizar, Eliminar) para manejar productos. Además, debes comprender y aplicar los principios de CAP (Consistencia, Disponibilidad, Tolerancia al Particionado) y BASE (Básicamente Disponible, Estado Suave, Eventualmente Consistente) para asegurar la robustez del sistema.

## Informacion General

| Campo | Valor |
|-------|-------|
| **Tema** | Domina las Operaciones CRUD y los Principios de CAP y BASE |
| **Nivel** | senior-l2 |
| **Tipo** | mixed |
| **Tiempo estimado** | 3-4 horas |

## Fases del Reto

### Fase 0: Configuración del Proyecto

**Objetivo:** Obtener el proyecto base funcional enviando el Código Base a un asistente de IA, que lo analizará, corregirá errores y generará un ZIP listo para usar.

**Tiempo estimado:** 15-30 minutos

**Instrucciones:**

- Asegúrate de tener instalado para ejecutar el proyecto: Un IDE o editor de código.
- Copia todo el contenido del campo **Código Base** de este reto — incluyendo el texto de instrucciones que aparece al inicio.
- Abre un asistente de IA (Claude en claude.ai, ChatGPT o Gemini — se recomienda Claude), pega el contenido copiado en el chat y envíalo.
- El asistente analizará los archivos, corregirá errores y generará un archivo ZIP descargable. Descárgalo y extráelo en la carpeta donde quieras trabajar.
- Verifica que el proyecto arranca sin errores.

**Entregable:** El proyecto compila/arranca sin errores.

<details>
<summary>Pistas de conocimiento</summary>

- Copia el Código Base completo incluyendo el texto de instrucciones al inicio — esas instrucciones le indican al asistente exactamente qué hacer con los archivos.
- Si el asistente no genera el ZIP automáticamente al terminar el análisis, escríbele: "genera el ZIP ahora".
- Si el proyecto tiene errores al arrancar, comparte el mensaje de error con el mismo asistente para que lo corrija.

</details>

### Fase 1: Diseño del esquema de datos

**Objetivo:** Definir el esquema de datos para los productos en el inventario.

**Tiempo estimado:** 1 hora

**Instrucciones:**

- Cada producto debe tener un identificador único, nombre, precio, stock y categoría.
- Diseña un esquema que permita realizar operaciones CRUD eficientemente.

**Entregable:** Esquema de datos diseñado y documentado.

<details>
<summary>Pistas de conocimiento</summary>

- Considera la granularidad de los datos y cómo impacta en las operaciones CRUD.
- Piensa en cómo manejarías la consistencia y la disponibilidad en este contexto.

</details>

### Fase 2: Implementación de operaciones CRUD

**Objetivo:** Implementar las operaciones CRUD para los productos en el inventario.

**Tiempo estimado:** 1 hora

**Instrucciones:**

- Crea una función para añadir un nuevo producto al inventario.
- Crea una función para obtener un producto por su identificador.
- Crea una función para actualizar la información de un producto.
- Crea una función para eliminar un producto del inventario.

**Entregable:** Funciones implementadas para realizar operaciones CRUD.

<details>
<summary>Pistas de conocimiento</summary>

- Piensa en cómo manejarías los errores y las validaciones en cada operación.
- Considera cómo podrías mejorar la eficiencia de las operaciones.

</details>

### Fase 3: Aplicación de los principios de CAP y BASE

**Objetivo:** Evaluar y aplicar los principios de CAP y BASE en el sistema.

**Tiempo estimado:** 1 hora

**Instrucciones:**

- Analiza cómo los principios de CAP y BASE se aplican en tu sistema de inventario.
- Identifica al menos un trade-off entre consistencia y disponibilidad en tu implementación.
- Propon una solución para manejar este trade-off de manera efectiva.

**Entregable:** Análisis y propuesta para aplicar los principios de CAP y BASE.

<details>
<summary>Pistas de conocimiento</summary>

- Reflexiona sobre cómo los principios de CAP y BASE impactan en la robustez y la escalabilidad del sistema.
- Considera cómo podrías implementar mecanismos para manejar la eventual consistencia.

</details>

## Dimensiones Evaluadas

- **queEs**: ¿Qué implica el Teorema CAP en el contexto de tu sistema de inventario?
- **paraQueSirve**: ¿Para qué sirve el modelo BASE en tu implementación de operaciones CRUD?
- **comoSeUsa**: ¿Cómo aplicas los principios de CAP y BASE en tu sistema de inventario?
- **erroresComunes**: ¿Qué errores comunes puedes encontrar al implementar operaciones CRUD en un sistema NoSQL?
- **queDecisionesImplica**: ¿Qué decisiones importantes debes tomar al aplicar los principios de CAP y BASE en tu sistema?

## Criterios de Evaluacion

- Diseñar un esquema de datos para operaciones CRUD.
- Implementar funciones para realizar operaciones CRUD.
- Analizar y aplicar los principios de CAP y BASE en el sistema.
- Identificar y manejar trade-offs entre consistencia y disponibilidad.

---

*Reto generado automaticamente por Challenge Generator - Pragma*
