# IDOC to EDI X12 Mapper

A Java-based open-source tool for converting IDOC (Intermediate Document) XML files from SAP to EDI X12 format.

## Overview

This project converts SAP IDOC ORDERS05 into EDI X12 850 (Purchase Order) format using open-source Java libraries.

## Quick Start

1. **Build:** `mvn clean install`
2. **Run:** `mvn exec:java`

## Features

- Converts IDOC XML to EDI X12 850 format
- Handles complex IDOC structures
- Safe error handling with fallbacks
- Comprehensive documentation

## Project Structure

```
idoc-to-x12-mapper/
├── pom.xml
├── src/main/java/com/example/idocmapper/
│   ├── IdocToX12Mapper.java
│   └── model/ (9 model classes)
├── src/main/resources/
│   ├── sample-idoc.xml
│   └── logback.xml
└── output/
```

## Usage

```java
IdocToX12Mapper mapper = new IdocToX12Mapper();
String x12 = mapper.convertIdocToX12("input.xml");
```

## Dependencies

- Jackson XML
- SLF4J/Logback  
- JUnit

## License

Open source - use freely.

