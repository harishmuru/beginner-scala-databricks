# Beginner Scala Project for Databricks

A small starting point for learning Scala with Databricks. It includes a
Scala Hello World notebook source and sample employee data. The existing
`employees.scala` file is a guided Spark DataFrame exercise.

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

## Run Hello World in Databricks

1. Import `src/main/scala/HelloWorld.scala` into your Databricks workspace.
2. Attach the notebook to Scala-compatible compute.
3. Run the cell. It prints `Hello, Databricks!`.

## Use the sample data

`data/employees.csv` contains five sample employee records. To use it with
`employees.scala`, upload the CSV to a Unity Catalog volume and set the
notebook's `dataPath` to its `/Volumes/<catalog>/<schema>/<volume>/employees.csv`
path. Then run the notebook cells to practice reading, filtering, sorting, and
summarizing a Spark DataFrame.
