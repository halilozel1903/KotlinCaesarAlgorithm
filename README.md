# Kotlin Caesar Algorithm

[![CI](https://github.com/halilozel1903/KotlinCaesarAlgorithm/actions/workflows/ci.yml/badge.svg)](https://github.com/halilozel1903/KotlinCaesarAlgorithm/actions/workflows/ci.yml)

The Caesar cipher in Kotlin, in a small console project with a clean architecture.

The **Caesar cipher** moves each letter a fixed number of places through the alphabet, and starts again at A after Z. With a shift of 3, `A` becomes `D` and `Z` becomes `C`. Moving back by the same number decrypts the text. There are only 25 useful shifts, so it is good for learning and useless for secrets.

<img src="docs/screenshots/output.png" width="562" alt="Terminal with the output of ./gradlew -q run">

Only the letters A to Z move. Case, spaces, digits and letters such as ü stay as they are.

## Structure

| Layer | What it does |
| --- | --- |
| [`data`](src/main/kotlin/data) | [`CaesarCipherDataSource`](src/main/kotlin/data/datasource/CaesarCipherDataSource.kt) moves the letters |
| [`domain`](src/main/kotlin/domain) | The use cases for encrypting and decrypting, and the interface of the repository |
| [`presentation`](src/main/kotlin/presentation) | A view model with the state of the screen |

That is more structure than a cipher needs. The project uses it to show the layers with little code.

## Run

You need JDK 17 or newer. The Gradle wrapper downloads the rest.

```sh
./gradlew run
./gradlew test
```
