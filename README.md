# Java sets and hashing

Small Java exercises on sets, hash tables, and string performance.

Compile with JDK 17 or newer and run any example by class name.

```sh
javac -d out *.java
java -cp out HashExperiment
```

Run from the repo root so `HashExperiment` can read `best-selling-books.csv`.
It counts collisions across 250 buckets and lists the books in the busiest bucket.

## Unique word lengths

`UniqueWordLength` stores each word once in `HashKeeper` and visits the stored
words with a for-each loop. Pass words on the command line or run it without
arguments to use the fruit example.

```sh
java -cp out UniqueWordLength cat dog cat tiger
```

This prints 3 unique words with a total length of 11. Word order depends on
the hash table's buckets.

## Set exercise tests

After compiling, run `java -cp out SetExercisesTest` to check how repeated
words affect the average and how repeated student IDs affect call order.
