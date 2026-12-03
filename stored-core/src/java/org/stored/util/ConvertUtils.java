/*
 * Stored Framework
 * 
 * Copyright (C) 2006 Satoshi Nagashiba, All Rights Reserved.
 */
package org.stored.util;

import java.io.BufferedOutputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* $Id: ConvertUtils.java 258 2008-06-16 14:38:29Z nagashiba $ */

/**
 * データ変換関連のユーティリティクラスです。
 * @author <a href="mailto:sato-vista@tbb.t-com.ne.jp">Satoshi Nagashiba</a>
 * @version $Revision: 258 $ $Date: 2008-06-16 23:38:29 +0900 (Mon, 16 Jun 2008) $
 * @since 1.0.0
 */
public class ConvertUtils {

	/**
	 * コンストラクタ（外部からのインスタンス生成を許可しない）
	 */
	private ConvertUtils() {}
	
	
	/**
	 * オブジェクトを配列に変換します
	 * @param value パラメータ値
	 * @return 配列値
	 */
	public static Object[] objectToArray(Object... value) {
		Object[] result = value;
//		if (value instanceof Object[]) {
//			result = (Object[]) value;
//		} else {
//			result = new Object[] {value};
//		}
		return result;
	}
	
	/**
     * 入力ストリームをバイト配列に変換します。
     * @param is 入力ストリーム
     * @return バイト配列
     * @throws I/O例外
     */
    public static byte[] streamToBytes(InputStream is) throws IOException {
        ByteArrayOutputStream b = new ByteArrayOutputStream();
        OutputStream os = new BufferedOutputStream(b);
        int c;
        try {
            while ((c = is.read()) != -1) {
                os.write(c);
            }
        }
        catch (IOException e) {
            throw e;
        }
        finally {
            if (os != null) {
                try {
                    os.flush();
                    os.close();
                }
                catch (IOException e) {
                    throw e;
                }
            }
        }
        return b.toByteArray();
    }
}
