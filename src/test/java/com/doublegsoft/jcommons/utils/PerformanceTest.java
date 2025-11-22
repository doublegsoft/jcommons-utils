/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package com.doublegsoft.jcommons.utils;

import org.junit.Ignore;

/**
 *
 * @author christian
 */
@Ignore
public class PerformanceTest {

    public static void main(String[] args) {
        for (int i = 0; i < 5; i++) {
            final int count = i + 1;
            new Thread(new Runnable() {
                @Override public void run() {
                    Performance.start();
                    try {
                        Thread.sleep(count * 1000);
                    } catch (Exception ex) {

                    }

                    Performance.finish();
                }
            }).start();
        }
    }

}
