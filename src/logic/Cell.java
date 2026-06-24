package logic;

/**
 * Класс Cell описывает такую сущность как клетка поля морского боя
 */
public class Cell {

    // Координаты ячейки x - по горизонтали, y - по вертикали
    private final int X;
    private final int Y;

    // true - ячейка занята, false - свободна
    private boolean isOccupied;

    // true если был выстрел по ячейке
    private boolean isHit;

    /**
     * По началу при инициализации ячейки заносим ее координаты
     *
     * @param x          - по горизонтали
     * @param y          - по вертикали
     * @param isOccupied - пустая или нет
     */
    public Cell(int x, int y, boolean isOccupied) {
        this.X = x;
        this.Y = y;
        this.isOccupied = isOccupied;
    }

    /**
     * Метод для получения ячейки
     *
     * @return Координаты ячейки в виде одномерного массива
     */
    public int[] getCell() {
        int[] cell = {this.X, this.Y};
        return cell;
    }

    /**
     * Метод меняет значение ячейки
     *
     * @param isOccupied - заполняет или освобождает ячейку
     */
    public void setOccupied(boolean isOccupied) {
        this.isOccupied = isOccupied;
    }

    /**
     * Получаем занятость ячейки
     *
     * @return true если занята false если свободная
     */
    public boolean isOccupied() {
        return this.isOccupied;
    }

    /**
     * Получаем прострел ячейки
     *
     * @return true если стреляли false если нет
     */
    public boolean isHit() {
        return isHit;
    }

    /**
     * Метод меняет значение ячейки
     *
     * @param hit - прострел ячейки
     */
    public void setHit(boolean hit) {
        this.isHit = hit;
    }

    /**
     * Метод получает номер столбца поля
     * @param c - координата по вертикали изначально для удобства задается в буквах от А до К
     * @return - возвращает номер столбца в двумерном массиве (морском поле)
     */
    public static int convertCharToNumber(char c) {
        String str = String.valueOf(c);
        String lowerStr = str.toLowerCase();

        char ch = lowerStr.charAt(0);
        switch (ch) {
            case 'а':
                return 0;
            case 'б':
                return 1;
            case 'в':
                return 2;
            case 'г':
                return 3;
            case 'д':
                return 4;
            case 'е':
                return 5;
            case 'ж':
                return 6;
            case 'з':
                return 7;
            case 'и':
                return 8;
            case 'к':
                return 9;
            default:
                return -1;
        }
    }

    /**
     * Получает букву для логирования
     * @param n - номер столбца
     * @return - возвращает букву для логирования
     */
    public static char convertNumberToChar(int n) {
        switch (n) {
            case 0:
                return 'А';
            case 1:
                return 'Б';
            case 2:
                return 'В';
            case 3:
                return 'Г';
            case 4:
                return 'Д';
            case 5:
                return 'Е';
            case 6:
                return 'Ж';
            case 7:
                return 'З';
            case 8:
                return 'И';
            case 9:
                return 'К';
            default:
                return 'Я';
        }
    }
}

