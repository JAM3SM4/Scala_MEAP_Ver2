case class Employee(name: String, department: String)

def lookupByName(name: String): Option[Employee] =
  Map(
    "Joe"  -> Employee("Joe", "Engineering"),
    "Mary" -> Employee("Mary", "Accounting")
  ).get(name)

object filter {
  val dept: String =
    lookupByName("Joe").
    map(_.department).
    filter(_ != "Accounting").
    getOrElse("Default Dept")
}
