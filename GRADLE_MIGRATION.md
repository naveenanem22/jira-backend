# Gradle Migration Guide

## Overview
The JIRA backend has been migrated from Maven to Gradle. This guide explains the changes and how to use the new build system.

## What Changed?

### Removed Files
- `pom.xml` - Maven configuration file

### Added Files
- `build.gradle` - Gradle build configuration
- `settings.gradle` - Gradle project settings
- `gradle.properties` - Gradle properties
- `gradlew` - Gradle wrapper script (Unix/Linux/Mac)
- `gradlew.bat` - Gradle wrapper script (Windows)
- `gradle/wrapper/gradle-wrapper.properties` - Gradle wrapper configuration

## Why Gradle?

Gradle offers several advantages over Maven:
- **Faster builds** - Gradle has better incremental build support
- **More flexible** - Easier to extend and customize builds
- **Cleaner syntax** - Gradle DSL is more readable than XML
- **Better for multi-project builds** - Easier to manage complex project structures
- **Active development** - Gradle has a more active development community

## Getting Started

### Option 1: Using Gradle Wrapper (Recommended)

The Gradle wrapper allows you to build the project without installing Gradle globally.

#### On Windows:
```bash
gradlew clean build
gradlew bootRun
gradlew test
```

#### On Unix/Linux/Mac:
```bash
./gradlew clean build
./gradlew bootRun
./gradlew test
```

### Option 2: Using Gradle (if installed)

If you have Gradle installed globally:

```bash
gradle clean build
gradle bootRun
gradle test
```

## Common Gradle Tasks

### Build Tasks
```bash
# Clean build
./gradlew clean build

# Build without running tests
./gradlew build -x test

# Create executable JAR
./gradlew bootJar
```

### Run Tasks
```bash
# Run Spring Boot application
./gradlew bootRun

# Run with arguments
./gradlew bootRun --args='--server.port=9000'
```

### Test Tasks
```bash
# Run all tests
./gradlew test

# Run specific test class
./gradlew test --tests com.jira.app.service.AuthServiceTest

# Run tests with coverage
./gradlew test --info
```

### Dependency Tasks
```bash
# List all dependencies
./gradlew dependencies

# Check for dependency updates
./gradlew dependencyUpdates
```

### Development Tasks
```bash
# Watch for changes and rebuild (requires continuous build plugin)
./gradlew build --continuous

# Build only changed files
./gradlew assemble
```

## Project Structure

```
jira-backend/
├── build.gradle              # Main build configuration
├── settings.gradle            # Project settings
├── gradle.properties          # Gradle properties
├── gradlew                    # Gradle wrapper (Unix)
├── gradlew.bat                # Gradle wrapper (Windows)
├── gradle/
│   └── wrapper/
│       └── gradle-wrapper.properties
├── src/
│   ├── main/
│   │   ├── java/
│   │   └── resources/
│   └── test/
└── build/                     # Build output directory (generated)
```

## Configuration

### Gradle Version
The project uses Gradle 8.5. To update:
1. Edit `gradle/wrapper/gradle-wrapper.properties`
2. Change `distributionUrl` to desired Gradle version

### Java Version
- **Source**: Java 17
- **Target**: Java 17
- To change, edit `sourceCompatibility` in `build.gradle`

### Dependencies
All dependencies are declared in `build.gradle`. To add a new dependency:

```gradle
dependencies {
    implementation 'group:artifact:version'
}
```

## IDE Integration

### IntelliJ IDEA
- Open project and select "Open as Gradle Project"
- IDEA automatically configures Gradle
- Run configurations are created for bootRun, test, etc.

### Eclipse
- Install Buildship plugin
- Import as Gradle project
- Right-click project > "Configure" > "Convert to Gradle Project"

### VS Code
- Install "Gradle for Java" extension
- Extension automatically detects and configures Gradle
- Use command palette to run Gradle tasks

## Gradle Wrapper Advantages

The Gradle wrapper ensures:
- **Consistent builds** - Everyone uses the same Gradle version
- **No installation required** - Users don't need to install Gradle
- **Version control** - Gradle version is tracked in git
- **CI/CD friendly** - Container images don't need Gradle pre-installed

## Troubleshooting

### Build Fails with Heap Space Error
```bash
# Increase heap size
export GRADLE_HOME_OPTS=-Xmx1024m
./gradlew clean build
```

### Dependency Resolution Issues
```bash
# Clear Gradle cache
./gradlew clean build --refresh-dependencies
```

### Port Already in Use
```bash
./gradlew bootRun --args='--server.port=8081'
```

## Gradle Documentation

- **Official Gradle Guide**: https://docs.gradle.org/
- **Spring Boot with Gradle**: https://spring.io/guides/gs/gradle/
- **Gradle Wrapper**: https://docs.gradle.org/current/userguide/gradle_wrapper.html

## Migration Notes

- All Maven dependencies are converted to Gradle equivalents
- Build output is in `build/` instead of `target/`
- JAR files are in `build/libs/` instead of `target/`
- Test results are in `build/test-results/` instead of `target/surefire-reports/`

## Next Steps

1. Delete the old `target/` directory if it exists
2. Run `./gradlew clean build` to verify setup
3. Update CI/CD pipelines to use `./gradlew` instead of `mvn`
4. Update IDE configurations if needed

Happy building with Gradle!
