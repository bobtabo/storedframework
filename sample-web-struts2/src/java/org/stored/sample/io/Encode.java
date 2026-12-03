/*
 * Stored Framework
 * 
 * Copyright (C) 2006 Satoshi Nagashiba, All Rights Reserved.
 */
package org.stored.sample.io;

/* $Id: Encode.java 403 2009-01-23 06:50:48Z nagashiba $ */

/**
 * エンコードを提供するインターフェースです。
 * 
 * @author <a href="mailto:sato-vista@tbb.t-com.ne.jp">Satoshi Nagashiba</a>
 * @version $Revision: 403 $ $Date: 2009-01-23 15:50:48 +0900 $
 */
public interface Encode {
    
    /** 文字列エンコード - Shift_JIS */
    public static final String SJIS = "Shift_JIS";

    /** 文字列エンコード - EUC_JP */
    public static final String EUC = "EUC_JP";
    
    /** 文字列エンコード - UTF-8 */
    public static final String UTF8 = "UTF-8";
}
