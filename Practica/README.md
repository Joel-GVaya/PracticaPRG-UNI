# Práctica 1: Programación Orientada a Objetos - Gestión de Tienda

Este proyecto consiste en el desarrollo de un software de gestión para una tienda de ropa ficticia (**"Strafalarius"**), que permite administrar un inventario de prendas y un registro de ventas mediante una interfaz de menú interactivo.

---

## 🛠️ Entorno de Desarrollo

El código de esta práctica ha sido íntegramente desarrollado y testeado utilizando:

- **Visual Studio Code**

---

## 📋 Características del Sistema

El programa implementa las siguientes funcionalidades básicas:

- Añadir prendas al inventario.
- Consultar el stock actual de forma tabular.
- Procesar ventas de artículos específicos.
- Consultar estadísticas de ventas (cantidad y montante total).

---

## ⚙️ Configuración y Detalles de Implementación

### 📦 Gestión del Inventario

> **Capacidad Máxima:**
> El límite del inventario está establecido en **10 artículos**
> (`MAX_SIZE = 10`).

> **Carga Inicial:**
> Al iniciar el programa, el inventario ya cuenta con **6 prendas creadas por defecto**, lo cual facilita la realización de pruebas inmediatas del sistema.

---

### 💰 Registro de Ventas

> **Nota sobre los Tests:**
> Al realizar las pruebas de ventas procesadas, es importante notar que el sistema incluye el **precio del ítem vendido**.
> En los tests realizados, se refleja un precio de **29.99** para el artículo vendido.
> Este detalle se menciona para evitar confusiones al usuario al revisar el balance total de ventas.

---

## 🏗️ Estructura del Proyecto

El código está organizado en los siguientes paquetes:

```txt
app     -> Contiene la clase Main (punto de entrada).
shop    -> Clases ClothingItem e Inventory.
sales   -> Clase SalesRegister para la gestión contable.
test    -> Clases de autoevaluación:
           - TestClothingItem
           - TestInventory
           - TestSalesRegister