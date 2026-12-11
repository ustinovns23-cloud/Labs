package org.ystinov;

import java.io.BufferedReader; // Класс для буферизированного чтения текста.
import java.io.BufferedWriter;  // Класс для буферизированной записи текста.
// Buff - позволяет читать текст построчно
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException; // Исключение для ошибок ввода-вывода.
import java.util.ArrayList;
import java.util.EnumMap; // Коллекция, ключами которой являются значения перечисления.
import java.util.List;

public class CharacterService {

    public EnumMap<Status, List<String>> readCharacters(String fileName) {
        EnumMap<Status, List<String>> characters =
                createCharactersMap(); // вызов метода, который создаёт коллекцию и списки для всех статусов

        try (BufferedReader reader = new BufferedReader( // Открываем поток чтения
                new FileReader(fileName))) {

            reader.readLine();

            String line;

            while ((line = reader.readLine()) != null) {
                addCharacter(line, characters); // Передаёт считанную строку и общую коллекцию во вспомогательный метод, который разбирает данные персонажа и добавляет его имя в нужный список.
            }

        } catch (IOException e) {
            System.err.println(
                    "Ошибка при чтении файла: " + e.getMessage()
            );
            throw new RuntimeException(e); // исключение, это ошибка - объект. главное свойство - "непроверяемость".
        } // throw выбрасывает исключение

        return characters;
    } // try-with-resources — конструкция Java, которая автоматически закрывает ресурсы после выполнения блока try.

    public void writeResult(
            String fileName,
            EnumMap<Status, List<String>> characters) {

        try (BufferedWriter writer = new BufferedWriter(
                new FileWriter(fileName))) {

            for (Status status : Status.values()) { // .values - возвращение массива констант Status
                writer.write(status + " → ");

                List<String> names = characters.get(status);

                writer.write(String.join(", ", names));
                writer.newLine();
            }

        } catch (IOException e) {
            System.err.println(
                    "Ошибка при записи файла: " + e.getMessage()
            );
            throw new RuntimeException(e);
        }
    }

    private EnumMap<Status, List<String>> createCharactersMap() {
        EnumMap<Status, List<String>> characters =
                new EnumMap<>(Status.class); // Создание новой коллекции EnumMap.

        for (Status status : Status.values()) {
            characters.put(status, new ArrayList<>()); // .put добавляет пару «ключ — значение». new ArrayList<>() создаёт отдельный пустой список для каждого статуса.
        }

        return characters;
    }

    private void addCharacter(
            String line,
            EnumMap<Status, List<String>> characters) {

        String[] data = line.split(","); // .split разбивает строку по запятым и возвращает массив строк.

        String name = data[1];
        String statusText = data[2];

        Status status = getStatus(statusText); // getStatus() преобразует текстовое значение в одну из констант Status.

        characters.get(status).add(name); // добавление в группу
    }

    private Status getStatus(String statusText) {

        if ("Alive".equalsIgnoreCase(statusText)) { // сравнение строки, игнорируя регистр
            return Status.ALIVE;
        }

        if ("Dead".equalsIgnoreCase(statusText)) {
            return Status.DEAD;
        }

        return Status.UNKNOWN;
    }
}