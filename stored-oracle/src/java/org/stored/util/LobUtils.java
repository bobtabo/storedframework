/*
 * Stored Framework
 * 
 * Copyright (C) 2006 Satoshi Nagashiba, All Rights Reserved.
 */
package org.stored.util;

/* $Id: LobUtils.java 290 2008-06-16 16:07:35Z nagashiba $ */

import java.io.IOException;
import java.io.Reader;
import java.sql.SQLException;

import oracle.sql.CLOB;

/**
 * LOBユーティリティクラスです。
 * 
 * @author <a href="mailto:sato-vista@tbb.t-com.ne.jp">Satoshi Nagashiba</a>
 * @version $Revision: 290 $ $Date: 2008-06-17 01:07:35 +0900 (Tue, 17 Jun 2008) $
 * @since 1.0.0.1
 */
public final class LobUtils {

    /**
     * コンストラクタ（外部からのインスタンス生成を許可しない）
     */
	private LobUtils() {}
	
	/**
	 * CLOBオブジェクトから文字列を取得します。
	 * @param clob CLOBオブジェクト
	 * @return 取得した文字列
	 * @throws SQLException SQL例外
	 * @throws IOException I/O例外
	 */
	public static String stringValue(CLOB clob) throws SQLException,	IOException {
		char[] buffer = new char[clob.getBufferSize()];
		Reader reader = clob.getCharacterStream();
		while ((reader.read(buffer)) != -1);
		reader.close();
		return String.valueOf(buffer);
	}
}
