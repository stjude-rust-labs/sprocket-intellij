version 1.4

struct Income {
    Int amount
}

struct Person {
    Income? income
}

workflow unwrap {
    input {
        Int? x
        Int? y
        Boolean? flag
        Person person
        Array[Int?] values
    }

    Int a = x!
    Int b = select_first([x, y])!
    Int c = person.income!.amount
    Int d = values[0]!
    Int e = -x!
    Int f = x + y!
    Boolean g = !flag!
    Boolean h = x!=y
    Boolean i = x! == y
    Int j = x!!
    String k = "~{x!}"
}
