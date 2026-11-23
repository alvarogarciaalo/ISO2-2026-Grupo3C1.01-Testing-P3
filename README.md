# ISO2-2026-Grupo3C1.01-Testing-P3

Problema 3: **riego**. Grupo **3C1.01**, curso 2026/27.

Base del segundo trabajo teórico y de las prácticas de testing. La implementación del problema y sus tests están pendientes.

## Requisitos

- JDK 21.
- Maven 3.9 o posterior.

## Estructura

```text
pom.xml
README.md
DECISIONS.md
.gitignore
docs/
    enunciado.pdf
    README.md
src/
    main/java/riego/
    test/java/riego/
```

Los archivos `.gitkeep` conservan las carpetas vacías en Git. Las futuras clases deben usar paquetes con nombre, agrupados por responsabilidad.

## Compilación e informes

```shell
mvn clean verify
mvn site
```

- Surefire ejecutará las pruebas JUnit Jupiter de `src/test/java`.
- JaCoCo generará el informe en `target/site/jacoco/index.html` cuando haya clases compiladas y datos de ejecución.
- El mínimo configurado es el **80 % de cobertura de líneas**; un incumplimiento medido hará fallar `verify`.
- Maven Site generará `target/site/index.html`; el informe HTML de pruebas será `target/site/surefire.html` cuando existan pruebas.
- Esta base no contiene código Java ni tests. Por tanto, todavía no hay porcentaje de cobertura que acreditar; Maven y JaCoCo pueden omitir los informes sin datos.

## Organización del trabajo

| Paso | Pareja responsable | Componentes |
| --- | --- | --- |
| Implementación del programa | Pareja 3 | Rodrigo Nieto de la Mata y Javier Sánchez-Bermejo Raez |
| Diseño de casos de prueba | Pareja 1 | Álvaro García Alonso y Carlos González Navarro |
| Implementación de pruebas JUnit | Pareja 2 | Miguel Ángel Molina Soto e Iván Mozos Cabañas |

Usar una rama específica para el programa (por ejemplo, `develop`) y una rama `hotfix` en la fase de implementación de pruebas, conforme al enunciado. Identificar a la pareja responsable de cada paso.

## Documentación

- [Enunciado](docs/enunciado.pdf).
- [Entregables pendientes](docs/README.md).
- [Decisiones](DECISIONS.md).
- [Repositorio principal del equipo](https://github.com/ivanmc28/ISO26-ISO2-3C1.01).

Pendiente: compartir con el equipo y el profesor, y crear/enlazar las wikis y la sección «Parte Testing» del repositorio principal.
