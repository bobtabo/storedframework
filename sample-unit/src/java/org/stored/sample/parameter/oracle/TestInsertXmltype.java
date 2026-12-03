/*
 * Stored Framework
 * 
 * Copyright (C) 2006 Satoshi Nagashiba, All Rights Reserved.
 */
package org.stored.sample.parameter.oracle;

/* $Id: TestInsertXmltype.java 280 2008-06-16 15:44:38Z nagashiba $ */

import java.io.InputStream;

import oracle.jdbc.driver.OracleTypes;

import org.stored.sample.StoredMain;
import org.stored.sample.parameter.StoredParameter;
import org.stored.sql.parameter.Parameters;

/**
 * ストアド引数を生成するクラスです。 
 * @author <a href="mailto:sato-vista@tbb.t-com.ne.jp">Satoshi Nagashiba</a>
 * @version $Revision: 280 $ $Date: 2008-06-17 00:44:38 +0900 (Tue, 17 Jun 2008) $
 */
public class TestInsertXmltype implements StoredParameter {
	
	/** ストアド設定ファイル */
    private final static String CONFIG = "stored-config-oracle.xml";
    
    
	/**
	 * ストアド引数情報を返します。
	 * @return ストアド引数情報
	 */
	public Parameters getParameter() {
		Parameters parameters = new Parameters();
		parameters.in("SYS.XMLTYPE", createValue(), OracleTypes.OPAQUE);
		return parameters;
	}
	
	/**
	 * パラメータ値を作成します
	 * @return パラメータ値
	 */
	private InputStream createValue() {
		InputStream stream = StoredMain.class.getClassLoader().getResourceAsStream(CONFIG);
		return stream;
	}
}
