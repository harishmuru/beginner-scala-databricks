// Databricks notebook source
// MAGIC %md
// MAGIC # Beginner Scala Project: Employee Salary Analysis
// MAGIC
// MAGIC **Goal:** learn how to load a CSV into a Spark DataFrame, inspect employee
// MAGIC records, and answer salary questions with Scala in Databricks.
// MAGIC
// MAGIC ## Before you start
// MAGIC - Attach this notebook to a **classic Databricks cluster with Scala support**.
// MAGIC   Serverless compute does not run Scala notebooks.
// MAGIC - Upload `employees.csv` to a Unity Catalog volume. Set `dataPath` below to
// MAGIC   `/Volumes/<catalog>/<schema>/<volume>/employees.csv`, replacing the placeholders
// MAGIC   with the names shown in Catalog Explorer.
// MAGIC
// MAGIC This notebook uses the columns `emp_id`, `name`, `department`, `salary`, and
// MAGIC `experience`.
// MAGIC
// MAGIC ## What you will practice
// MAGIC - Reading a CSV file and inspecting its schema.
// MAGIC - Selecting, filtering, sorting, and grouping rows.
// MAGIC - Calculating salary summaries.
// MAGIC - Completing beginner exercises and checking your answers.

// COMMAND ----------

// MAGIC %md
// MAGIC ## 1. Load the employee data
// MAGIC
// MAGIC Line by line:
// MAGIC 1. `val dataPath = ...` creates an immutable Scala value holding the volume file path; replace the example names with yours.
// MAGIC 2. `val employees = spark.read` starts a Spark CSV-reading operation and stores its result as a DataFrame.
// MAGIC 3. `.option("header", "true")` tells Spark to use the first CSV row as column names.
// MAGIC 4. `.option("inferSchema", "true")` asks Spark to detect column types, such as numbers for salary and experience.
// MAGIC 5. `.csv(dataPath)` reads the CSV at the path and finishes creating the DataFrame.

// COMMAND ----------

val dataPath = "/Volumes/<catalog>/<schema>/<volume>/employees.csv"
val employees = spark.read
  .option("header", "true")
  .option("inferSchema", "true")
  .csv(dataPath)

// COMMAND ----------

// MAGIC %md
// MAGIC ## 2. Inspect the data
// MAGIC
// MAGIC Line by line:
// MAGIC 1. `employees.printSchema()` prints each column name and its detected Spark data type.
// MAGIC 2. `employees.show(truncate = false)` prints rows in the cell output without shortening long values.
// MAGIC 3. `display(employees)` renders the DataFrame as an interactive Databricks table.

// COMMAND ----------

employees.printSchema()
employees.show(truncate = false)
display(employees)

// COMMAND ----------

// MAGIC %md
// MAGIC ## 3. Select and sort employees
// MAGIC
// MAGIC This example shows employee names, departments, and salaries, ordered from highest
// MAGIC salary to lowest.
// MAGIC
// MAGIC Line by line:
// MAGIC 1. `employees.select(...)` keeps only the three named columns in the result.
// MAGIC 2. `.orderBy(desc("salary"))` sorts rows by salary in descending order; `desc` is imported in the next cell.
// MAGIC 3. `.show(truncate = false)` prints all values in the result.
// MAGIC
// MAGIC The import line makes Spark SQL helpers available by their short names:
// MAGIC `avg`, `count`, `max`, and `sum` calculate summaries; `col` refers to a
// MAGIC DataFrame column; `desc` sorts descending; and `when` builds a conditional value.

// COMMAND ----------

import org.apache.spark.sql.functions.{avg, col, count, desc, max, sum, when}

// COMMAND ----------

employees
  .select("name", "department", "salary")
  .orderBy(desc("salary"))
  .show(truncate = false)

// COMMAND ----------

// MAGIC %md
// MAGIC ## 4. Filter for higher salaries
// MAGIC
// MAGIC Keep employees whose salary is at least 65,000 and show the highest salary first.
// MAGIC
// MAGIC Line by line:
// MAGIC 1. `employees.filter(...)` keeps only rows that match the condition.
// MAGIC 2. `col("salary") >= 65000` refers to the salary column and checks the minimum amount.
// MAGIC 3. `.orderBy(desc("salary"))` puts the largest salaries first.
// MAGIC 4. `.show(truncate = false)` displays the matching employee rows.

// COMMAND ----------

employees
  .filter(col("salary") >= 65000)
  .orderBy(desc("salary"))
  .show(truncate = false)

// COMMAND ----------

// MAGIC %md
// MAGIC ## 5. Compare salaries by department
// MAGIC
// MAGIC Calculate the average salary, highest salary, and number of employees in each
// MAGIC department. The result is sorted by average salary, highest first.
// MAGIC
// MAGIC Line by line:
// MAGIC 1. `employees.groupBy("department")` creates one group for each department.
// MAGIC 2. `.agg(...)` calculates summary values for every group.
// MAGIC 3. `avg("salary").alias("average_salary")` calculates the average and names that result column.
// MAGIC 4. `max("salary").alias("highest_salary")` finds the highest salary in each group and names the column.
// MAGIC 5. `count("*").alias("employee_count")` counts rows in each group and names the column.
// MAGIC 6. `.orderBy(desc("average_salary"))` sorts departments by average salary, highest first.
// MAGIC 7. `.show(truncate = false)` prints the department summaries.

// COMMAND ----------

employees
  .groupBy("department")
  .agg(
    avg("salary").alias("average_salary"),
    max("salary").alias("highest_salary"),
    count("*").alias("employee_count")
  )
  .orderBy(desc("average_salary"))
  .show(truncate = false)

// COMMAND ----------

// MAGIC %md
// MAGIC ## Exercises
// MAGIC
// MAGIC Try each question before opening its answer in the next section.
// MAGIC
// MAGIC 1. How many employees are there, and what is the total salary spend?
// MAGIC 2. Show the names and salaries of IT employees, from highest to lowest salary.
// MAGIC 3. Find the average salary for each department.
// MAGIC 4. Add a `salary_band` column: use `"High"` for salaries of 70,000 or more, and `"Standard"` otherwise.
// MAGIC
// MAGIC ## Hints
// MAGIC - Use `count("*")` to count rows and `sum("salary")` to add salary values.
// MAGIC - Use `filter` to keep matching rows, `select` to choose columns, and `orderBy` to sort.
// MAGIC - Use `groupBy` and `avg` to calculate one average per department.
// MAGIC - Use `withColumn` and `when(...).otherwise(...)` to create a conditional column.

// COMMAND ----------

// MAGIC %md
// MAGIC ## Exercise answers
// MAGIC
// MAGIC ### Answer 1: Employee count and total salary
// MAGIC
// MAGIC Line by line:
// MAGIC 1. `employees.agg(...)` calculates summary values across the whole DataFrame.
// MAGIC 2. `count("*").alias("employee_count")` counts employees and labels the result.
// MAGIC 3. `sum("salary").alias("total_salary")` adds all salaries and labels the result.
// MAGIC 4. `.show()` prints the one-row summary.

// COMMAND ----------

employees
  .agg(
    count("*").alias("employee_count"),
    sum("salary").alias("total_salary")
  )
  .show()

// COMMAND ----------

// MAGIC %md
// MAGIC ### Answer 2: IT employees by salary
// MAGIC
// MAGIC Line by line:
// MAGIC 1. `employees.filter(...)` keeps only the rows matching the department condition.
// MAGIC 2. `col("department") === "IT"` checks whether a row belongs to IT; Scala uses `===` for Spark column equality.
// MAGIC 3. `.select("name", "salary")` keeps only employee names and salaries.
// MAGIC 4. `.orderBy(desc("salary"))` sorts salaries from highest to lowest.
// MAGIC 5. `.show(truncate = false)` displays the result.

// COMMAND ----------

employees
  .filter(col("department") === "IT")
  .select("name", "salary")
  .orderBy(desc("salary"))
  .show(truncate = false)

// COMMAND ----------

// MAGIC %md
// MAGIC ### Answer 3: Average salary by department
// MAGIC
// MAGIC Line by line:
// MAGIC 1. `employees.groupBy("department")` creates a group for each department.
// MAGIC 2. `.agg(...)` calculates the summary for each group.
// MAGIC 3. `avg("salary").alias("average_salary")` calculates and labels each department's average.
// MAGIC 4. `.orderBy("department")` puts department names in ascending order.
// MAGIC 5. `.show()` prints the averages.

// COMMAND ----------

employees
  .groupBy("department")
  .agg(avg("salary").alias("average_salary"))
  .orderBy("department")
  .show()

// COMMAND ----------

// MAGIC %md
// MAGIC ### Answer 4: Add a salary band
// MAGIC
// MAGIC Line by line:
// MAGIC 1. `employees.withColumn(...)` returns a DataFrame with a new or replaced column.
// MAGIC 2. `"salary_band"` is the name of the column to create.
// MAGIC 3. `when(col("salary") >= 70000, "High")` assigns `"High"` when salary is at least 70,000.
// MAGIC 4. `.otherwise("Standard")` assigns `"Standard"` when the condition is false.
// MAGIC 5. `.show(truncate = false)` displays each employee with the new band.

// COMMAND ----------

employees
  .withColumn(
    "salary_band",
    when(col("salary") >= 70000, "High").otherwise("Standard")
  )
  .show(truncate = false)

// COMMAND ----------

// MAGIC %md
// MAGIC ## Next steps
// MAGIC
// MAGIC Change the salary threshold, try filtering another department, or add another
// MAGIC summary such as the minimum salary. Re-run a cell after editing it to see the result.
