package logic;

/**
 * Класс Player описывает игрока в морской бой
 */
public class Player {
    Field field;

    Ship fourDeck;
    Ship[] threeDeck = new Ship[2];
    Ship[] twoDeck = new Ship[3];
    Ship[] oneDeck = new Ship[4];

    // Инициализируем поле при создании игрока
    public Player(){
        this.field = Field.createNewField();
    }

    /**
     * Метод получает результат выстрела
     * @param x - координата цели по горизонтали
     * @param y - координата цели по вертикали
     * @param enemyField - ссылка на поле врага
     * @return - метод возвращает true если попал
     */
    public boolean shoot(int x, int y,Field enemyField){
        Cell[][] fieldCells = enemyField.getGameField();
        Cell target = fieldCells[x][y]; // Инициализируем цель в которую стреляют

        // По цели уже стреляли
        if(target.isHit()){
            System.out.println("Сюда стреляли.");
            return false;
        }

        // Отмечаем выстрел
        target.setHit(true);

        // Проверяем на наличие части корабля в ячейке
        if(target.isOccupied()){
            System.out.println("Попал");
            return true;
        } else {
            System.out.println("Мимо");
            return false;
        }
    }
}
