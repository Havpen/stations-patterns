# Диаграммы классов

## Singleton

```mermaid
classDiagram
    class Config {
        -static Config instance
        -String divisionName
        -Config()
        +getInstance() Config
        +getDivisionName() String
    }
    note for Config "Одиночка: один экземпляр на всю программу"
```

## Factory

```mermaid
classDiagram
    class StationFactory {
        +create(type, name) Station
    }
    class Station {
        -String name
        -StationType type
        -int tracks
    }
    class StationType {
        <<enumeration>>
        PASSENGER
        FREIGHT
        SORTING
    }
    StationFactory --> Station : создаёт
    StationFactory --> StationType : выбирает число путей
    Station --> StationType
```
