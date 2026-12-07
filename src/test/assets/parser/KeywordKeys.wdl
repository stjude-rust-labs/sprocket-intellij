version 1.4

struct Config {
    String name

    meta {
        struct: "keywords are allowed as metadata keys"
    }
}

task keyword_keys {
    meta {
        import: "x"
        version: "1.0.0"
        input: {
            from: true,
            null: null,
            Int: 1,
            workflow: [{ task: "t" }],
        }
    }

    parameter_meta {
        command: "the command"
        output: "the output"
    }

    input {
        String name
    }

    command <<<
        echo ~{name}
    >>>

    runtime {
        container: "ubuntu:latest"
        env: 1
        if: true
    }

    requirements {
        container: "ubuntu:latest"
        from: 1
    }

    hints {
        env: 1
        validation: false
        after: "x"
    }

    output {
        String meta_version = task.meta.version
        String imported = task.meta.import
        Object o = object { from: 1, if: 2, true: 3, None: 4, Array: 5 }
        Int b = o.from
        Int c = o.if
        Int d = o.true
        Config cfg = Config { name: name }
        Int l = (1, 2).left
    }
}

workflow keyword_keys_workflow {
    meta {
        enum: "e"
        workflow: "w"
    }

    hints {
        enum: "j"
        call: {
            import: 1,
            if: true,
            enum: 2,
        }
    }
}
