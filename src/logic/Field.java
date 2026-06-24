package logic;
/**
 * Класс Field описывает такую сущность как поле морского боя
 */
public class Field {
    private final int ROW_COUNT = 10; // По горизонтали кол-во ячеек
    private final int COL_COUNT = 10; // По вертикали кол-во ячеек

    // Игровое поле - двумерный массив ячеек
    private Cell[][] cells = new Cell[ROW_COUNT][COL_COUNT];


    // Определяем private конструктор класса по умолчанию
    private Field(){}


    // Заполняет поле пустыми клетками
    public void fillEmptyFieldForGame(){
        for(int x = 0; x < ROW_COUNT;x++){
            for(int y = 0; y < COL_COUNT;y++){
                cells[x][y] = new Cell(x,y,false);
            }
        }
    }

    // Создаем поле для игры
    public static Field createNewField() {
        Field field = new Field();
        field.fillEmptyFieldForGame();
        return field;
    }

    /**
     * Получаем игровое поле
     * @return возвращает игровое поле
     */
    public Cell[][] getGameField(){
        return this.cells;
    }

}
