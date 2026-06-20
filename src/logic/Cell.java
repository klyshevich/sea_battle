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

    /**
     * По началу при инициализации ячейки заносим ее координаты
     * @param x - по горизонтали
     * @param y - по вертикали
     * @param isOccupied - пустая или нет
     */
    public Cell(int x, int y, boolean isOccupied){
        this.X = x;
        this.Y = y;
        this.isOccupied = isOccupied;
    }

    /**
     * Метод для получения ячейки
     * @return Координаты ячейки в виде одномерного массива
     */
    public int[] getCell(){
        int[] cell = {this.X,this.Y};
        return cell;
    }

    /**
     * Метод меняет значение ячейки
     * @param isOccupied - заполняет или освобождает ячейку
     */
    public void setOccupied(boolean isOccupied) {
        this.isOccupied = isOccupied;
    }

    /**
     * Получаем занятость ячейки
     * @return true если занята false если свободная
     */
    public boolean getOccupied(){return this.isOccupied;}
}
