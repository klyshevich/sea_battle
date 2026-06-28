package logic;

import java.util.ArrayList;
import java.util.List;

/**
 * Класс Field описывает игровое поле
 */
public class Field {

    public static final int SIZE = 10; // Размер стороны квадратного поля (10 клеток).
    private final Cell[][] cells; // Двумерный массив клеток, представляющий всё поле.
    private final List<Ship> ships; // Список всех кораблей, размещённых на данном поле.

    /**
     * Приватный конструктор. Создаёт поле и сразу заполняет его пустыми клетками.
     */
    private Field() {
        this.cells = new Cell[SIZE][SIZE];
        this.ships = new ArrayList<>();
        fillEmptyField();
    }

    /**
     * Фабричный метод для создания нового, полностью пустого поля.
     * @return новый экземпляр Field, заполненный пустыми клетками.
     */
    public static Field createNewField() {
        return new Field();
    }

    /**
     * Заполняет всё поле пустыми клетками (состояние EMPTY, без привязки к кораблям).
     */
    private void fillEmptyField() {
        for (int x = 0; x < SIZE; x++) {
            for (int y = 0; y < SIZE; y++) {
                cells[x][y] = new Cell(x, y);
            }
        }
    }

    /**
     * Возвращает клетку по заданным координатам.
     *
     * @param x координата по горизонтали (0..9)
     * @param y координата по вертикали (0..9)
     * @return объект Cell, находящийся в указанной позиции
     * @throws IllegalArgumentException если координаты выходят за границы поля
     */
    public Cell getCell(int x, int y) {
        if (x < 0 || x >= SIZE || y < 0 || y >= SIZE) {
            throw new IllegalArgumentException("Координаты вне поля: (" + x + "," + y + ")");
        }
        return cells[x][y];
    }

    /**
     * Возвращает список всех кораблей, размещённых на поле.
     * Используется, например, для проверки окончания игры.
     *
     * @return список кораблей (может быть пустым, если ни один корабль ещё не размещён)
     */
    public List<Ship> getShips() {
        return ships;
    }

    /**
     * Проверяет, можно ли разместить корабль заданного размера и ориентации,
     * начиная с указанной клетки. Учитываются правила:
     * - корабль не выходит за границы поля;
     * - корабль не касается других кораблей (в том числе углами).
     *
     * @param x          начальная координата по горизонтали (0..9)
     * @param y          начальная координата по вертикали (0..9)
     * @param size       размер корабля (количество палуб, от 1 до 4)
     * @param horizontal true – горизонтальная ориентация (вправо), false – вертикальная (вниз)
     * @return true, если размещение допустимо; false в противном случае
     */
    public boolean canPlaceShip(int x, int y, int size, boolean horizontal) {
        // Проверка выхода за границы поля
        if (horizontal) {
            if (x + size > SIZE) return false;
        } else {
            if (y + size > SIZE) return false;
        }

        // Проверяем все клетки корабля и их окрестности (включая диагонали)
        for (int i = 0; i < size; i++) {
            int currentX = horizontal ? x + i : x;
            int currentY = horizontal ? y : y + i;

            for (int dx = -1; dx <= 1; dx++) {
                for (int dy = -1; dy <= 1; dy++) {
                    int checkX = currentX + dx;
                    int checkY = currentY + dy;
                    // Пропускаем клетки за границами поля
                    if (checkX < 0 || checkX >= SIZE || checkY < 0 || checkY >= SIZE) {
                        continue;
                    }
                    // Если какая-либо из соседних клеток (или сама) уже занята, размещение невозможно
                    if (cells[checkX][checkY].isOccupied()) {
                        return false;
                    }
                }
            }
        }
        return true;
    }

    /**
     * Размещает корабль на поле. Предварительно необходимо убедиться в допустимости размещения
     * с помощью метода {@link #canPlaceShip(int, int, int, boolean)}.
     * Корабль привязывается к соответствующим клеткам, клетки помечаются как занятые (SHIP).
     *
     * @param x          начальная координата по горизонтали (0..9)
     * @param y          начальная координата по вертикали (0..9)
     * @param size       размер корабля (количество палуб, от 1 до 4)
     * @param horizontal true – горизонтальная ориентация, false – вертикальная
     * @return созданный и размещённый объект Ship
     */
    public Ship placeShip(int x, int y, int size, boolean horizontal) {
        Ship ship = new Ship(size);
        ship.setOrientation(horizontal ? Orientation.HORIZONTAL : Orientation.VERTICAL);
        ship.setStartCoordinate(new Coordinate(x, y));

        Cell[] shipCells = new Cell[size];
        for (int i = 0; i < size; i++) {
            int currentX = horizontal ? x + i : x;
            int currentY = horizontal ? y : y + i;
            Cell cell = cells[currentX][currentY];
            cell.placeShip(ship); // устанавливает состояние SHIP и ссылку на корабль
            shipCells[i] = cell;
        }
        ship.setShipCells(shipCells);
        ships.add(ship);
        return ship;
    }

    /**
     * Производит выстрел по указанной клетке и возвращает результат.
     * Если клетка уже обстреляна, выбрасывается исключение.
     *
     * @param x координата цели по горизонтали (0..9)
     * @param y координата цели по вертикали (0..9)
     * @return результат выстрела:
     *         {@link ShotResult#MISS} – промах,
     *         {@link ShotResult#HIT}  – попадание (корабль ещё жив),
     *         {@link ShotResult#SUNK} – попадание, после которого корабль полностью уничтожен
     * @throws IllegalStateException если клетка ранее уже была обстреляна
     */
    public ShotResult processShot(int x, int y) {
        Cell target = getCell(x, y);
        if (target.isAlreadyShot()) {
            throw new IllegalStateException("Клетка (" + x + "," + y + ") уже была обстреляна.");
        }

        // Выполняем выстрел. Возвращает MISS или HIT.
        ShotResult baseResult = target.takeShot();

        if (baseResult == ShotResult.MISS) {
            return ShotResult.MISS;
        }

        // При попадании проверяем, уничтожен ли корабль целиком
        Ship hitShip = target.getShip();
        if (hitShip != null && hitShip.isDead()) {
            return ShotResult.SUNK;
        }

        return ShotResult.HIT;
    }

    /**
     * Проверяет, уничтожены ли все корабли на поле.
     *
     * @return true, если все корабли потоплены; false – если есть хотя бы один живой
     */
    public boolean allShipsSunk() {
        for (Ship ship : ships) {
            if (!ship.isDead()) {
                return false;
            }
        }
        return true;
    }
}