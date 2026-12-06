# LMS Project — Maintenance Guide

## Build
```
mvn clean install
```

## Test
```
mvn test
```

## Run
```
java -cp target/classes com.hitms.lms.Main
```

## Generate API docs
```
mvn javadoc:javadoc
```
Open `target/site/apidocs/index.html` in a browser.

## Notes for contributors
- All checked exceptions must extend `Exception` and carry a clear message.
- New `LibraryItem` subtypes must be registered in `LibraryItemFactory`.
- Every public class and method needs complete Javadoc (`@param`, `@return`, `@throws`).
- Run `mvn test` before every push; CI runs the same command on GitHub Actions.
- Requires JDK 17 or later and Maven 3.8+.
