/*
 * Stored Framework
 * 
 * Copyright (C) 2006 Satoshi Nagashiba, All Rights Reserved.
 */
package org.stored.sql.statement.oracle;

/* $Id: JavaStructBuilder.java 290 2008-06-16 16:07:35Z nagashiba $ */

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.SQLException;

import org.stored.sql.parameter.Parameter;

/**
 * STRUCT型パラメータのステートメント設定を行うクラスです。
 * 
 * @author <a href="mailto:sato-vista@tbb.t-com.ne.jp">Satoshi Nagashiba</a>
 * @version $Revision: 290 $ $Date: 2008-06-17 01:07:35 +0900 (Tue, 17 Jun 2008) $
 * @since 1.0.0
 */
public class JavaStructBuilder extends StructBuilder {

    /**
     * {@inheritDoc}
     */
	@Override
	public void build(Connection con, CallableStatement statement, 
			int index,	Parameter parameter) throws SQLException {
		super.build(con, statement, index, parameter);
	}
}
