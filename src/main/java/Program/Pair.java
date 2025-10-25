package Program;

import java.util.Objects;

public class Pair {
    private int first;
    private int second;

    // Конструктор по умолчанию
    public Pair() {
        this.first = 0;
        this.second = 0;
    }

    // Конструктор с параметрами
    public Pair(int first, int second) {
        this.first = first;
        this.second = second;
    }

    // Геттеры и сеттеры
    public int getFirst() {
        return first;
    }

    public void setFirst(int first) {
        this.first = first;
    }

    public int getSecond() {
        return second;
    }

    public void setSecond(int second) {
        this.second = second;
    }

    // Метод для установки обоих значений сразу
    public void setValues(int first, int second) {
        this.first = first;
        this.second = second;
    }

    // Преобразование в строку для удобного вывода
    @Override
    public String toString() {
        return "(" + first + ", " + second + ")";
    }

    // Сравнение пар для проверки равенства
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Pair pair = (Pair) o;
        return first == pair.first && second == pair.second;
    }

    // Генерация хэш-кода для корректной работы с коллекциями
    @Override
    public int hashCode() {
        return Objects.hash(first, second);
    }

    // Дополнительные полезные методы
    public Pair copy() {
        return new Pair(this.first, this.second);
    }

    public void swap() {
        int temp = this.first;
        this.first = this.second;
        this.second = temp;
    }

    // Методы для арифметических операций (опционально)
    public Pair add(Pair other) {
        return new Pair(this.first + other.first, this.second + other.second);
    }

    public Pair subtract(Pair other) {
        return new Pair(this.first - other.first, this.second - other.second);
    }
}
