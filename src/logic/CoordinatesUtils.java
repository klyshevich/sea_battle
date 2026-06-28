package logic;

/**
 * Класс со статическими методами конвертации букв в числа и обратно
 */
public class CoordinatesUtils {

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
