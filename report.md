# Лабораторная работа № 5. Шаблоны проектирования на готовом коде

**Выполнил:** Алисиевич Е.А., группа ГИ-41, вариант 1

## Найденные шаблоны

### Singleton

Классы: `Config`.

```java
private static Config instance;
private Config() { }
public static Config getInstance() {
    if (instance == null) {
        instance = new Config();
    }
    return instance;
}
```

Признак: конструктор закрытый, единственный экземпляр выдаёт статический метод `getInstance()`. Настройки отделения нужны в одном месте, второй объект с другим названием не должен появиться.

### Factory

Классы: `StationFactory`, `Station`, `StationType`.

```java
public static Station create(StationType type, String name) {
    switch (type) {
        case PASSENGER:
            return new Station(name, type, 4);
        case FREIGHT:
            return new Station(name, type, 8);
```

Признак: метод `create` по типу сам выбирает, какую станцию собрать, и прячет число путей. Вызывающий код передаёт тип и имя и не знает, сколько путей ставить пассажирской, грузовой и сортировочной станции.

### Observer

Классы: `StationRegistry`, `StationListener`.

```java
public void subscribe(StationListener listener) {
    listeners.add(listener);
}
public void add(Station station) {
    stations.add(station);
    for (StationListener listener : listeners) {
        listener.stationAdded(station);
    }
}
```

Признак: список подписчиков, метод `subscribe` и цикл оповещения. Издатель — `StationRegistry`, подписчик — любой `StationListener`. Реестр не знает, что подписчик сделает с новой станцией.

### Strategy

Классы: `TariffStrategy`, `StandardTariff`, `DiscountTariff`, `TariffCalculator`. После правки тот же шаблон стоит и в печати отчёта: `ReportFormat`, `TextFormat`, `CsvFormat`, `HtmlFormat`, `MarkdownFormat`, `ReportPrinter`.

```java
public interface TariffStrategy {
    double cost(int wagons);
}
public double calculate(int wagons) {
    return strategy.cost(wagons);
}
```

Признак: интерфейс с одним методом и несколько реализаций. `TariffCalculator` считает стоимость выбранным тарифом и не содержит формул внутри себя.

## Диаграммы

Диаграммы варианта, Singleton и Factory, лежат в `docs/diagrams.md`.

## Вывод

Цепочка `if` в `ReportPrinter` знала все форматы сразу: новый формат требовал править тот же метод, и легко было задеть уже работающую ветку. После замены на Strategy каждый формат живёт в своём классе, а `ReportPrinter` только берёт нужную реализацию из таблицы. Формат markdown добавлен новым классом и одной записью в таблице, классы `TextFormat`, `CsvFormat` и `HtmlFormat` не менялись. Старые тесты остались зелёными, потому что текст отчёта для `text`, `csv` и `html` тот же. Тесты здесь нужны как запись прежнего поведения: они показывают, что правка не сменила результат.
