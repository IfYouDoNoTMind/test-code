import com.microsoft.playwright.*;
import com.microsoft.playwright.options.AriaRole;

public class LoginTest extends BaseTest {

    public static void main(String[] args) {
        LoginTest test = new LoginTest();

        System.out.println("🚀 Запуск тестов Evernote");
        System.out.println("=========================\n");

        // Запускаем оба теста
        test.testUnsuccessfulLogin();
        test.testSuccessfulLogin();

        System.out.println("\n✅ Все тесты завершены!");
    }

    // ========== ТЕСТ 1: Неуспешный логин ==========
    public void testUnsuccessfulLogin() {
        System.out.println("🧪 ТЕСТ 1: Неуспешный логин (неверные данные)");
        System.out.println("-----------------------------------------------");

        try {
            setUp();

            // 1. Открываем сайт
            page.navigate(Config.BASE_URL);
            System.out.println("✓ Открыли сайт");

            // 2. Принимаем куки (если есть)
            acceptCookies();

            // 3. Нажимаем "Log in"
            page.getByRole(AriaRole.LINK,
                    new Page.GetByRoleOptions().setName("Log in")).click();
            System.out.println("✓ Нажали Log in");

            // 4. Вводим неверный email
            page.getByPlaceholder("Email address or Username")
                    .fill(Config.INVALID_EMAIL);
            System.out.println("✓ Ввели неверный email");

            // 5. Нажимаем Continue
            page.getByRole(AriaRole.BUTTON,
                    new Page.GetByRoleOptions().setName("Continue")).click();

            // 6. Вводим неверный пароль
            page.waitForSelector("[placeholder='Password']");
            page.locator("[placeholder='Password']").fill(Config.INVALID_PASSWORD);
            System.out.println("✓ Ввели неверный пароль");

            // 7. Нажимаем Continue
            page.getByRole(AriaRole.BUTTON,
                    new Page.GetByRoleOptions().setName("Continue")).click();

            // 8. Ждем и проверяем ошибку
            page.waitForTimeout(3000);

            Locator error = page.getByText("Please verify your credentials");
            if (error.isVisible()) {
                System.out.println("✅ ТЕСТ ПРОЙДЕН: Появилась ошибка логина");
                System.out.println("   Ошибка: " + error.textContent());
            } else {
                System.out.println("❌ ТЕСТ НЕ ПРОЙДЕН: Ошибка не появилась");
            }

            // Оставляем браузер открытым для просмотра
            System.out.println("\n⚠️  Браузер останется открытым 10 секунд...");
            page.waitForTimeout(10000);

        } catch (Exception e) {
            System.out.println("❌ ОШИБКА: " + e.getMessage());
            e.printStackTrace();
        } finally {
            tearDown();
        }

        System.out.println("-----------------------------------------------\n");
    }

    // ========== ТЕСТ 2: Успешный логин ==========
    public void testSuccessfulLogin() {
        System.out.println("🧪 ТЕСТ 2: Успешный логин (верные данные)");
        System.out.println("-----------------------------------------------");

        // Проверяем есть ли данные для входа
        if (Config.VALID_EMAIL == null || Config.VALID_PASSWORD == null) {
            System.out.println("⚠️  Пропускаем тест: нет данных для входа");
            System.out.println("   Установите переменные окружения:");
            System.out.println("   EVERNOTE_EMAIL и EVERNOTE_PASSWORD");
            return;
        }

        try {
            setUp();

            // 1. Открываем сайт
            page.navigate(Config.BASE_URL);
            System.out.println("✓ Открыли сайт");

            // 2. Принимаем куки
            acceptCookies();

            // 3. Нажимаем "Log in"
            page.getByRole(AriaRole.LINK,
                    new Page.GetByRoleOptions().setName("Log in")).click();
            System.out.println("✓ Нажали Log in");

            // 4. Вводим верный email
            page.getByPlaceholder("Email address or Username")
                    .fill(Config.VALID_EMAIL);
            System.out.println("✓ Ввели email");

            // 5. Нажимаем Continue
            page.getByRole(AriaRole.BUTTON,
                    new Page.GetByRoleOptions().setName("Continue")).click();

            // 6. Вводим верный пароль
            page.waitForSelector("[placeholder='Password']");
            page.locator("[placeholder='Password']").fill(Config.VALID_PASSWORD);
            System.out.println("✓ Ввели пароль");

            // 7. Нажимаем Continue
            page.getByRole(AriaRole.BUTTON,
                    new Page.GetByRoleOptions().setName("Continue")).click();

            // 8. Ждем успешного входа (редирект)
            page.waitForURL("**/Home.action**",
                    new Page.WaitForURLOptions().setTimeout(15000));

            if (page.url().contains("Home.action")) {
                System.out.println("✅ ТЕСТ ПРОЙДЕН: Успешный вход!");
                System.out.println("   Текущий URL: " + page.url());
                System.out.println("   Заголовок: " + page.title());
            } else {
                System.out.println("❌ ТЕСТ НЕ ПРОЙДЕН: Не удалось войти");
            }

            // Ждем чтобы увидеть результат
            System.out.println("\n⚠️  Браузер останется открытым 10 секунд...");
            page.waitForTimeout(10000);

        } catch (Exception e) {
            System.out.println("❌ ОШИБКА: " + e.getMessage());
            e.printStackTrace();
        } finally {
            tearDown();
        }

        System.out.println("-----------------------------------------------\n");
    }

    // ========== ВСПОМОГАТЕЛЬНЫЕ МЕТОДЫ ==========

    private void acceptCookies() {
        try {
            // Пробуем разные кнопки принятия куки
            Locator acceptAll = page.getByRole(AriaRole.BUTTON,
                    new Page.GetByRoleOptions().setName("Accept all", true));

            if (acceptAll.count() > 0 && acceptAll.first().isVisible()) {
                acceptAll.first().click();
                System.out.println("✓ Приняли куки");
                page.waitForTimeout(500);
            }
        } catch (Exception e) {
            // Куки могут не появиться - это нормально
        }
    }
}