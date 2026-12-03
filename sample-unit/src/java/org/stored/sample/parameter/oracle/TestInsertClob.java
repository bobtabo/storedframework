/*
 * Stored Framework
 * 
 * Copyright (C) 2006 Satoshi Nagashiba, All Rights Reserved.
 */
package org.stored.sample.parameter.oracle;

/* $Id: TestInsertClob.java 280 2008-06-16 15:44:38Z nagashiba $ */

import oracle.jdbc.driver.OracleTypes;

import org.stored.sample.parameter.StoredParameter;
import org.stored.sql.parameter.Parameters;

/**
 * ストアド引数を生成するクラスです。 
 * @author <a href="mailto:sato-vista@tbb.t-com.ne.jp">Satoshi Nagashiba</a>
 * @version $Revision: 280 $ $Date: 2008-06-17 00:44:38 +0900 (Tue, 17 Jun 2008) $
 */
public class TestInsertClob implements StoredParameter {
	
	/**
	 * ストアド引数情報を返します。
	 * @return ストアド引数情報
	 */
	public Parameters getParameter() {
		Parameters parameters = new Parameters();
		parameters.in(null, createValue(), OracleTypes.CLOB);
		return parameters;
	}
	
	/**
	 * パラメータ値を作成します
	 * @return パラメータ値
	 */
	private String createValue() {
		StringBuffer result = new StringBuffer();
		for (int i = 0; i < 2000; i++) {
			result.append("あいうえおかきくけこかきくけこさしすせそあいうえおさしすせそ\n");
		}
		return result.toString();
	}
}
