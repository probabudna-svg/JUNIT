import static org.junit.jupiter.api.Assertions.*;
public class MainJUnit {
    public static void main(String[] args) {
        int a = 5, b = 5;
        assertTrue(a == b);
        assertFalse(a != b);

        String s1 ="Hello", s2 = "Hello";
        assertEquals(s2,s1);
        //assertNotEquals(s2,s1);

        String s3 = null;
        assertNull(s3);
        //assertNotNull(s3);

        fail("failed");

        System.out.println("the end");

//        System.out.println(MethodsForTest.concatWithSym(null, "money", '#');


    }
}
