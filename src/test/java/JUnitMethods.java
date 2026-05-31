import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class JUnitMethods {

    @Test
    public void concatStringArray(){
//                       0      1   2       3      4   5
        String[] ar = {"hello","","money","happy"," ",null};

        String res = MethodsForTest.concatStringArray(ar,0,2);
        assertEquals("hellomoney",res);
        res = MethodsForTest.concatStringArray(ar,0,0);
        assertEquals("hellohello",res);
        res = MethodsForTest.concatStringArray(ar,1,2);
        assertEquals("money",res);
        res = MethodsForTest.concatStringArray(ar,3,4);
        assertEquals("happy ",res);
        res = MethodsForTest.concatStringArray(ar,4,3);
        assertEquals(" happy",res);

        res = MethodsForTest.concatStringArray(null,1,4);
        assertNull(res);
        res = MethodsForTest.concatStringArray(ar,0,6);
        assertNull(res);

        String[]ar1 ={};
        res = MethodsForTest.concatStringArray(ar1,1,4);
        assertNull(res);
        String[]ar2 ={"hi","hello","life"};
        res = MethodsForTest.concatStringArray(ar2,1,2);
        assertEquals("hellolife",res);
        String[]ar3 ={"hi","hello","life","\n"};
        res = MethodsForTest.concatStringArray(ar3,1,2);
        assertEquals("hellolife",res);
        res = MethodsForTest.concatStringArray(ar,-1,2);
        assertNull(res);
        res = MethodsForTest.concatStringArray(ar,1,5);
        assertNull(res);
        res = MethodsForTest.concatStringArray(ar,2,-2);
        assertNull(res);

    }
    @Test
    public void sumElementsArray(){
//                   0   1  2  3    4   5       6
        int[] ar = {-1, 9 ,0, 24, -56, 0,Integer.MAX_VALUE};
        //positive
        Integer res = MethodsForTest.sumElementsArray(ar,0,4);
        assertTrue(-57 == res);
        res = MethodsForTest.sumElementsArray(ar,0,3);
        assertTrue(23 == res);
        res = MethodsForTest.sumElementsArray(ar,1,3);
        assertTrue(33 == res);
        res = MethodsForTest.sumElementsArray(ar,2,5);
        assertTrue(0 == res);
        res = MethodsForTest.sumElementsArray(ar,3,1);
        assertTrue(33 == res);
        res = MethodsForTest.sumElementsArray(ar,1,1);
        assertTrue(18 == res);
        res = MethodsForTest.sumElementsArray(ar,4,4);
        assertTrue(-112 == res);
        res = MethodsForTest.sumElementsArray(ar,2,3);
        assertTrue(24 == res);
        res = MethodsForTest.sumElementsArray(ar,4,5);
        assertTrue(-56 == res);

        //negative
        res = MethodsForTest.sumElementsArray(null,4,5);
        assertNull(res);
        int[] ar1 = {};
        res = MethodsForTest.sumElementsArray(ar1,4,5);
        assertNull(res);
        res = MethodsForTest.sumElementsArray(ar,0,9);
        assertNull(res);
        res = MethodsForTest.sumElementsArray(ar,-1,5);
        assertNull(res);
        res = MethodsForTest.sumElementsArray(ar,4,-1);
        assertNull(res);
        res = MethodsForTest.sumElementsArray(ar,9,5);
        assertNull(res);
        res = MethodsForTest.sumElementsArray(ar,ar.length,5);
        assertNull(res);
        res = MethodsForTest.sumElementsArray(ar,4,ar.length);
        assertNull(res);
        res = MethodsForTest.sumElementsArray(ar,6,1);
        assertNull(res);
    }

    @Test
    public void parseAndSum(){

        int res3 = MethodsForTest.parseAndSum("1", "2");
        assertTrue(3 == res3);
//        res3 = MethodsForTest.parseAndSum("-1", "2");
//        assertTrue(1 == res3);
        res3 = MethodsForTest.parseAndSum("1", "0");
        assertTrue(1 == res3);
        res3 = MethodsForTest.parseAndSum("1", "-1");
        assertTrue(0 == res3);


        res3 = MethodsForTest.parseAndSum("", "2");
        assertTrue(0 == res3);
        res3 = MethodsForTest.parseAndSum("1", "");
        assertTrue(0 == res3);
        res3 = MethodsForTest.parseAndSum(" ", "2");
        assertTrue(0 == res3);
        res3 = MethodsForTest.parseAndSum("1", " ");
        assertTrue(0 == res3);
        res3 = MethodsForTest.parseAndSum("a", "2");
        assertTrue(0 == res3);
        res3 = MethodsForTest.parseAndSum("1", "a");
        assertTrue(0 == res3);
        res3 = MethodsForTest.parseAndSum("1a", "2");
        assertTrue(0 == res3);
        res3 = MethodsForTest.parseAndSum("1", "2a");
        assertTrue(0 == res3);
        res3 = MethodsForTest.parseAndSum(null, "2");
        assertTrue(0 == res3);
        res3 = MethodsForTest.parseAndSum("1", null);
        assertTrue(0 == res3);
////        int res3 = MethodsForTest.parseAndSum("!", "2");
////        assertTrue(0 == res3);
////        int res3 = MethodsForTest.parseAndSum("1", "!");
////        assertTrue(0 == res3);
        res3 = MethodsForTest.parseAndSum("\n", "2");
        assertTrue(0 == res3);
        res3 = MethodsForTest.parseAndSum("1", "\n");
        assertTrue(0 == res3);

    }

    @Test
    public void concatWithSym(){
        String rez4 = MethodsForTest.concatWithSym("hello", "money", '#');
        assertEquals("hello#money" , rez4);
        rez4 = MethodsForTest.concatWithSym("hello", "money", ' ');
        assertEquals("hello money" , rez4);
        rez4 = MethodsForTest.concatWithSym(" ", "money", '#');
        assertEquals(" #money" , rez4);
        rez4 = MethodsForTest.concatWithSym("hello", " ", '#');
        assertEquals("hello# " , rez4);


        rez4 = MethodsForTest.concatWithSym(null, "money", '#');
        assertNull(rez4);
        rez4 = MethodsForTest.concatWithSym("hello", null, '#');
        assertNull(rez4);
        rez4 = MethodsForTest.concatWithSym("", "money", '#');
        assertNull(rez4);
        rez4 = MethodsForTest.concatWithSym("hello", "", '#');
        assertNull(rez4);

    }

    @Test
        public void concatStrs(){

//    String rez5 = MethodsForTest.concatStrs({"hello", "bye", "money", "happy"},
//                                            {"yes", "no", "maybe"},
//                                            1, 2);

        String ar1[] = {"hello", "bye", "money", "happy"};
        String ar2[] = {"yes", "no", "maybe"};
        String rez5 = MethodsForTest.concatStrs(ar1, ar2, 1, 2);
        assertEquals("byemaybe", rez5);

        rez5 = MethodsForTest.concatStrs(ar1, ar2, 4, 2);
        assertNull(rez5);
        rez5 = MethodsForTest.concatStrs(ar1, ar2, -1, 2);
        assertNull(rez5);
        rez5 = MethodsForTest.concatStrs(ar1, ar2, 1, 4);
        assertNull(rez5);
        rez5 = MethodsForTest.concatStrs(ar1, ar2, 1, -1);
        assertNull(rez5);

        String ar3[] = {};
        rez5 = MethodsForTest.concatStrs(ar3, ar2, 1, 2);
        assertNull(rez5);
        rez5 = MethodsForTest.concatStrs(ar1, ar3, 1, 2);
        assertNull(rez5);

        String ar4[] = null;
        rez5 = MethodsForTest.concatStrs(ar4, ar2, 1, 2);
        assertNull(rez5);
        rez5 = MethodsForTest.concatStrs(ar1, ar4, 1, 2);
        assertNull(rez5);

        String ar5[] = {"", "bye", "money", "happy"};
        String ar6[] = {"", "no", "maybe"};
        rez5 = MethodsForTest.concatStrs(ar5, ar2, 0, 2);
        assertEquals("maybe", rez5);
        rez5 = MethodsForTest.concatStrs(ar1, ar6, 1, 0);
        assertEquals("bye", rez5);

        String ar7[] = {null, "bye", "money", "happy"};
        String ar8[] = {null, "no", "maybe"};
        rez5 = MethodsForTest.concatStrs(ar7, ar2, 0, 2);
        assertNull(rez5);
        rez5 = MethodsForTest.concatStrs(ar1, ar8, 1, 0);
        assertNull(rez5);

    }



}
