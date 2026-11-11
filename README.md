# 🏔️ Llanquihue Tour System

Sistema de consola en Java desarrollado para la Evaluación Sumativa 1 de **Programación Orientada a Objetos** en Duoc UC.

## 📌 Descripción del Proyecto
Aplicación que modela la gestión de personas, clientes y empleados de la agencia de turismo *Llanquihue Tour*, aplicando los pilares fundamentales de la POO.

## 🚀 Pilares de POO Aplicados
* **Encapsulamiento:** Implementado en la clase `Direccion` con atributos privados (`private`) y métodos `get`/`set`.
* **Composición:** Implementado en la clase `Persona`, la cual contiene una referencia de tipo `Direccion`.
* **Herencia:** Implementado en la clase `Empleado`, la cual extiende (`extends`) de `Persona`.

## 📁 Estructura del Código
```text
LlanquihueTourSystem/
├── src/
│   ├── app/
│   │   └── Main.java         # Clase principal de prueba y ejecución
│   └── model/
│       ├── Direccion.java    # Modela las direcciones (Encapsulamiento)
│       ├── Persona.java      # Modela personas generales (Composición)
│       └── Empleado.java     # Modela empleados del sistema (Herencia)
└── README.md
