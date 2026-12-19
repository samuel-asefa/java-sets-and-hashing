# Java sets and hashing

Small Java exercises on sets, hash tables, and string performance.

Compile with JDK 17 or newer and run any example by class name.

```sh
javac -d out *.java
java -cp out HashExperiment
```

Run from the repo root so `HashExperiment` can read `best-selling-books.csv`.
It counts collisions across 250 buckets and lists the books in the busiest bucket.
