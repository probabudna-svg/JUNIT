
public class MethodsForTest {
    //TDD -> test driven development
    public static String concatStringArray(
            String[] strArray,
            int indexFirst,
            int indexSecond){
        //проверка всего массива на null
//for(String s: strArray){
//    if (s == null){
//        return null;
//    }
//}
        if(strArray == null || strArray.length ==0
                || indexFirst < 0 || indexSecond < 0
                || indexFirst >= strArray.length
                || indexSecond >= strArray.length
                || strArray[indexFirst] == null
                || strArray[indexSecond] == null
        )

            return null;
        return strArray[indexFirst] + strArray[indexSecond];
    }
    /*
                  0       1      2           3       4
    strArray-> ["hello"]["bye"]["money"]["happy"]["life"]
     indexFirst = 1 indexSecond = 3
     return "byehappy"
    */

    public static Integer sumElementsArray(
            int[] array,
            int indexFirst,
            int indexSecond) {
        if (array == null || array.length == 0
                || indexFirst < 0
                || indexSecond < 0
                || indexFirst >= array.length
                || indexSecond >= array.length)
            return null;

        if (array[indexFirst] == Integer.MAX_VALUE && array[indexSecond] > 0)
            return null;
        if (array[indexSecond] == Integer.MAX_VALUE && array[indexFirst] > 0)
            return null;
        if (array[indexFirst] == Integer.MIN_VALUE && array[indexSecond] < 0)
            return null;
        if (array[indexSecond] == Integer.MIN_VALUE && array[indexFirst] < 0)
            return null;
        return array[indexFirst] + array[indexSecond];
    }


/*
         0  1  2  3  4  5      indexFirst = 2 indexSecond = 4
array-> [9][2][7][1][4][8]
summ 7+4=11
 */


    public static int parseAndSum(String s1,String s2){
        if (s1 == null || s1.isBlank())
            return 0;
        for (int i = 0; i < s1.length(); i++)
            if (s1.charAt(i) >= 'a' && s1.charAt(i) <= 'z')
                return 0;
        for (int i = 0; i < s1.length(); i++)
            if (s1.charAt(i) >= 'A' && s1.charAt(i) <= 'Z')
                return 0;
        for (int i = 0; i < s1.length(); i++)
            if (s1.charAt(i) >= 'A' && s1.charAt(i) <= 'Z')
                return 0;


        if (s2 == null || s2.isBlank())
            return 0;
        for (int i = 0; i < s2.length(); i++)
            if (s2.charAt(i) >= 'a' && s2.charAt(i) <= 'z')
                return 0;
        for (int i = 0; i < s1.length(); i++)
            if (s2.charAt(i) >= 'A' && s2.charAt(i) <= 'Z')
                return 0;

        return Integer.parseInt(s1) + Integer.parseInt(s2);


    }
//
//    s1->   "12"                s2->"3"
//
//12+3 = 15
//        return 15
//
//    in case any error if s1 or s2 null or "" or " " or "abc" -> return 0
//
//    Create tests!

    public static String concatWithSym(String s1,
                                       String s2,
                                       char sym){

        if (s1 == null || s2 == null || s1 == "" || s2 == "")
            return null;
        return s1 + sym + s2;



    }

    public static String concatStrs(String[] ar1, String [] ar2,
                                    int index1,int index2){

        if(ar1 == null || ar1.length ==0 ||
                ar2 == null || ar2.length ==0
                || index1 < 0 || index2 < 0
                || index1 >= ar1.length
                || index2 >= ar2.length
                || ar1[index1] == null
                || ar2[index2] == null)

            return null;

        return ar1[index1] + ar2[index2];

    }


/*
                                            HOMEWORK
     1.
          concat and return "hello#money"
          in case any problem return null

          2.


            concat and return "moneyno"
            in case any problem return null


Write UNIT tests as TDD





     */


}

