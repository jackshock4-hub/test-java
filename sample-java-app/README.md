# sample-java-app

A small, clean Java 17 / Maven project (shopping cart) with JUnit 5 tests, JaCoCo coverage and a GitHub Actions build. Intended as a baseline test repository.

```bash
mvn verify                                  # build, test, coverage report in target/site/jacoco
mvn -q exec:java -Dexec.mainClass=com.example.shop.App   # run the demo (needs exec plugin)
```
