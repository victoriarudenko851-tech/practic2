# Часть 9: Результаты экспериментов в jshell

## 9.1: Sealed-классы

```
jshell> sealed interface Shape permits Circle, Square {}
|  created interface Shape

jshell> record Circle(double r) implements Shape {}
|  created record Circle

jshell> record Square(double side) implements Shape {}
|  created record Square

jshell> Shape s = new Circle(5)
s ==> Circle[r=5.0]

jshell> s instanceof Circle c ? "Круг r=" + c.r() : "Не круг"
$5 ==> "Круг r=5.0"
```

**Вопрос:** что будет при попытке создать `record Triangle(double a) implements Shape {}`?

**Ответ:** компилятор выдаст ошибку — `Triangle` не указан в `permits`. Sealed-интерфейс разрешает реализацию только тем типам, которые явно перечислены после `permits`. Чтобы добавить `Triangle`, нужно переписать объявление интерфейса: `sealed interface Shape permits Circle, Square, Triangle {}`.

---

## 9.2: Цепочка лямбд

```
jshell> import java.util.function.*

jshell> Function<String, String> trim = String::trim
jshell> Function<String, String> upper = String::toUpperCase
jshell> Function<String, String> exclaim = s -> s + "!"

jshell> var pipeline1 = trim.andThen(upper).andThen(exclaim)
jshell> var pipeline2 = exclaim.compose(upper).compose(trim)

jshell> pipeline1.apply("  hello world  ")
$7 ==> "HELLO WORLD!"

jshell> pipeline2.apply("  hello world  ")
$8 ==> "HELLO WORLD!"
```

**Вопрос:** одинаковый ли результат у `andThen()` и `compose()`?

**Ответ:** в данном примере — да, результат совпадает. `andThen` выстраивает цепочку слева направо: `trim → upper → exclaim`. `compose` читается справа налево, но в pipeline2 порядок вызовов такой же: сначала `trim`, потом `upper`, потом `exclaim`.

Разница проявится, если переставить функции в одной из цепочек. Например, если в `andThen` сначала добавить `exclaim`, а потом `upper`, то восклицательный знак окажется перед `toUpperCase` и не изменится. А если бы exclaim добавлял кириллическую букву — `upper` перевёл бы её в верхний регистр. Порядок применения функций влияет на итог, когда операции не коммутативны.

---

## 9.3: EnumSet vs HashSet

```
jshell> enum Color { RED, GREEN, BLUE, YELLOW, CYAN, MAGENTA, WHITE, BLACK }

jshell> var enumSet = java.util.EnumSet.of(Color.RED, Color.GREEN, Color.BLUE)
enumSet ==> [RED, GREEN, BLUE]

jshell> var hashSet = new java.util.HashSet<>(java.util.Set.of(Color.RED, Color.GREEN, Color.BLUE))
hashSet ==> [RED, BLUE, GREEN]

jshell> enumSet.contains(Color.RED)
$4 ==> true

jshell> hashSet.contains(Color.RED)
$5 ==> true

jshell> enumSet.getClass().getSimpleName()
$6 ==> "RegularEnumSet"

jshell> hashSet.getClass().getSimpleName()
$7 ==> "HashSet"
```

**Вопрос:** почему внутренний класс называется `RegularEnumSet`? Что будет, если констант > 64?

**Ответ:** `RegularEnumSet` хранит множество в одном значении типа `long` — 64 бита, по одному биту на каждую константу перечисления. Это даёт O(1) для `add`, `contains`, `remove` и занимает минимум памяти. Когда перечисление содержит более 64 констант, JDK подставляет `JumboEnumSet`, который использует массив `long[]` для хранения битовой маски. Всё работает аналогично, но с чуть большими накладными расходами из-за индексации по массиву.
