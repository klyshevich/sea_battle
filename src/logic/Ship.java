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
        this.shipCells = new Cell[this.size];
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
        for(Cell cell : this.shipCells){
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
        for(Cell cell : this.shipCells){
            if(!cell.isHit()) return false; // корабль жив, пока есть не подбитая клетка
        }
        return true;
    }

    /**
    * Регистрирует попадание по указанной координате.
    * Секция корабля уничтожается (помечается как не занятая).
    * @return true, если координата действительно принадлежала кораблю.
    */
    public boolean markHit(int x, int y){
        for(Cell  cell : this.shipCells){
            int cellX = cell.getCell()[0];
            int cellY = cell.getCell()[1];

            if(cellX == x && cellY == y){
                cell.setHit(true);
                return true;
            }
        }
        return  false; // клетка не принадлежит этому кораблю
    }


    /**
     * Геттер на размерность корабля
     * @return возвращает размер size объекта класса Ship
     */
    public int getSize(){return this.size;}

    /**
     * Геттер на клетки корабля
     * @return возвращает массив shipCells объекта класса Ship - клетки, на которых расположен корабль
     */
    public Cell[] getShipCells(){return this.shipCells;}

    /**
     * Проверяет, подбита ли уже указанная клетка корабля.
     * @return true, если клетка принадлежит кораблю и подбита
     */
    public boolean isCellHit(int x, int y){
        for(Cell cell : this.shipCells){
            int cellX = cell.getCell()[0];
            int cellY = cell.getCell()[1];
            if(cellX == x && cellY == y){
                return cell.isHit();
            }
        }

        return false;
    }
}
