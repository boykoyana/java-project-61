.PHONY: build install

build:
	./gradlew build

install:
	./gradlew clean
	./gradlew installDist

linter:
	./gradlew spotlessCheck
	./gradlew spotlessApply 

run-dist:
	./build/install/app/bin/app
