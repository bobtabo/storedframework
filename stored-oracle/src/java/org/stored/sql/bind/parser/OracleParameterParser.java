/*
 * Stored Framework
 * 
 * Copyright (C) 2006 Satoshi Nagashiba, All Rights Reserved.
 */
package org.stored.sql.bind.parser;

/* $Id: OracleParameterParser.java 290 2008-06-16 16:07:35Z nagashiba $ */

import oracle.jdbc.OracleTypes;

import org.stored.jaxb.StoredType;
import org.stored.sql.parameter.Parameter;

/**
 * ORACLE固有のストアド引数の解析を行うクラスです。
 * 
 * @author <a href="mailto:sato-vista@tbb.t-com.ne.jp">Satoshi Nagashiba</a>
 * @version $Revision: 290 $ $Date: 2008-06-17 01:07:35 +0900 (Tue, 17 Jun 2008) $
 * @since 1.0.0
 */
public class OracleParameterParser extends ParameterParser {

	/**
	 * コンストラクタ
	 * @param type ストアドを実行する為の定義情報
	 */
	public OracleParameterParser(StoredType type) {
		super(type);
	}
	
    /**
     * {@inheritDoc}
     */
	@Override
	protected boolean isCursor(Parameter prameter) {
		return (OracleTypes.CURSOR == prameter.getType());
	}
}
