# Нарко Visuals 4.8.1

Это НЕ полные исходники мода, а изменения поверх narko-visuals-4.7.0.jar.

- src/    - новое меню (Columns) и новые настройки (Opts)
- tools/  - Patch.java, правки старых классов
- stub/   - заглушки для компиляции без Minecraft
- build.sh - сборка (JDK 21, ASM 9, zip, unzip):

    ASM_DIR=/путь/к/asm ./build.sh narko-visuals-4.7.0.jar
