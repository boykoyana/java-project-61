# Игры разума (Java)

[![hexlet-check](https://github.com/boykoyana/java-project-61/actions/workflows/hexlet-check.yml/badge.svg)](https://github.com/boykoyana/java-project-61/actions)

Проект №1 – итоговая работа после Модуля №1 по программе «Java-разработчик».  
Название и описание проекта: «Игры разума» — набор из пяти консольных игр, построенных по принципу популярных мобильных приложений для прокачки мозга. Каждая игра задает вопросы, на которые нужно дать правильные ответы. После трех правильных ответов - игра пройдена. Неправильные ответы завершают игру и предлагают пройти ее заново. 
Игры:
1.	Even - определение четного числа.
2.	Calc - калькулятор. Арифметические выражения, которые необходимо вычислить.
3.	GCD - определение наибольшего общего делителя.
4.	Progression - прогрессия. Поиск пропущенных чисел в последовательности из 10 чисел.
5.	Prime - определение простого числа. 

## Start
Запуск проекта осуществляется командой 
```bash
make run-dist
```

## Стек

- Java

## Установка

```bash
# Клонирование репозитория:
git clone https://github.com/boykoyana/java-project-61.git
cd java-project-61

# Создаем новый gradle-проект в новую папку App: 
gradle init

# Устанавливаем плагин в build.gradle.kts, чтобы получить отчёт о доступных новых версиях, выполняем команду:
cd app
./gradlew dependencyUpdates

# Команда для упаковки приложения в jar файл и получения исполняемого файл, который можно будет запустить в консоли:
./gradlew installDist

# Запусткаем исполняемый файл:
./build/install/app/bin/app 

#Cоздаём файл Makefile с командой run-dist, которая выполняет запуск исполняемого файла. Теперь для запуска достаточно выполнить команду:
make run-dist

# Подключаем в build.gradle.kts плагин com.diffplug.spotless. Делаем проверку стиля кодирования - spotlessCheck. Найденное исправляем - spotlessApply:
./gradlew spotlessCheck
./gradlew spotlessApply
```

## Использование

Записи запуска игр с помощью Asciinema: 
Even: https://asciinema.org/a/2JOZtEqtzqFU0fXk
Calc: https://asciinema.org/a/Fh7x9S5N90ohwWXI
GCD: https://asciinema.org/a/lbitczts16HF6XSZ
Progression:  https://asciinema.org/a/Eb1e0D7losgRqgK5
Prime: https://asciinema.org/a/RRuIoXTFa3SiGjbM
---