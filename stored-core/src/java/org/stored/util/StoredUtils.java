/*
 * Stored Framework
 * 
 * Copyright (C) 2006 Satoshi Nagashiba, All Rights Reserved.
 */
package org.stored.util;

import java.io.BufferedOutputStream;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;

/* $Id: StoredUtils.java 258 2008-06-16 14:38:29Z nagashiba $ */

/**
 * ストアド関連のユーティリティクラスです。
 * @author <a href="mailto:sato-vista@tbb.t-com.ne.jp">Satoshi Nagashiba</a>
 * @version $Revision: 258 $ $Date: 2008-06-16 23:38:29 +0900 (Mon, 16 Jun 2008) $
 * @since 1.0.0
 */
public final class StoredUtils {

	/**
	 * コンストラクタ（外部からのインスタンス生成を許可しない）
	 */
	private StoredUtils() {}
	
	/**
	 * バイトデータをファイルに出力します。
	 * @param bytes バイトデータ
	 * @param path 出力ファイルパス
	 * @throws IOException I/O例外
	 */
	public static void output(byte[] bytes, String path) throws IOException {
		BufferedOutputStream os = null;
		InputStream is = new ByteArrayInputStream(bytes);
		try {
			File file = new File(path);
			os = new BufferedOutputStream(new FileOutputStream(file));

			if (file.exists()) {
				file.delete();
			}
			
			int i;
			while ((i = is.read()) != -1) {
				os.write(i);
			}
        }
        catch (IOException e) {
        	throw e;
        }
        finally {
        	if (is != null) {
        		is.close();
        	}
        	if (os != null) {
    			os.flush();
    			os.close();
        	}
        }
	}
}
