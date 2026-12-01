# Llanquihue Tour

## Semana 6 Creando jerarquías de clases con herencia simple

**Estudiante:** Fabian Ignacio Vilca de la Torre

**Asignatura:** Desarrollo Orientado a Objetos I

### Objetivo

Representar los servicios de la agencia mediante una clase base y tres subclases. La herencia permite compartir el nombre y la duración, y agregar información específica para cada servicio.

Esta actividad continúa el proyecto de las semanas anteriores en este mismo repositorio. El punto de entrada de la semana 6 es **`ui.Main`**. La demostración anterior sigue disponible en `app.Main`.

### Clases creadas y organización

```text
src/
├── model/
│   ├── ServicioTuristico.java
│   ├── RutaGastronomica.java
│   ├── PaseoLacustre.java
│   └── ExcursionCultural.java
├── data/
│   └── GestorServicios.java
└── ui/
    └── Main.java
```

- **ServicioTuristico:** clase base con `nombre` y `duracionHoras`. Incluye constructor, getters y `toString()`.
- **RutaGastronomica:** hereda de ServicioTuristico y agrega `numeroDeParadas`.
- **PaseoLacustre:** hereda de ServicioTuristico y agrega `tipoEmbarcacion`.
- **ExcursionCultural:** hereda de ServicioTuristico y agrega `lugarHistorico`.
- **GestorServicios:** su método `crearServiciosDePrueba()` crea dos objetos de cada subclase y los devuelve en un arreglo.
- **ui.Main:** llama al gestor y muestra los seis objetos en consola mediante `toString()`.

Las tres subclases llaman a `super(nombre, duracionHoras)` en sus constructores. Cada una sobrescribe `toString()` con `@Override` y reutiliza `super.toString()` para incluir los datos heredados. La duración admite fracciones de hora.

Se utiliza un arreglo sencillo de seis elementos, sin colecciones ni comprobaciones con `instanceof`. Los archivos y las clases de las semanas anteriores se conservan. La relación entre Persona y Direccion mantiene el ejemplo de composición del proyecto.

### Ejecutar la semana 6 en el IDE

1. Descargar o clonar este repositorio y abrir la carpeta que contiene `src`.
2. Configurar el JDK. La ejecución se comprobó con **JDK 23**.
3. Marcar `src` como carpeta de código fuente si el IDE lo solicita.
4. Abrir **`src/ui/Main.java`** y ejecutar su método `main()`.
5. Comprobar que aparecen seis servicios: dos rutas gastronómicas, dos paseos lacustres y dos excursiones culturales, con nombre, duración y su dato específico.

### Ejecutar desde PowerShell

Situarse en la raíz del repositorio, con `java` y `javac` del JDK disponibles:

```powershell
$fuentes = Get-ChildItem -Path src -Recurse -Filter *.java
javac -encoding UTF-8 -d out $fuentes.FullName
java -cp out ui.Main
```

Para ejecutar la demostración anterior, utilizar `java -cp out app.Main` desde la misma carpeta. La ejecución de la semana 6 no requiere archivos externos.

### Resultado de ejemplo

```text
RutaGastronomica | Nombre: Sabores de Llanquihue | Duracion: 3.0 horas | Paradas: 4
PaseoLacustre | Nombre: Atardecer en el lago | Duracion: 1.5 horas | Embarcacion: Lancha
ExcursionCultural | Nombre: Patrimonio de Frutillar | Duracion: 2.5 horas | Lugar historico: Museo Colonial Aleman
```

Estos son tres ejemplos de los seis registros que muestra el programa. Los datos son ficticios y se utilizan para probar las clases.

---

## Documentación de las semanas anteriores


![Duoc UC](https://www.duoc.cl/wp-content/uploads/2022/09/logo-0.png)

# 🧠 Evaluación Sumativa – Desarrollo Orientado a Objetos I

## 👤 Autor del proyecto

- **Nombre completo:** Fabian Ignacio Vilca De La Torre
- **Asignatura:** Desarrollo Orientado a Objetos I
- **Carrera:** Analista Programador Computacional
- **Sede:** Campus Virtual
- **Institución:** Duoc UC

---

## 📘 Descripción general del sistema

Este proyecto corresponde al desarrollo progresivo de las evaluaciones de la asignatura **Desarrollo Orientado a Objetos I**.

Se trata de un sistema desarrollado en Java para la agencia de turismo **Llanquihue Tour**, cuyo objetivo es representar y gestionar clientes, empleados, direcciones y servicios turísticos mediante programación orientada a objetos.

Durante el desarrollo del proyecto he aplicado conceptos como encapsulamiento, herencia, relaciones entre clases, constructores, getters, setters, colecciones y manejo de excepciones.

Además, incorporé la lectura de archivos de texto para cargar tours, almacenarlos en una colección ArrayList y realizar operaciones de recorrido y filtrado.

El sistema funciona mediante consola y fue desarrollado utilizando IntelliJ IDEA.

---

## 🧱 Estructura general del proyecto

```text
LlanquihueTourSystem/
|
|-- src/
|   |
|   |-- app/
|   |   `-- Main.java
|   |
|   |-- data/
|   |   `-- GestorDatos.java
|   |
|   `-- model/
|       |-- Direccion.java
|       |-- Persona.java
|       |-- Empleado.java
|       `-- Tour.java
|
|-- resources/
|   `-- tours.txt
|
|-- README.md
`-- .gitignore
```

### Descripción de los paquetes

**app:** Contiene la clase Main, desde donde ejecuto el sistema y realizo las pruebas.

**model:** Contiene las clases que representan las entidades principales de la agencia de turismo.

**data:** Contiene GestorDatos, clase encargada de leer los registros del archivo de texto y convertirlos en objetos Java.

**resources:** Contiene el archivo tours.txt, utilizado para almacenar la información de los tours.

---

## 💻 Clases implementadas

### Persona.java

Representa a una persona dentro del sistema.

Contiene los atributos RUT, nombre, correo electrónico y dirección.

Implementé encapsulamiento mediante atributos privados y métodos getters y setters. Además, incorporé validaciones para evitar nombres, RUT y correos vacíos, así como direcciones nulas.

### Direccion.java

Representa una dirección física mediante los atributos calle, número y ciudad.

Esta clase se utiliza dentro de Persona, permitiendo relacionar dos objetos diferentes.

Sus setters comprueban que los datos no sean nulos ni estén vacíos.

### Empleado.java

Representa a los trabajadores de Llanquihue Tour.

Utilicé herencia mediante `extends Persona` para reutilizar los atributos y métodos de la clase base.

Incorporé los atributos propios cargo y sueldoBase, además de validaciones para evitar cargos vacíos y sueldos negativos o no finitos.

También sobrescribí toString() utilizando super.toString() para mostrar tanto los datos heredados como los datos del empleado.

### Tour.java

Representa los servicios turísticos de la agencia.

Cada tour tiene un nombre, un tipo y un precio.

Incorporé getters, setters, constructor y toString(), junto con validaciones para evitar nombres vacíos, categorías vacías y precios negativos.

### GestorDatos.java

Esta clase permite leer los tours desde el archivo tours.txt.

Para desarrollar esta funcionalidad utilicé:

- FileReader para abrir el archivo.
- BufferedReader para leerlo línea por línea.
- split() para separar los datos.
- Integer.parseInt() para convertir los precios.
- ArrayList para almacenar objetos Tour.
- try-catch para controlar errores.

También incorporé un contador de líneas para identificar registros incorrectos y permitir que el programa continúe leyendo los demás.

### Main.java

Es la clase principal del programa.

Desde ella creo objetos Persona, Empleado y Direccion, obtengo los tours cargados desde GestorDatos y muestro los resultados en consola.

También implementé un filtro para identificar tours gastronómicos y una prueba de validación utilizando try-catch.

---

## ⚙️ Conceptos de programación aplicados

### Encapsulamiento

Utilicé atributos privados y métodos públicos para controlar el acceso y modificación de los datos.

### Herencia

La clase Empleado hereda de Persona mediante extends, reutilizando sus características y agregando atributos propios.

### Relaciones entre objetos

La clase Persona contiene un atributo de tipo Direccion para asociar información de una dirección física a una persona.

### Polimorfismo y sobrescritura

Utilicé @Override para sobrescribir el método toString() y personalizar la representación de los objetos.

En Empleado reutilicé el resultado del método de la clase padre mediante super.toString().

### Colecciones

Utilicé ArrayList<Tour> para almacenar los tours obtenidos desde el archivo de texto.

### Manejo de excepciones

Incorporé IllegalArgumentException para rechazar datos incorrectos y try-catch para controlar errores durante la ejecución.

---

## 📂 Lectura de archivos

El archivo resources/tours.txt contiene los registros utilizados por la agencia.

Los datos tienen la siguiente estructura:

```text
Nombre del tour;Tipo;Precio
```

Ejemplo de un registro:

```text
Sabores del Sur;Gastronomico;18000
```

La clase GestorDatos lee cada línea, separa los valores, crea un objeto Tour y lo agrega a un ArrayList.

Si un registro contiene información inválida, el sistema informa el problema y continúa procesando los demás registros.

---

## 🔎 Recorrido y filtrado de tours

En Main.java utilizo un ciclo for-each para recorrer los tours almacenados y mostrar sus datos.

También implementé un filtro mediante getTipo() y equalsIgnoreCase() para mostrar solamente los tours de tipo Gastronomico.

Con los registros actuales, el sistema carga cinco tours, de los cuales dos corresponden a esta categoría.

---

## 🛡️ Validación y manejo de errores

Incorporé validaciones básicas para mejorar la integridad de los datos.

Entre las comprobaciones implementadas se encuentran:

- Evitar nombres y otros textos vacíos.
- Evitar referencias nulas a direcciones.
- Rechazar sueldos negativos o no finitos.
- Rechazar precios negativos.
- Detectar precios que no puedan convertirse a números.
- Detectar registros con una cantidad incorrecta de campos.

Para comprobar el funcionamiento realicé dos pruebas controladas.

**Prueba 1: precio negativo**

Intenté crear un objeto Tour con precio -5000.

El sistema rechazó el dato y mostró:

```text
Validacion detectada: El precio del tour no puede ser negativo.
```

**Prueba 2: precio incorrecto en tours.txt**

Agregué temporalmente un registro con el precio escrito como abc.

El sistema mostró:

```text
Error en linea 6: For input string: "abc"
```

En ambos casos, las excepciones fueron controladas y el programa finalizó normalmente con exit code 0.

El registro de prueba del archivo se eliminó después de comprobar el funcionamiento.

---

## ▶️ Instrucciones para ejecutar el proyecto

1. Descargar o clonar el repositorio.
2. Abrir la carpeta LlanquihueTourSystem en IntelliJ IDEA.
3. Configurar un JDK compatible. El proyecto fue desarrollado con JDK 23.
4. Comprobar que resources/tours.txt esté disponible.
5. Configurar el directorio de trabajo en la raíz del proyecto.
6. Abrir src/app/Main.java.
7. Ejecutar el método main().

El sistema mostrará los clientes, empleados, tours, filtro gastronómico y prueba de validación en la consola.

---

## ✅ Resultado del desarrollo

El proyecto permite demostrar los principales fundamentos de programación orientada a objetos mediante un sistema funcional.

Logré integrar clases relacionadas entre sí, herencia, encapsulamiento, validaciones, lectura de archivos, colecciones y control de excepciones.

Las pruebas realizadas permitieron comprobar la carga de cinco tours, el filtrado de dos tours gastronómicos y la detección de datos incorrectos sin interrumpir la ejecución.

---

## 📚 Tecnologías utilizadas

- Java
- JDK 23
- IntelliJ IDEA
- Archivos TXT
- Git y GitHub para el control de versiones y publicación del proyecto

---

## 🎓 Contexto académico

Proyecto desarrollado con fines educativos para la asignatura Desarrollo Orientado a Objetos I de Duoc UC.
