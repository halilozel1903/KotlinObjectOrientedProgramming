# Kotlin: Object-Oriented Programming

[![CI](https://github.com/halilozel1903/KotlinObjectOrientedProgramming/actions/workflows/ci.yml/badge.svg)](https://github.com/halilozel1903/KotlinObjectOrientedProgramming/actions/workflows/ci.yml)
[![Kotlin 2.5.0](https://img.shields.io/badge/Kotlin-2.5.0-7F52FF?logo=kotlin&logoColor=white)](gradle/libs.versions.toml)
[![JDK 21](https://img.shields.io/badge/JDK-21-437291)](build.gradle.kts)

Nine small lessons that take you from functions to delegation in Kotlin. Every lesson is a runnable program with its own Gradle task and unit tests.

<img src="docs/screenshots/output.png" width="562" alt="Terminal with the output of ./gradlew -q runInheritance">

## Quick start

You need JDK 21 or newer. The wrapper downloads Gradle 9.9.4 and Kotlin 2.5.0.

```bash
git clone https://github.com/halilozel1903/KotlinObjectOrientedProgramming.git
cd KotlinObjectOrientedProgramming
./gradlew -q runDelegation
```

```text
Adding task: Learn scope functions
Adding task: Practice delegation
Tasks: Learn scope functions, Practice delegation
Counter is now 1
Counter is now 2
Report for 2 tasks
Lazy property reused: Report for 2 tasks
```

## Run the lessons

```bash
./gradlew run                # lesson index
./gradlew runFunctions       # functions, input, and factorial
./gradlew runCalculator      # interactive calculator
./gradlew runOverloading     # method overloading and vararg
./gradlew runClasses         # classes, constructors, and properties
./gradlew runInheritance     # inheritance, interfaces, and polymorphism
./gradlew runDataClasses     # data classes, value classes, and sealed types
./gradlew runScopeFunctions  # let, run, with, apply, and also
./gradlew runDelegation      # interface delegation and property delegates
./gradlew runNestedClasses   # nested vs inner classes
```

`runFunctions` and `runCalculator` ask for numbers. Add `-q --console=plain` to keep Gradle's own output away from the prompts:

```text
----------- MENU  14:05:12 ------------
1 - Topla
2 - Çıkar
3 - Çarp
4 - Böl
5 - Çıkış
Seçiminiz : 4
Birinci sayıyı giriniz : 84
İkinci sayıyı giriniz : 2
Sayıların bölümü : 42
```

The console text of `runFunctions`, `runCalculator` and `runOverloading` is in Turkish, as in the course they come from. Code and comments are in English everywhere.

## Lessons

| Lesson | What you learn |
| --- | --- |
| [Functions](src/main/kotlin/functions/Functions.kt) | Named functions, expression bodies, `readln()`, input checks, and a factorial that does not overflow |
| [Calculator](src/main/kotlin/calculator/Calculator.kt) | Functions used together, `when`, `java.time`, and an `enum class` menu |
| [Method overloading](src/main/kotlin/overloading/MethodOverloading.kt) | Overloads, `vararg`, and default parameters |
| [Classes and objects](src/main/kotlin/classes/ClassesAndObjects.kt) | Primary/secondary constructors, `init`, and properties |
| [Inheritance and interfaces](src/main/kotlin/inheritance/InheritanceAndInterfaces.kt) | `open`/`override`, abstract classes, interfaces, encapsulation |
| [Data and sealed classes](src/main/kotlin/modern/DataAndSealedClasses.kt) | `data class`, `value class`, `object`, sealed types, exhaustive `when` |
| [Scope functions](src/main/kotlin/scope/ScopeFunctions.kt) | `let`, `run`, `with`, `apply`, `also`, and fluent object configuration |
| [Delegation](src/main/kotlin/delegation/Delegation.kt) | Interface delegation with `by`, `lazy`, and `Delegates.observable` |
| [Nested classes](src/main/kotlin/nested/NestedClasses.kt) | Nested vs `inner` classes, encapsulation, and per-owner iterators |

## Kotlin OOP notes

- Classes are `final` by default. Mark a type `open` or `abstract` before you inherit from it.
- Prefer a primary constructor with `val` / `var` properties over Java-style fields and setters.
- Use `data class` for values, `object` for singletons, and sealed types for closed hierarchies.
- Scope functions keep object-oriented code concise; prefer `apply` for configuration and `also` for logging or debugging side effects.
- Favor composition and interface delegation (`by`) over long inheritance chains when behavior can be shared.
- Visibility modifiers (`private`, `protected`, `internal`) are the usual way to encapsulate state.
- A single `vararg` function or default arguments often replaces a long list of overloads.

## Tests

```bash
./gradlew build
```

Each package has unit tests. [LessonsTest](src/test/kotlin/app/LessonsTest.kt) also runs every lesson from start to end, and types into the interactive ones.

## Project layout

```
src/main/kotlin/     Lesson sources (one package per example)
src/test/kotlin/     Unit tests, and a run of every lesson
gradle/              Version catalog and wrapper
```

## Resources

- [Kotlin documentation](https://kotlinlang.org/docs/home.html)
- [Object-oriented programming in Kotlin](https://kotlinlang.org/docs/classes.html)
- [Kotlin releases](https://kotlinlang.org/docs/releases.html)

## Support

If these lessons help you, you can [buy me a coffee](https://www.buymeacoffee.com/halilozel1903).
