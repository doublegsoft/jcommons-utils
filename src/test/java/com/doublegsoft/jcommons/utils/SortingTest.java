/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package com.doublegsoft.jcommons.utils;

import java.util.Comparator;
import java.util.Random;
import junit.framework.Assert;
import org.junit.Test;

/**
 *
 * @author christian
 */
public class SortingTest {
    
    class A {
        String a;
        int b;
    }
    
    class AC implements Comparator<A> {

        @Override
        public int compare(A o1, A o2) {
            int l1 = o1.a.length();
            int l2 = o2.a.length();
            for (int i = 0; i < l1 && i < l2; i++) {
                int i1 = o1.a.charAt(i);
                int i2 = o2.a.charAt(i);
                if (i1 > i2) {
                    return 1;
                } else if (i1 < i2) {
                    return -1;
                }
            }
            if (l1 > l2) {
                return 1;
            } else if (l1 < l2) {
                return -1;
            }
            return 0;
//            if (o1.b > o2.b) {
//                return 1;
//            } else if (o1.b == o2.b) {
//                return 0;
//            }
//            return -1;
        }
        
    }

    @Test public void testComparator() {
        int size = 20;
        A[] as = new A[size];
        for (int i = 0; i < size; i++) {
            A a = new A();
            a.a = "A" + Math.abs(new Random().nextInt()) % 7;
            a.b = Math.abs(new Random().nextInt()) % 7;
            as[i] = a;
        }
        Sorting.asc(as, new AC());
        for (int i = 0; i < size; i++) {
            System.out.println(as[i].a);
        }
    }
    /**
     * object exchange is very expensive.
     */
    @Test public void testDesc() {
        int size = 20; //100000;
        Integer[] values = new Integer[size];
        for (int i = 0; i < size; i++) {
            values[i] = i;
        }
        Performance.start("Test Desc");
        Sorting.desc(values);
        Performance.finish();
        for (int i = 0; i < 10; i++) {
            Assert.assertEquals((int)size - i - 1, (int)values[i]);
        }
    }

    @Test public void testAsc() {
        int size = 20; // 100000;
        Integer[] values = new Integer[size];
        for (int i = 0; i < size; i++) {
            values[i] = i;
        }
        Performance.start("Test Asc");
        Sorting.asc(values);
        Performance.finish();
        for (int i = 0; i < 10; i++) {
            Assert.assertEquals((int)i, (int)values[i]);
        }
    }

    /**
     * runs it faster three time than object
     */
    @Test public void testInt() {
        int size = 20; // 100000;
        int[] values = new int[size];
        for (int i = 0; i < size; i++) {
            values[i] = i;
        }
        Performance.start("Test asc int");
        Sorting.asc(values);
        Performance.finish();
        for (int i = 0; i < 10; i++) {
            Assert.assertEquals((int)i, (int)values[i]);
        }
    }

}
