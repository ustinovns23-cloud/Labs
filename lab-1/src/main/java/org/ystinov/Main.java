package org.ystinov;

import java.util.EnumMap; // Коллекция (ключ → значение) (енум - тип данных, который содержит заранее заданный набор значений)
import java.util.List; // Список

public class Main {

    public static void main(String[] args) {

        CharacterService characterService = // Переменная сервиса обработки данных.
                new CharacterService(); // Экземпляр класса

        EnumMap<Status, List<String>> characters = // Переменная коллекции
                characterService.readCharacters("characters.csv");

        characterService.writeResult(
                "result.txt",
                characters // хранение ссылки на объект EnumMap
        );

        System.out.println("Результат записан в result.txt");
    }
}