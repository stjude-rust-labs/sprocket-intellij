version 1.4

workflow foo {
    input {
        String foo
        Int count = 1
        validation {
            foo == "foo": "foo has the wrong value!",
            count > 0: "count must be positive",
        }
    }

    output {
        String result = foo
        validation {
            result != "": "result must not be empty"
        }
    }
}

task bar {
    input {
        env String token
        Int x
        validation {
            x > 0: 'x must be positive',
            task.cpu >= 1: <<<invalid cpu count: ~{task.cpu}>>>
        }
        String after_validation
    }

    command <<<
        echo ~{x}
    >>>

    output {
        Int y = x
        validation {}
    }
}
