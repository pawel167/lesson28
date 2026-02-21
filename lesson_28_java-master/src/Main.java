import ru.zelmex.httpclient.task1.HttpClientTask1;
import ru.zelmex.httpclient.task2.HttpClientTask2;
import ru.zelmex.httpclient.task3.HttpClientTask3;
import ru.zelmex.httpclient.task4.HttpClientTask4;
import ru.zelmex.httpclient.task5.HttpClientTask5;
import ru.zelmex.httpclient.task6.HttpClientTask6;

import java.io.IOException;

public class Main {
    public static void main(String[] args) throws IOException, InterruptedException {

        System.out.println("Запуск HttpClientTask1:");
        HttpClientTask1.main();

        System.out.println("\nЗапуск HttpClientTask2:");
        HttpClientTask2.main();

        System.out.println("\nЗапуск HttpClientTask3:");
        HttpClientTask3.main();

        System.out.println("\nЗапуск HttpClientTask4:");
        HttpClientTask4.main();

        System.out.println("\nЗапуск HttpClientTask5:");
        HttpClientTask5.main();

        System.out.println("\nЗапуск HttpClientTask6:");
        HttpClientTask6.main();
    }
}