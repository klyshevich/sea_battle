package logic;

/**
 * Класс Cell описывает такую сущность как клетка поля морского боя
 */
public class Cell {

    private final int X, Y; // Координаты ячейки X - по горизонтали, Y - по вертикали
    private CellState state;
    private Ship ship; // null, если клетка не содержит части корабля


    /**
     * Создаёт пустую клетку с заданными координатами.
     */
    public Cell(int x, int y) {
        this.X = x;
        this.Y = y;
        this.state = CellState.EMPTY;
        this.ship = null;
    }

    // Геттеры
    public int getX() { return this.X; }
    public int getY() { return this.Y; }
    public CellState getState() { return this.state; }
    public Ship getShip() { return this.ship; }

    /**
     * Проверяет, занята ли клетка частью корабля (независимо от попаданий).
     * @return true если в клетке часть корабля, иначе false
     */
    public boolean isOccupied() {
        return this.state == CellState.SHIP;
    }

    /**
     * Проверяет, был ли уже произведён выстрел по этой клетке.
     * @return true если в клетку стреляли, иначе false
     */
    public boolean isAlreadyShot() {
        return this.state == CellState.HIT || this.state == CellState.MISS;
    }

    /**
     * Размещает корабль в этой клетке. Должна быть пустой.
     * @param ship корабль, которому принадлежит данная клетка
     * @throws IllegalStateException если клетка уже занята
     */
    public void placeShip(Ship ship) {
        if (this.state != CellState.EMPTY) {
            throw new IllegalStateException("Нельзя разместить корабль: клетка (" + this.X
                    + "," + this.Y + ") уже занята.");
        }
        this.ship = ship;
        this.state = CellState.SHIP;
    }

    /**
     * Обрабатывает выстрел по данной клетке.
     * @return результат выстрела (MISS или HIT). Потопление определяется на уровне корабля.
     * @throws IllegalStateException если по клетке уже стреляли
     */
    public ShotResult takeShot() {
        if (isAlreadyShot()) {
            throw new IllegalStateException("Нельзя выстрелить повторно: клетка (" + this.X
                    + "," + this.Y + ") уже обстреляна.");
        }
        if (this.state == CellState.SHIP) {
            this.state = CellState.HIT;
            return ShotResult.HIT;
        } else { // state == EMPTY
            this.state = CellState.MISS;
            return ShotResult.MISS;
        }
    }

    @Override
    public String toString() {
        return "(" + this.X + "," + this.Y + ") " + this.state;
    }
}

