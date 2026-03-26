# 📱 App1 – Calculadora Básica (Suma de 2 Números)

Aplicación Android desarrollada en **Kotlin** que permite realizar la suma de dos números ingresados por el usuario.

La app implementa una interfaz sencilla pero funcional utilizando **EditText, Button y Toast**, cumpliendo con los requisitos básicos de interacción, validación de datos y visualización de resultados.

Esta aplicación demuestra el uso de componentes fundamentales de Android y la lógica básica de programación.

---

# 🎯 Objetivo de la Aplicación

Permitir al usuario:

- Ingresar dos números.
- Realizar la suma de los valores ingresados.
- Mostrar el resultado de forma clara.
- Validar que los datos ingresados sean correctos.

---

# ⚙️ Tecnologías Utilizadas

- **Kotlin**
- **Android Studio**
- **XML para diseño de interfaces**
- **Toast / Snackbar**
- **ViewBinding / findViewById**

---

# 🧩 Componentes Utilizados

La aplicación utiliza componentes básicos de Android para su funcionamiento:

### 🧾 EditText
Permite al usuario ingresar los números que desea sumar.

### 🔘 Button
Botón que ejecuta la operación de suma.

### 🔔 Toast / Snackbar
Se utiliza para mostrar mensajes al usuario, incluyendo:

- Validación de campos
- Resultado de la operación

### 🏷️ TextView
Se utiliza como título de la aplicación para mejorar la interfaz.

---

# 🧠 Funcionalidades Implementadas

## 1️⃣ Ingreso de datos

El usuario puede ingresar dos números en los campos correspondientes.

---

## 2️⃣ Validación de datos

El sistema valida que ambos campos contengan valores numéricos válidos.

Si el usuario:

- Deja campos vacíos
- Ingresa datos inválidos

Se muestra un mensaje indicando:

> "Ingrese números válidos"

---

## 3️⃣ Cálculo de la suma

Una vez ingresados los datos correctamente:

- Se realiza la suma de ambos números
- Se muestra el resultado al usuario

Ejemplo:

Resultado: 15

---

## 4️⃣ Notificación del resultado

El resultado se muestra mediante:

- **Toast (mensaje emergente)**
- Posicionado en la parte superior de la pantalla (según implementación)

---

# 🎨 Diseño de Interfaz

La aplicación utiliza:

- **LinearLayout** para organizar los elementos
- **TextView** como título principal
- **EditText** con tamaño adecuado para interacción
- **Button** con diseño accesible

Esto permite una interfaz:

- Simple
- Clara
- Fácil de usar

---

# 📁 Estructura del Proyecto

```text
app
├── java/com/example/calculadorabasica
│   └── MainActivity.kt
├── res
│   ├── layout
│   │   └── activity_main.xml
│   └── values
│       └── strings.xml
└── gradle
    └── build.gradle
    └── build.gradle.kts
    └── settings.gradle.kts
 ```
--- 

# 👨‍💻 Desarrolladores

- **Jonás García Corniel – 1-18-4259**
- **Adonis Rodríguez – 117-4399**
- **Euris Joel Acosta – 1-19-3584**
- **Gabriel Hernández Galván – 2-21-3988**
- **Erik Miguel Gil Cruz – 1-22-5249**

---

## 🚀 Cómo Ejecutar el Proyecto

1. Clonar el repositorio

```bash
git https://github.com/jonas-gc22/app-calculadorabasica.git
```

2. Abrir **Android Studio**

3. Seleccionar **Open Project**

4. Buscar la carpeta del proyecto clonado

5. Esperar la sincronización de **Gradle**

6. Ejecutar la aplicación en:

- Un **emulador de Android**
- O un **dispositivo físico**

---

# 📌 Conclusión

La App1 – Calculadora Básica cumple con los requisitos de la tarea al implementar:
•	Interacción con el usuario mediante formularios
•	Validación de datos
•	Uso de componentes básicos de Android
•	Visualización de resultados mediante notificaciones

Esta aplicación sirve como base para comprender el desarrollo de aplicaciones Android y la integración de lógica con interfaz gráfica.