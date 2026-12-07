# Changelog

All notable changes to this project will be documented in this file.

The format is based on [Keep a Changelog](https://keepachangelog.com/en/1.1.0/),
and this project adheres to [Semantic Versioning](https://semver.org/spec/v2.0.0.html).

## [Unreleased]

### Added

* Added support for the new WDL 1.4 `validation` blocks to the parser ([#12](https://github.com/stjude-rust-labs/sprocket-intellij/pull/12)).
* Added support for WDL 1.4 binary integer literals (e.g. `0b1010`) to the lexer ([#13](https://github.com/stjude-rust-labs/sprocket-intellij/pull/13)).
* Added support for the WDL 1.4 unwrap operator (`x!`) to the parser ([#13](https://github.com/stjude-rust-labs/sprocket-intellij/pull/13)).
* Added support for `alias` clauses on symbolic module imports (e.g. `import openwdl/csvkit alias A as B`) ([#13](https://github.com/stjude-rust-labs/sprocket-intellij/pull/13)).

### Fixed

* The `after` keyword is now highlighted ([#13](https://github.com/stjude-rust-labs/sprocket-intellij/pull/13)).
* Hexadecimal integer literals no longer absorb a following `|` (e.g. `0x1||true`) ([#13](https://github.com/stjude-rust-labs/sprocket-intellij/pull/13)).
* Reserved keywords are now accepted as keys in `meta`, `parameter_meta`, `hints`, `runtime`, and `requirements` sections, metadata objects, and object literals, and as member names (e.g. `task.meta.import`). Such keys are no longer colored as keywords ([#13](https://github.com/stjude-rust-labs/sprocket-intellij/pull/13)).
* `after`, `env`, `from`, `validation`, and `version` can now be used as names in documents whose WDL version does not reserve them (e.g. `Int from = 1` in WDL 1.3 or `String version` in WDL 1.0) ([#13](https://github.com/stjude-rust-labs/sprocket-intellij/pull/13)).
* Wildcard and member imports (`import * from ...` and `import { ... } from ...`) no longer accept a trailing `as` clause, which the specification forbids ([#13](https://github.com/stjude-rust-labs/sprocket-intellij/pull/13)).

## [0.2.0] - 2026-07-09

### Added

* Native WDL lexer, parser, syntax highlighting, editor typing features, `sh` command-section injection, TODO indexing, and parser/lexer tests ([#2](https://github.com/stjude-rust-labs/sprocket-intellij/pull/2)).
* LSP server logs now appear in the IDE console ([#1](https://github.com/stjude-rust-labs/sprocket-intellij/pull/1)).
* Output levels expanded to Trace, Debug, Info, Warn, and Error ([#1](https://github.com/stjude-rust-labs/sprocket-intellij/pull/1)).

### Changed

* Sprocket settings are now project-scoped instead of application-wide ([#1](https://github.com/stjude-rust-labs/sprocket-intellij/pull/1)).
* Configuration changes apply to the running server immediately; the server only restarts when the binary path changes ([#1](https://github.com/stjude-rust-labs/sprocket-intellij/pull/1)).
* Raised the supported IDE build range to `262.*` ([#3](https://github.com/stjude-rust-labs/sprocket-intellij/pull/3)).

## [0.1.1] - 2026-02-03

### Fixed

- WDL file type now registered in `Settings > Editor > File Types`
- `Open Settings` action navigates directly to Sprocket settings
- Settings now persist correctly
- TextMate syntax highlighting loads immediately on startup
- Server restarts properly when settings change
- Server restart no longer crashes on failure

### Removed

- Unused `checkForUpdates` setting
- Unused `maxRetries` setting

## [0.1.0] - 2026-02-03

### Added

- WDL syntax highlighting via TextMate grammar
- LSP integration with Sprocket language server via LSP4IJ
- Automatic `sprocket` binary detection from PATH
- Manual binary path configuration in settings
- Code completion, hover, go-to-definition, find references
- Document formatting
- Configurable output level (quiet, information, verbose)
- Optional lint diagnostics

[Unreleased]: https://github.com/stjude-rust-labs/sprocket-intellij/compare/v0.2.0...HEAD
[0.2.0]: https://github.com/stjude-rust-labs/sprocket-intellij/compare/v0.1.1...v0.2.0
[0.1.1]: https://github.com/stjude-rust-labs/sprocket-intellij/compare/v0.1.0...v0.1.1
[0.1.0]: https://github.com/stjude-rust-labs/sprocket-intellij/releases/tag/v0.1.0
