/*
 * Stored Framework
 * 
 * Copyright (C) 2006 Satoshi Nagashiba, All Rights Reserved.
 */
package org.stored.sql.data;

/* $Id: PostgreSQLObjectTypeData.java 470 2009-04-01 14:55:52Z nagashiba $ */

import java.sql.SQLException;

import org.postgresql.util.PGobject;

/**
 * 独自データ型のデータ値を格納する汎用クラスです。
 * 
 * @author <a href="mailto:sato-vista@tbb.t-com.ne.jp">Satoshi Nagashiba</a>
 * @version $Revision: 470 $ $Date: 2009-04-01 23:55:52 +0900 (Wed, 01 Apr 2009) $
 * @since 1.0.0
 */
public class PostgreSQLObjectTypeData extends PGobject {
	
    /** シリアルバージョンID */
	private static final long serialVersionUID = -3696277686214258880L;

	/**
	 * コンストラクタ
	 * @param type データストリームの値の オブジェクト型の名前
	 * @param value データ
	 */
	public PostgreSQLObjectTypeData(String type, Object[] value) {
		setType(type);
		try {
			setValue(toArrayString(value));
		}
		catch (SQLException e) {
			throw new RuntimeException(e);
		}
	}
	
	/**
	 * 配列の文字列表現を返します。
	 * @return 配列の文字列表現
	 */
	protected String toArrayString(Object[] objects) {
		StringBuffer buffer = new StringBuffer();
		for (int i = 0; i < objects.length; i++) {
			buffer.append((objects[i] == null) ? null : objects[i].toString());
			if (i < (objects.length - 1)) {
				buffer.append(",");
			}
		}
		return buffer.toString();
	}
}
