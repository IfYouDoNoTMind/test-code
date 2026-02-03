public class Config {
    // URL
    public static final String BASE_URL = "https://www.evernote.com";

    // Неверные данные для теста 1
    public static final String INVALID_EMAIL = "wrong@test.com";
    public static final String INVALID_PASSWORD = "WrongPass123";

    // Верные данные для теста 2 - из переменных окружения
    public static final String VALID_EMAIL = System.getenv("EVERNOTE_EMAIL");
    public static final String VALID_PASSWORD = System.getenv("EVERNOTE_PASSWORD");

    // Настройки браузера
    public static final boolean HEADLESS = false; // false = видим браузер
    public static final int TIMEOUT = 30000; // 30 секунд
    public static final int SLOW_MO = 200; // Замедление для наглядности
}