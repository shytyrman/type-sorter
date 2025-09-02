# Type Sorter CLI

A simple and flexible **CLI tool** built with [Picocli](https://picocli.info/) to sort input files and generate statistics.

## 🚀 Features

- **Single Command**: `sort` (implicit when running the jar)
- **Supports Multiple Input Files**
- **Flexible Output Options**:
    - Output path with `-o`
    - Prefix for output files with `-p`
- **Statistics Modes**:
    - Full statistics (`-f`)
    - Short statistics (`-s`)
- **Append Mode** (`-a`) to keep previous results and add new files
- Built-in `--help` and `--version` commands

## 🛠️ Building the Project

This project uses **Gradle** and the **Shadow plugin** to build a self-contained executable JAR (also known as a "fat jar" or "uber jar") including all dependencies.

### 1. Clone the Repository

```bash
git clone https://github.com/yourusername/type-sorter.git
cd type-sorter
````

### 2. Build with Gradle

To build a normal JAR:

```bash
./gradlew build
```

The result will be in `build/libs/type-sorter-1.0-SNAPSHOT.jar`.

### 3. Build a Fat JAR with Shadow

To build a JAR that includes all dependencies (recommended for running on any system):

```bash
./gradlew shadowJar
```

This will create:

```
build/libs/type-sorter-1.0-SNAPSHOT-all.jar
```

This `-all.jar` is the one you should run.

## 🖥️ Usage

Run the tool using:

```bash
java -jar build/libs/type-sorter-1.0-SNAPSHOT-all.jar [options] [files...]
```

### Example Commands

* **Show help**:

```bash
java -jar type-sorter-1.0-SNAPSHOT-all.jar --help
```

* **Sort single file and output results to default location**:

```bash
java -jar type-sorter-1.0-SNAPSHOT-all.jar input1.txt
```

* **Sort multiple files and specify output path**:

```bash
java -jar type-sorter-1.0-SNAPSHOT-all.jar -o result/ input1.txt input2.txt
```

* **Append new files to previous results**:

```bash
java -jar type-sorter-1.0-SNAPSHOT-all.jar -a input3.txt
```

* **Show full statistics**:

```bash
java -jar type-sorter-1.0-SNAPSHOT-all.jar -f input1.txt
```

* **Show short statistics with prefix for outputs**:

```bash
java -jar type-sorter-1.0-SNAPSHOT-all.jar -s -p sorted_ input1.txt input2.txt
```

## 📄 Command Reference

```
Usage: sort [-afhsV] [-o=<outputPath>] [-p=<prefix>] [<path>...]
      [<path>...]         path to input files
  -a, --append            add files to sorting without deleting previous outputs
  -f, --full              show full stats
  -h, --help              Show this help message and exit.
  -o, --output=<outputPath>
                          set an output path
  -p, --prefix=<prefix>   set a prefix to output files
  -s, --short             show short stats
  -V, --version           Print version information and exit.
```

## 🧰 Requirements

* Java 17+ (recommended)
* Gradle (or use included Gradle Wrapper)
* ```picocli
  dependencies {
    implementation 'info.picocli:picocli:4.7.7'
    annotationProcessor 'info.picocli:picocli-codegen:4.7.7'
  }
