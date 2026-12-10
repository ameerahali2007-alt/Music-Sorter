# Changelog

All notable changes to this project will be documented in this file.

The format is based on [Keep a Changelog](https://keepachangelog.com/en/1.1.0/),
and this project adheres to [Calendar Versioning](https://calver.org/) of
the following form: YYYY.0M.0D.


## [2026.10.24]

### Added
- Designed a music sorter component


## [2026.10.27]

### Added
- Created 4 files
  - The Music Sorter
  - Music Sorter Kernel
  - Standard

### Updated
- MusicPlaylistKernel:
  - Added length()
  - enqueueSong()
  - dequeueSong()


## [2026.10.28]

### Added
- Music Playlist Secondary file
- Added to the Secondary:
  - Flip
  - Front
  - Sort
  - replaceFront

### Updated
- Updated code inside Front, replaceFront, and Sort
- Adding the methods to the Standard

## Fixed
- Fixed the code in Secondary
- Renaming files (standard = MusicPlaylist)

## [2026.10.29]

## Added
- MusicPlaylist1:
  - enqueueSong
  - dequeueSong
  - length
  - clear
  - MusicPlaylist

- Created a Song object, stores title and artist.

- Created a new test file.


## [2026.11.12]
- Fixed a few bugs in the main that deault with view.
- Fixing bugs with the test and main.

## [2026.11.29]
- working on fixing teacher comments:

## [2026.12.03]
- Hate that I've been so busy lol
- Updated Song Test 1: I was trying to update it based on teacher comment (confused :<)

## [2026.12.04]
- Added: equal, toString, hashCode

## [2026.12.06]
- Updated: equal, toString, hashCode
- Added Tests: equal, toString, hashCode
- Updated all other tests.

## [2026.12.07]
- Updating the test for Secondary and playlist1 methods
- Updating Main2: Making "juggling more than one instance of an object" and combining them.

## [2026.12.08]
- Updating Song Test file 1
- Updating Song Test file 2
- Fixed Equal Method
- Fixing toString Testing
- Fixing replaceFrontTestMany()
- Fixing frontOfList()
- Updating Sort
- Adding Test for Sort
- Added Reflection to Direction
- Updating replaceFront() and frontOfList() to actually be the correct implementation

## [2026.12.09] The final day:
- Updating Sort and added test cases.
- Polishing standard method
- Polishing Kernel method
- Polishing Secondary method
- Polishing MusicPlaylist1 method
- Polishing Main1
- Polishing Main2
- Polishing SongTest1
- Polishing SongTest2

## [2026.01.07]

### Fixed

- Fixed broken links

### Removed

- Disabled AI features globally

## [2025.08.21]

### Removed

- Disabled an aspect of the coderunner extension

## [2024.12.30]

### Added

- Added table-based rubrics to all 6 parts of the project

### Updated

- Updated gitignore to exclude more files

### Fixed

- Fixed image markdown in the interfaces document

## [2024.08.07]

### Added

- Added `/bin` to `.gitignore`, so binaries are no longer committed
- Added the TODO tree extensions to `extensions.json`
- Added the `todo-tree.general.showActivityBarBadge` setting to `settings.json`
- Added the `todo-tree.tree.showCountsInTree` setting to `settings.json`
- Added the VSCode PDF extension to `extensions.json`
- Added `java.debug.settings.vmArgs` setting to enable assertions (i.e., `-ea`)
- Added information about making branches to all parts of the project
- Added information about how to update the CHANGELOG to every part of the
  project
- Added information about how to make a pull request to every part of the
  project

### Changed

- Updated `settings.json` to format document on save using `editor.formatOnSave`
  setting
- Updated `settings.json` to exclude certain files from markdown to PDF
  generation using `markdown-pdf.convertOnSaveExclude` setting
- Updated `settings.json` to use latest `java.cleanup.actions` setting
- Updated `settings.json` to automatically choose line endings using `files.eol`
  setting
- Updated `settings.json` to organize imports automatically on save using the
  `editor.codeActionsOnSave` and `source.organizeImports` settings
- Changed the component brainstorming assignment to ask a few clarifying
  questions
- Changed the component brainstorming example from `Point3D` to `NaturalNumber`
  to avoid the getter/setter trend
- Updated assignment feedback sections to include a link to a survey that
  I'll actually review
- Updated README to include step about using template repo
- Updated part 3 rubric to include a hierarchy diagram
- Updated part 6 rubric to account for overall polish

### Fixed

- Fixed issue where checkstyle paths would not work on MacOS

### Removed

- Removed `java.saveActions.organizeImports` setting from `settings.json`
- Removed references to `Point3D` completely

## [2024.01.07]

### Added

- Added a list of extensions to capture the ideal student experience
- Added PDFs to the `.gitignore`
- Added the OSU checkstyle config file
- Added the OSU formatter config file
- Added a `settings.json` file to customize the student experience
- Created a README at the root to explain how to use the template repo
- Created initial drafts of the six portfolio assessments
- Added READMEs to key folders like `test` and `lib` to explain their purpose

[unreleased]: https://github.com/jrg94/portfolio-project/compare/v2026.07.06...HEAD
[2026.07.06]: https://github.com/jrg94/portfolio-project/compare/v2026.01.07...v2026.07.06
[2026.01.07]: https://github.com/jrg94/portfolio-project/compare/v2025.08.21...v2026.01.07
[2025.08.21]: https://github.com/jrg94/portfolio-project/compare/v2024.12.30...v2025.08.21
[2024.12.30]: https://github.com/jrg94/portfolio-project/compare/v2024.08.07...v2024.12.30
[2024.08.07]: https://github.com/jrg94/portfolio-project/compare/v2024.01.07...v2024.08.07
[2024.01.07]: https://github.com/jrg94/portfolio-project/releases/tag/v2024.01.07
