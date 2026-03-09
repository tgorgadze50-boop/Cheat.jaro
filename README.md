# TestCheat — Anti-Cheat Tester для Minecraft 1.16.5 (Fabric)

Mod для тестирования анти-чита на своём сервере.

---

## 📦 Как собрать

### Требования:
- Java 8 или 16
- Git (опционально)

### Шаги:
```bash
# 1. Скачать Gradle Wrapper
gradle wrapper --gradle-version 7.3

# 2. Собрать мод
./gradlew build

# 3. Готовый .jar будет в:
# build/libs/testcheat-1.0.0.jar
```

### Через IntelliJ IDEA:
1. File → Open → папка anticheat-tester
2. Подождать пока Gradle скачает зависимости
3. Gradle → build → jar

---

## 🎮 Установка

1. Установить [Fabric Loader 1.16.5](https://fabricmc.net/use/)
2. Скачать [Fabric API для 1.16.5](https://modrinth.com/mod/fabric-api)
3. Положить оба .jar в папку `mods/`
4. Запустить Minecraft

---

## ⚡ Команды (в игре)

Все команды начинаются с `/tc`

| Команда | Описание |
|---------|----------|
| `/tc help` | Список команд |
| `/tc status` | Статус всех читов |
| `/tc fly on\|off` | Полёт |
| `/tc fly speed <0.01-2.0>` | Скорость полёта |
| `/tc speed on\|off` | Ускорение движения |
| `/tc speed set <0.05-5.0>` | Значение скорости |
| `/tc killaura on\|off` | КиллАура (авто-атака) |
| `/tc killaura range <1-20>` | Дальность КА |
| `/tc nofall on\|off` | Нет урона от падения |
| `/tc noclip on\|off` | Проход сквозь блоки |
| `/tc reach on\|off` | Увеличенная дальность |
| `/tc reach set <3-20>` | Значение дальности |
| `/tc fastplace on\|off` | Быстрое размещение блоков |
| `/tc autoeat on\|off` | Автоеда |

---

## ✅ Что тестируется

- **Fly** — проверяет детект полёта (NoFly/AntiFly)
- **Speed** — проверяет SpeedHack детект
- **KillAura** — проверяет Combat детект
- **NoFall** — проверяет NoFall детект
- **NoClip** — проверяет PhaseHack детект  
- **Reach** — проверяет Reach детект (> 3.0 блоков)
- **FastPlace** — проверяет Scaffold/FastPlace детект

---

> ⚠️ Используй **только на своём сервере**! Этот мод создан исключительно для тестирования.
