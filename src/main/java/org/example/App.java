package org.example;

import java.io.File;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.IOException;

public class App {
    public static void main(String[] args) {
        System.out.println("Hello World!");

        // Создаём объект для сбора логов
        StringBuilder log = new StringBuilder();
        log.append("Структура папки Games\n");

        // В папке Games создаём несколько директорий: src, res, savegames, temp
        File dir = new File("/Users/ekaterina/Games/src");
        File dir1 = new File("/Users/ekaterina/Games/res");
        File dir2 = new File("/Users/ekaterina/Games/savegames");
        File dir3 = new File("/Users/ekaterina/Games/temp");

        // создаём
        if (dir.mkdir()) {
            System.out.println("Каталог создан");
            log.append("Создана папка: src\n");
        }
        if (dir1.mkdir()) {
            System.out.println("Каталог создан");
            log.append("Создана папка: res\n");
        }
        if (dir2.mkdir()) {
            System.out.println("Каталог создан");
            log.append("Создана папка: savegames\n");
        }
        if (dir3.mkdir()) {
            System.out.println("Каталог создан");
            log.append("Создана папка: temp\n");
        }

        // В каталоге src создаём две директории: main, test
        File dir4 = new File("/Users/ekaterina/Games/src/main");
        File dir5 = new File("/Users/ekaterina/Games/src/test");

        // создаём main, test
        if (dir4.mkdir()) {
            System.out.println("Каталог создан");
            log.append("Создана папка: src/main\n");
        }
        if (dir5.mkdir()) {
            System.out.println("Каталог создан");
            log.append("Создана папка: src/test\n");
        }

        // В подкаталоге main создаём два файла: Main.java, Utils.java

        // определяем объект для файла
        File myFile = new File("/Users/ekaterina/Games/src/main/Main.java");
        // создадим новый файл
        try {
            if (myFile.createNewFile()) {
                System.out.println("Файл был создан");
                log.append("Создан файл: src/main/Main.java\n");
            }
        } catch (IOException ex) {
            System.out.println(ex.getMessage());
            log.append("Ошибка создания файла Main.java: ").append(ex.getMessage()).append("\n");
        }

        // определяем объект для файла
        File myFile1 = new File("/Users/ekaterina/Games/src/main/Utils.java");
        // создадим новый файл
        try {
            if (myFile1.createNewFile()) {
                System.out.println("Файл был создан");
                log.append("Создан файл: src/main/Utils.java\n");
            }
        } catch (IOException ex) {
            System.out.println(ex.getMessage());
            log.append("Ошибка создания файла Utils.java: ").append(ex.getMessage()).append("\n");
        }

        // В каталог res создаём три директории: drawables, vectors, icons
        File dir6 = new File("/Users/ekaterina/Games/res/drawables");
        File dir7 = new File("/Users/ekaterina/Games/res/vectors");
        File dir8 = new File("/Users/ekaterina/Games/res/icons");

        // создаём drawables, vectors, icons
        if (dir6.mkdir()) {
            System.out.println("Каталог создан");
            log.append("Создана папка: res/drawables\n");
        }
        if (dir7.mkdir()) {
            System.out.println("Каталог создан");
            log.append("Создана папка: res/vectors\n");
        }
        if (dir8.mkdir()) {
            System.out.println("Каталог создан");
            log.append("Создана папка: res/icons\n");
        }

        // В директории temp создаём файл temp.txt

        // определяем объект для файла
        File myFile2 = new File("/Users/ekaterina/Games/temp/temp.txt");
        // создадим новый файл
        try {
            if (myFile2.createNewFile()) {
                System.out.println("Файл был создан");
                log.append("Создан файл: temp/temp.txt\n");
            }
        } catch (IOException ex) {
            System.out.println(ex.getMessage());
            log.append("Ошибка создания файла temp.txt: ").append(ex.getMessage()).append("\n");
        }

        String text = "Hello world!";
        // откроем байтовый поток записи в файл
        try (FileOutputStream fos = new FileOutputStream("/Users/ekaterina/Games/temp/temp.txt")) {
            // перевод строки в массив байтов
            byte[] bytes = text.getBytes();
            // запись байтов в файл
            fos.write(bytes, 0, bytes.length);
        } catch (IOException ex) {
            System.out.println(ex.getMessage());
        }

        // Завершаем
        log.append("Все файлы и папки созданы успешно!\n");

        // Файл temp.txt будет использован для записиси в него информации
        try {
            // Создаём FileWriter
            FileWriter writer = new FileWriter(myFile2);

            // Берём весь текст из log и записываем в файл
            writer.write(log.toString());

            // Обязательно закрываем файл
            writer.close();

            System.out.println("Лог записан в файл temp.txt");
        } catch (IOException ex) {
            System.out.println("Ошибка записи лога: " + ex.getMessage());
        }

    }
}
