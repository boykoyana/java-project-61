.PHONY: build install linter linter-fix

build:
	./gradlew build

install:
	./gradlew clean
	./gradlew installDist

linter:
	./gradlew spotlessCheck

linter-fix:
	./gradlew spotlessApply 

run-dist:
	./build/install/app/bin/app
