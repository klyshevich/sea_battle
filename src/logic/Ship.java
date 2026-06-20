package logic;

public class Ship {

    int size; // Размерность корабля (1-4)
    Cell[] shipCells; // Массив будет хранить расположение корабля

    /**
     * Получаем состояние корабля
     * @return возвращает true если мертв false если жив
     */
    public boolean isDead(){
        for(Cell cell : shipCells){
            if(cell.getOccupied()) return false;
        }

        return true;
    }
}
