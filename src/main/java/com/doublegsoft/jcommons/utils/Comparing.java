/*
 * jcommons-utils
 *
 * Copyright (C) 2011-? doublegsoft
 *
 * jcommons-utils is a open source software. Permission is hereby granted, free of
 * charge, to any person obtaining a copy of this software and associated
 * documentation files (the "Software"), to deal in the Software without
 * restriction, including without limitation the rights to use, copy, modify,
 * merge, publish, distribute, sublicense, and/or sell copies of the Software,
 * and to permit persons to whom the Software is furnished to do so, subject to
 * the following conditions:

 * The above copyright notice and this permission notice shall be included in
 * all copies or substantial portions of the Software.

 * THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND, EXPRESS OR
 * IMPLIED, INCLUDING BUT NOT LIMITED TO THE WARRANTIES OF MERCHANTABILITY,
 * FITNESS FOR A PARTICULAR PURPOSE AND NONINFRINGEMENT. IN NO EVENT SHALL THE
 * AUTHORS OR COPYRIGHT HOLDERS BE LIABLE FOR ANY CLAIM, DAMAGES OR OTHER
 * LIABILITY, WHETHER IN AN ACTION OF CONTRACT, TORT OR OTHERWISE, ARISING FROM,
 * OUT OF OR IN CONNECTION WITH THE SOFTWARE OR THE USE OR OTHER DEALINGS IN
 * THE SOFTWARE.
 */
package com.doublegsoft.jcommons.utils;

import java.util.HashSet;
import java.util.List;

/**
 * {@link Comparing} is to compare two set objects.
 * 
 * @author <a href="mailto:guo.guo.gan@gmail.com">Christian Gann</a>
 * 
 * @since 1.0
 * 
 * @version 0.0.1 - Created Comparing on 2011-11-24.
 */
public class Comparing {

    /**
     * Compares two set is whether equal ignoring order.
     * 
     * @param original
     *            original list
     * 
     * @param another
     *            another list
     * 
     * @return equal returns true; otherwise returns false
     */
    public static <T> boolean equals(List<T> original, List<T> another) {
        if (original == null || another == null) {
            return false;
        }
        HashSet<T> set = new HashSet<>();
        for (T t : original) {
            set.add(t);
        }
        for (T t : another) {
            if (!set.contains(t)) {
                return false;
            }
        }
        return true;
    }

    private Comparing() {

    }

}
