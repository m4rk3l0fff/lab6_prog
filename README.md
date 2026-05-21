# Лабораторная работа 6

Клиент-серверное Java-приложение для управления коллекцией билетов через TCP.

## Требования

Java 17, Maven.

## Сборка

```bash
mvn clean package
```

## Запуск сервера

```bash
java -jar server/target/server.jar data/test_data.csv 5555
```

## Запуск клиента

```bash
java -jar client/target/client.jar localhost 5555
```

## Команды

help
info
show
insert
update
remove_key
clear
save
execute_script
exit
remove_lower
remove_any_by_event
remove_all_by_type
filter_starts_with_name
print_field_ascending_price
history

Команда save отправляет запрос на сервер и сохраняет коллекцию на сервере.

Команда exit завершает клиент.
