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

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.security.DigestInputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.zip.CRC32;

/**
 * Encapsulates checksum algorithm for concrete file.
 * 
 * @author <a href="guo.guo.gan@gmail.com">Christian Gann</a>
 * 
 * @since 1.2
 * 
 * @version 1.0.0 - initial creation on May 3, 2013. <br/>
 */
public class Checksum {
    
    /**
     * Gets the file checksum by MD5 algorithm.
     * 
     * @param file
     *          any existing file
     * 
     * @return checksum string
     * 
     * @throws IOException 
     *          in case of any IO errors
     */
    public static String md5(File file) throws IOException {
        return encode("MD5", file);
    }
    
    /**
     * Gets the file checksum by SHA1 algorithm.
     * 
     * @param file
     *          any existing file
     * 
     * @return checksum string
     * 
     * @throws IOException 
     *          in case of any IO errors
     */
    public static String sha1(File file) throws IOException {
        return encode("SHA1", file);
    }
    
    /**
     * Gets the file checksum by CRC32 algorithm.
     * 
     * @param file
     *          any existing file
     * 
     * @return checksum string
     * 
     * @throws IOException 
     *          in case of any IO errors
     */
    public static String crc32(File file) throws IOException {
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        byte[] buf = new byte[1024];
        int len = 0;
        try (FileInputStream in = new FileInputStream(file)) {
            while ((len = in.read(buf)) != -1) {
                baos.write(buf, 0, len);
            }
        }
        CRC32 checksum = new CRC32();
        checksum.update(baos.toByteArray(), 0, baos.size());
        return String.valueOf(checksum.getValue());
    }
    
    /**
     * Gets checksum string for the given file with the given algorithm.
     * 
     * @param algorithm
     *          algorithm
     * 
     * @param file
     *          any existing file
     * 
     * @return checksum string
     * 
     * @throws IOException 
     *          in case of any IO errors
     */
    private static String encode(String algorithm, File file) throws IOException {
        StringBuilder retVal = new StringBuilder();
        MessageDigest md = null;
        try {
            md = MessageDigest.getInstance(algorithm);
        } catch (NoSuchAlgorithmException ex) {
            
        }
        InputStream in = new FileInputStream(file);
        try {
            in = new DigestInputStream(in, md);
        } finally {
            in.close();
        }
        byte[] digest = md.digest();
        for (byte b : digest) {
            String hex = Integer.toHexString(0xFF & b);
            if (hex.length() == 1) {
                retVal.append('0');
            }
            retVal.append(hex);
        }
        return retVal.toString();
    }
    
    /**
     * hides this api.
     */
    private Checksum() {
        
    }
    
}
