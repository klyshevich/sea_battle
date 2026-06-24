package logic;

/**
 * Класс Ship описывает корабль
 */
public class Ship {

    int size; // Размерность корабля (1-4)
    Cell[] shipCells; // Массив будет хранить расположение корабля

    /**
     * Создаем корабль заданной размерности без расположения
     * @param size - размерность
     */
    public Ship(int size){
        this.size = size;
        shipCells = new Cell[this.size];
    }

    /**
     * Располагаем корабль по координатам
     * @param cells - ячейки, в которых расположен корабль
     */
    public void setShipCells(Cell[] cells){ shipCells = cells;}

    /**
     * Метод проверяет, принадлежит ли клетка кораблю
     * @param x - координата по горизонтали
     * @param y - по вертикали
     * @return Возвращает true - принадлежит, и false - нет
     */
    public boolean containsCell(int x, int y){
        for(Cell cell : shipCells){
            int[] cellXY = cell.getCell();
            int cellX = cellXY[0];
            int cellY = cellXY[1];
            if(cellX == x && cellY == y) return true;
        }

        return false;
    }
    /**
     * Получаем состояние корабля
     * @return возвращает true если мертв false если жив
     */
    public boolean isDead(){
        for(Cell cell : shipCells){
            if(cell.isOccupied()) return false;
        }
        return true;
    }
}
