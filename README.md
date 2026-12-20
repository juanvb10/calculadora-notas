# Calculadora de Notas

Aplicación de consola en Java desarrollada como práctica colaborativa de Git y GitHub (Ejercicio 1 — Introducción a la Ingeniería de Software).

## Funcionalidades

1. **Calcular promedio** (`calcularPromedio`): calcula el promedio de 3 notas en escala de `0.0` a `5.0`.
2. **Verificar aprobación** (`verificarAprobacion`): determina si el promedio alcanza la nota mínima para aprobar.
3. **Calcular nota necesaria** (`calcularNotaNecesaria`): calcula la nota requerida en la evaluación final según la nota acumulada y el porcentaje faltante.
4. **Clasificar desempeño** (`clasificarDesempeno`): clasifica una nota en `Bajo`, `Básico`, `Alto` o `Superior`.

## Estructura del proyecto

```text
calculadora-notas/
├── README.md
├── .gitignore
└── src/
    ├── Main.java
    ├── CalculadoraNotas.java
    └── CalculadoraNotasCli.java
```

## Cómo compilar y ejecutar

Desde la raíz del proyecto:

```bash
javac -d out src/*.java
java -cp out Main
```

## Integrantes y Roles

| Rol | Usuario GitHub | Rama | Funcionalidad |
| :--- | :--- | :--- | :--- |
| Integrador / Dev 1 | `juanvb10` | `feature/calcular-promedio` | Promedio de notas |
| Dev 2 | `juanvb10` | `feature/verificar-aprobacion` | Verificación de aprobación |
| Dev 3 | `juanvb10` | `feature/calcular-nota-necesaria` | Nota necesaria para aprobar |
| Dev 4 | `juanvb10` | `feature/clasificar-desempeno` | Clasificación de desempeño |
