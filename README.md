# Beginner Scala Project for Databricks

A small starting point for learning Scala with Databricks. It includes a
Scala basics notebook, sample employee data, and a guided Spark DataFrame
exercise in `employees.scala`.

## Project structure

```text
.
├── data/
│   └── employees.csv
├── src/
│   └── main/
│       └── scala/
│           └── HelloWorld.scala
├── employees.scala
├── .gitignore
└── README.md
```

## Run the Scala basics notebook in Databricks

1. Import `src/main/scala/HelloWorld.scala` into your Databricks workspace.
2. Attach the notebook to Scala-compatible compute.
3. Run the cells in order. The examples cover printing, values and variables,
   basic types, `if`/`else`, `for` and `while` loops, functions, lists, and
   `match` expressions.

## Use the sample data

`data/employees.csv` contains five sample employee records. To use it with
`employees.scala`, upload the CSV to a Unity Catalog volume and set the
notebook's `dataPath` to its `/Volumes/<catalog>/<schema>/<volume>/employees.csv`
path. Then run the notebook cells to practice reading, filtering, sorting, and
summarizing a Spark DataFrame.
