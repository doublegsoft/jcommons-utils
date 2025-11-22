/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.doublegsoft.jcommons.utils;

import java.io.File;

import org.junit.Test;

/**
 *
 * @author christian
 */
public class ChecksumTest {
    
    @Test
    public void shouldChecksumByMD5() throws Exception {
        System.out.println(Checksum.md5(new File("pom.xml")));
    }
    
    @Test
    public void shouldChecksumBySHA1() throws Exception {
        System.out.println(Checksum.sha1(new File("pom.xml")));
    }
    
    @Test
    public void shouldChecksumByCRC32() throws Exception {
        System.out.println(Checksum.crc32(new File("pom.xml")));
    }
    
}
