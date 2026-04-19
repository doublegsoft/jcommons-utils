/*
 * jcommons-utils
 *
 * Copyright (C) 2011-? doublegsoft
 *
 * jcommons-utils is a open source software. Permission is hereby granted, free
 * of charge, to any person obtaining a copy of this software and associated
 * documentation files (the "Software"), to deal in the Software without
 * restriction, including without limitation the rights to use, copy, modify,
 * merge, publish, distribute, sublicense, and/or sell copies of the Software,
 * and to permit persons to whom the Software is furnished to do so, subject to
 * the following conditions:
 *
 * The above copyright notice and this permission notice shall be included in
 * all copies or substantial portions of the Software.
 *
 * THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND, EXPRESS OR
 * IMPLIED, INCLUDING BUT NOT LIMITED TO THE WARRANTIES OF MERCHANTABILITY,
 * FITNESS FOR A PARTICULAR PURPOSE AND NONINFRINGEMENT. IN NO EVENT SHALL THE
 * AUTHORS OR COPYRIGHT HOLDERS BE LIABLE FOR ANY CLAIM, DAMAGES OR OTHER
 * LIABILITY, WHETHER IN AN ACTION OF CONTRACT, TORT OR OTHERWISE, ARISING FROM,
 * OUT OF OR IN CONNECTION WITH THE SOFTWARE OR THE USE OR OTHER DEALINGS IN
 * THE SOFTWARE.
 */
package com.doublegsoft.jcommons.utils;

import java.util.HashMap;
import java.util.Map;

/**
 * Performance is to test procedure duration-exhausted.
 *
 * @author          Christian Gann
 *
 * @since           1.0
 *
 * @version         1.0.0 - created Performance class on Jun 11, 2011
 *
 *                  1.1.0 - added Map object as thread local variables and added
 *                          another start(String) method.
 */
public final class Performance {

    public static final String START_TIME = "startTime";

    public static final String MESSAGE = "message";

    /**
     * Starts to count.
     */
    public static void start() {
        start(null);
    }

    /**
     * Starts to count.
     *
     * @param           message - user readable message
     */
    public static void start(String message) {
        Map<String, Object> vars = new HashMap<>();
        vars.put(START_TIME, System.currentTimeMillis());
        vars.put(MESSAGE, message);
        localVar.set(vars);
    }

    /**
     * Finishes to count.
     */
    public static void finish() {
        Map<String, Object> vars = localVar.get();
        long start = (Long)vars.get(START_TIME);
        String message = (String)vars.get(MESSAGE);
        message = message == null ? Thread.currentThread().getName() : message;
        long end = System.currentTimeMillis();
        if (message == null) {
            System.out.println((end - start) / 1000 + "s exhausted.");
        } else {
            System.out.println(message + ": " + (end - start) / 1000 + "s exhausted.");
        }
        localVar.remove();
    }
    
    private static final ThreadLocal<Map<String, Object>> localVar = new ThreadLocal<>();

    private Performance() {}
}
