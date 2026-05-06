package org.loginTests;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.apache.log4j.Logger;
import org.junit.After;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.concurrent.TimeUnit;

public class LoginTestAllStepsInOneClass {          // оголошуємо клас для тестування логіна, в якому будуть всі кроки для виконання тесту
    private WebDriver webDriver;                            //створення змінної для роботи з браузером, яка буде використовуватись в тесті
    private Logger logger = Logger.getLogger(getClass());   //створюємо новий обєкт - звертаємось до самого класу логгер, кажемо дай нам обєкт логера і він отримує імя класу в якому він знаходиться
                                                    // логер - це обєкт який дозволяє нам записувати інформацію про те що відбувається під час виконання тесту, він допомагає нам відслідковувати процес виконання тесту та знаходити помилки
                                                    // створюємо логгер (L)ogger.getLogger), (getClass()) -  привязуемо логер до цього тестового класу
    @Before                                         // наш Pre-condition
    public void setUp(){                            // цей метод буде виконуватись перед кожним тестом, він буде відповідати за підготовку до тесту, наприклад, відкриття браузера, навігацію до потрібного URL, налаштування тестових даних тощо
        WebDriverManager.chromedriver().setup();        // (скачує виконуваний файл - між джавою та браузером) використовуємо WebDriverManager для автоматичного завантаження та налаштування драйвера для браузера Chrome, це дозволяє нам не турбуватись про сумісність версій драйвера та браузера, а також спрощує процес налаштування тестового середовища
        webDriver = new ChromeDriver();                 // ми кажемо джаві що будемо працювати з Хромом цей рядок коду відкриває нове вікно браузера Chrome, яке ми будемо використовувати для виконання тесту
        webDriver.manage().window().maximize();        // ми хочему щоб віконце драйверу відкрилось на весь екран
        webDriver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS); // встановлюємо неявне очікування для драйвера, це означає що драйвер буде чекати до 5 секунд для знаходження елементів на сторінці перед тим як викинути помилку NoSuchElementException, це допомагає зробити тест більш стабільним та менш схильним до помилок через затримки в завантаженні сторінки або елементів
        logger.info("Browser was opened");            // виводимо меседж
    }
    @After                                          // наш Post condition
    public void tearDown(){                         // цей метод буде виконуватись після кожного тесту, він буде відповідати за очищення після тесту, наприклад, закриття браузера, видалення тестових даних тощо
        webDriver.quit();                                 // цей рядок коду закриває всі вікна браузера, які були відкриті драйвером, і завершує роботу драйвера, це допомагає звільнити ресурси та забезпечити чисте середовище для наступного тесту
        logger.info("Browser was closed");           // виводимо меседж
    }
    @Test                                           // це анотація яка вказує що наступний метод є тестовим методом, який буде виконуватись під час запуску тестів
    public void validLogin(){
        webDriver.get("https://argusdev.click/en/sign-in"); // відкриваємо вказаний URL в браузері, це буде наша стартова сторінка для тесту логіна
        logger.info("Site was opened");              // виводимо меседж

        WebElement inputUserName = webDriver.findElement(By.xpath("//input[@id='_r_1_']")); // знаходимо елемент на сторінці за допомогою XPath, цей елемент є полем для введення імені користувача, ми зберігаємо його в змінну inputUserName для подальшої взаємодії
        inputUserName.clear(); // очищаємо поле для введення імені користувача, це допомагає уникнути проблем з залишковими даними в полі, які можуть вплинути на результат тесту
        inputUserName.sendKeys("qa12vs@gmail.com"); // вводимо в поле імпуту валідний емейл
       logger.info("Username was entered in input Email");

       WebElement inputPassword = webDriver.findElement(By.xpath("//input[@id='_r_2_']"));
       inputPassword.clear();
       inputPassword.sendKeys("Vs0120vs!a");
       logger.info("Password was entered in input Password");

       webDriver.findElement(By.xpath("//button[text()='Log in']")).click();
       logger.info("Button Log In was clicked");

        Assert.assertTrue("User is Log In: if User see My notes title", isTitleMyNotesVisinle());// перевіряємо чи елемент з текстом "My notes" відображається на сторінці після логіна, це допомагає нам переконатися що логін був успішним і ми потрапили на сторінку профілю користувача
                //OR - webDriver.findElement(By.xpath("//h1[text()='My notes']")).isDisplayed());
    }

    private boolean isTitleMyNotesVisinle() {
        boolean state = webDriver.findElement(By.xpath("//h1[text()='My notes']")).isDisplayed();
        logger.info(" element visible " + state);
        return state;
    }
}
