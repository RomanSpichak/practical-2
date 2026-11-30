# `TO DO`
* Динамічний Pattern
* Валідація application.properties
* Типи від до та їх множення
* try catch with resources - що таке
* Права - роздати щоб працювати під юзер на сервері (sudo su це тільки для тебе)
* Оновити jar у dev на instance папка opt

## `types`
- `byte` - 1 байт от -128 до 127
- `short` - 2 байт от -32'768 до 32'767
- `int` - 4 байт от -2'147'483'648 до 2'147'483'647
- `long` - 8 байт от -9'223'372'036'854'775'808 до -9'223'372'036'854'775'807
- `float` - 4 байт от -3.4028235E38f до 3.4028235E38f
- `double` - 8 байт от -1.7976931348623157E308 до 1.7976931348623157E308


## `application.properties`
1. [x] прибрати port
2. [x] прибрати number.type
3. [x] прибрати ці перевірки в тест класах

## `Table.java`
- динамічний `Pattern` для `String.format`
- валідація `min`, `max`, `incr` ( min != max, max != incr, якщо min && max positive incr not be negative ) 
- перевірити множення типів, щоб були у діапазоні від до макс * макс


## Валідація окремий клас
- isNumeric
1. [ ] min
2. [ ] max
3. [ ] incr
- isValidTypeValue
1. [ ] byte
2. [ ] short
3. [ ] int
4. [ ] long
5. [ ] float
6. [ ] double

## Класи з приватним конструктором додати final
