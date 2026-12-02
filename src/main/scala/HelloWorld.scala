// Databricks notebook source
// Run each cell in order as a Scala notebook in Databricks.

// 1. Print a message
println("Hello, Databricks!")

// COMMAND ----------

// 2. Values and variables
// A val cannot be reassigned; a var can be changed.
val learnerName = "Alex"
val lessonsCompleted = 2
var practiceMinutes = 15
practiceMinutes = practiceMinutes + 10

println(s"$learnerName completed $lessonsCompleted lessons and practiced for $practiceMinutes minutes.")

// COMMAND ----------

// 3. Basic data types
val age: Int = 20
val temperature: Double = 22.5
val isLearningScala: Boolean = true
val favoriteLetter: Char = 'S'

println(s"Age: $age, temperature: $temperature, learning Scala: $isLearningScala, favorite letter: $favoriteLetter")

// COMMAND ----------

// 4. If / else
val score = 82
val result = if (score >= 70) "Passed" else "Keep practicing"
println(s"Score: $score - $result")

// COMMAND ----------

// 5. For loop
for (number <- 1 to 5) {
  println(s"Number: $number")
}

// COMMAND ----------

// 6. While loop
var countdown = 3
while (countdown > 0) {
  println(countdown)
  countdown = countdown - 1
}
println("Go!")

// COMMAND ----------

// 7. A reusable function
def greet(name: String): String = {
  s"Hello, $name!"
}

println(greet("Databricks learner"))

// COMMAND ----------

// 8. Lists and collection operations
val scores = List(80, 95, 67, 88)
val passingScores = scores.filter(score => score >= 70)
val doubledScores = scores.map(score => score * 2)

println(s"All scores: $scores")
println(s"Passing scores: $passingScores")
println(s"Doubled scores: $doubledScores")

// COMMAND ----------

// 9. Match expressions
val dayNumber = 2
val dayName = dayNumber match {
  case 1 => "Monday"
  case 2 => "Tuesday"
  case 3 => "Wednesday"
  case _ => "Another day"
}

println(s"Day $dayNumber is $dayName")
