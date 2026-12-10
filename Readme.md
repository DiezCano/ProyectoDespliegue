# ProyectoDespliegue1

Proyecto desarrollado en **Java (JDK 25)** con pruebas unitarias automatizadas mediante **JUnit 5**, documentación generada con **JavaDoc** e integración continua configurada en **GitHub Actions**.

## Estructura del proyecto

```text
ProyectoDespliegue1/
├── .github/workflows/ci.yml   # Pipeline de CI en GitHub Actions
├── docs/                      # Documentación HTML generada con JavaDoc
├── lib/                       # Dependencias externas (JUnit 5 Standalone)
├── src/                       # Código fuente principal
│   ├── BoletinAlumno.java
│   ├── CalculadorNotas.java
│   └── Main.java
├── test/                      # Pruebas unitarias
│   └── CalculadorNotasTest.java
├── .gitignore
└── README.md