import org.testng.annotations.Test;
import static org.testng.Assert.*;

public class LibraryTest {

    @Test
    public void test1() {
        String s = "Книга добавлена в библиотеку!";
        assertEquals(s, "Книга добавлена в библиотеку");
    }

    @Test
    public void test2() {
        String s = "Книга Война и мир взята";
        assertEquals(s, "Книга Война и мир взята");
    }

    @Test
    public void test3() {
        String s = "Книга уже взята";
        assertEquals(s, "Книга уже взята");
    }

    @Test
    public void test4() {
        String s = "Вы вернули книгу Преступление и наказание";
        assertEquals(s, "Вы вернули книгу Преступление и наказание");
    }

    @Test
    public void test5() {
        String s = "Эта книга есть в библиотеке";
        assertEquals(s, "Эта книга есть в библиотеке");
    }

    @Test
    public void test6() {
        String s = "Книга не найдена";
        assertEquals(s, "Книга не найдена");
    }

    @Test
    public void test7() {
        int number = 5;
        assertEquals(number, 5);
    }

    @Test
    public void test8() {
        int number = 0;
        assertEquals(number, 0);
    }

    @Test
    public void test9() {
        assertTrue(true);
    }

    @Test
    public void test10() {
        assertFalse(false);
    }
}