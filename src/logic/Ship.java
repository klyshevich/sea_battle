package logic;

/**
 * Класс Ship описывает корабль
 */
public class Ship {

    private final int SIZE; // Размер корабля (количество палуб, от 1 до 4).
    private Cell[] shipCells; // Клетки, которые занимает корабль на поле.
    private Orientation orientation; // Ориентация корабля: горизонтальная (вправо) или вертикальная (вниз).
    private int startX; // Начальная координата по горизонтали (0..9).
    private int startY; // Начальная координата по вертикали (0..9).

    /**
     * Конструктор создаёт корабль заданного размера без привязки к клеткам.
     * Клетки, ориентация и начальные координаты устанавливаются позже через соответствующие методы.
     * @param size количество палуб (1..4)
     */
    public Ship(int size) {
        this.SIZE = size;
        this.shipCells = new Cell[size];
    }

    /**
     * Связывает корабль с массивом клеток, которые он занимает.
     * @param cells массив клеток длиной, равной размеру корабля
     */
    public void setShipCells(Cell[] cells) {
        this.shipCells = cells;
    }

    /**
     * Задаёт ориентацию корабля.
     * @param orientation HORIZONTAL или VERTICAL
     */
    public void setOrientation(Orientation orientation) {
        this.orientation = orientation;
    }

    /**
     * Задаёт начальную координату по горизонтали.
     * @param startX координата X (0..9)
     */
    public void setStartX(int startX) {
        this.startX = startX;
    }

    /**
     * Задаёт начальную координату по вертикали.
     * @param startY координата Y (0..9)
     */
    public void setStartY(int startY) {
        this.startY = startY;
    }

    /**
     * Возвращает размер корабля.
     * @return количество палуб
     */
    public int getSize() {
        return SIZE;
    }

    /**
     * Возвращает массив клеток, занятых кораблём.
     * @return массив объектов Cell
     */
    public Cell[] getShipCells() {
        return shipCells;
    }

    /**
     * Возвращает ориентацию корабля.
     * @return HORIZONTAL или VERTICAL
     */
    public Orientation getOrientation() {
        return orientation;
    }

    /**
     * Возвращает начальную координату по горизонтали.
     * @return startX
     */
    public int getStartX() {
        return startX;
    }

    /**
     * Возвращает начальную координату по вертикали.
     * @return startY
     */
    public int getStartY() {
        return startY;
    }

    /**
     * Проверяет, принадлежит ли указанная клетка (по координатам) данному кораблю.
     * @param x координата по горизонтали
     * @param y координата по вертикали
     * @return true, если клетка с такими координатами входит в состав корабля
     */
    public boolean containsCell(int x, int y) {
        for (Cell cell : shipCells) {
            if (cell.getX() == x && cell.getY() == y) {
                return true;
            }
        }
        return false;
    }

    /**
     * Проверяет, был ли выстрел по указанной клетке и попал ли он именно в палубу этого корабля.
     * Используется, чтобы понять, подбита ли конкретная часть корабля.
     * @param x координата по горизонтали
     * @param y координата по вертикали
     * @return true, если клетка принадлежит кораблю и в неё уже попали (HIT)
     */
    public boolean isCellHit(int x, int y) {
        for (Cell cell : shipCells) {
            if (cell.getX() == x && cell.getY() == y) {
                return cell.getState() == CellState.HIT;
            }
        }
        return false;
    }

    /**
     * Регистрирует попадание по палубе корабля с указанными координатами.
     * Помечает клетку как подбитую (HIT).
     * @param x координата выстрела по горизонтали
     * @param y координата выстрела по вертикали
     * @return true, если клетка действительно принадлежала кораблю и была отмечена;
     *         false – если координаты не относятся к этому кораблю
     */
    public boolean markHit(int x, int y) {
        for (Cell cell : shipCells) {
            if (cell.getX() == x && cell.getY() == y) {
                cell.takeShot();  // переводит состояние SHIP -> HIT
                return true;
            }
        }
        return false;
    }

    /**
     * Проверяет, уничтожен ли корабль полностью (все его клетки подбиты).
     * @return true, если все клетки корабля имеют состояние HIT; false – если есть хоть одна целая палуба
     */
    public boolean isDead() {
        for (Cell cell : shipCells) {
            if (cell.getState() != CellState.HIT) {
                return false;
            }
        }
        return true;
    }
}