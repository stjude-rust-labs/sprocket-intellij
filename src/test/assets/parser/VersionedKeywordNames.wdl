# Keywords that were reserved after WDL 1.0 used as names. The parser accepts them in every
# version; the language server reports uses that the document's version reserves.

version 1.3

import "lib.wdl" as from alias validation as env

struct from {
    Int after
    String validation
}

struct validation {
    from env
}

struct version {
    Int enum
}

enum after { from, validation, env }

task from {
    input {
        Int from = 1
        env String env = "x"
        validation after
        Array[version] versions = []
    }

    command <<< >>>

    output {
        String version = "1.0.0"
        Int enum = 2
        Int validation = from + 1
        from result = from { after: 1, validation: "x" }
        version ver = version { enum: enum }
    }
}

workflow env {
    input {
        Int from
        Array[Int] after = [1, 2]
        String version = "unspecified"
    }

    call from as validation { input: from = from, env = "y" }
    call from as after_call after validation

    scatter (from in after) {
        Int doubled = from * 2
    }

    output {
        Int out = validation.validation
        String effective_version = select_first([version])
    }
}
