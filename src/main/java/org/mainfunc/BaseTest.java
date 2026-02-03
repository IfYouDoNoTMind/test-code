import com.microsoft.playwright.*;

public class BaseTest {
    protected Playwright playwright;
    protected Browser browser;
    protected Page page;

    // Настройка перед тестом
    protected void setUp() {
        playwright = Playwright.create();

        browser = playwright.chromium().launch(
                new BrowserType.LaunchOptions()
                        .setHeadless(Config.HEADLESS)
                        .setSlowMo(Config.SLOW_MO)
        );

        page = browser.newPage();
        page.setDefaultTimeout(Config.TIMEOUT);
    }

    // Закрытие после теста
    protected void tearDown() {
        if (page != null) page.close();
        if (browser != null) browser.close();
        if (playwright != null) playwright.close();
    }

    // Пауза для просмотра (отладка)
    protected void waitForUser() {
        System.out.println("\n⏸  Нажмите ENTER чтобы продолжить...");
        try {
            System.in.read();
        } catch (Exception e) {}
    }

    // Закрыть только если нажали Enter
    protected void tearDownOnUserCommand() {
        waitForUser();
        tearDown();
    }
}