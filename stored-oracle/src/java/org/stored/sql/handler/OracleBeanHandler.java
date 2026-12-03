/*
 * Stored Framework
 * 
 * Copyright (C) 2006 Satoshi Nagashiba, All Rights Reserved.
 */
package org.stored.sql.handler;

/* $Id: OracleBeanHandler.java 290 2008-06-16 16:07:35Z nagashiba $ */

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;

import org.stored.jaxb.StoredMapping;
import org.stored.sql.bind.OracleResultSetMappingBean;
import org.stored.sql.bind.ResultSetMappingBean;

/**
 * ORACLE固有の結果セットをオブジェクトへ格納する為のクラスです。
 * 
 * @author <a href="mailto:sato-vista@tbb.t-com.ne.jp">Satoshi Nagashiba</a>
 * @version $Revision: 290 $ $Date: 2008-06-17 01:07:35 +0900 (Tue, 17 Jun 2008) $
 * @since 1.0.0.1
 */
public class OracleBeanHandler extends BeanHandler {

    /**
     * {@inheritDoc}
     */
	@Override
	public Object mapping(StoredMapping mapping, ResultSet rs, Connection con) throws SQLException {
		ResultSetMappingBean mappingBean = new OracleResultSetMappingBean(mapping);
        return mappingBean.toBean(rs);
    }
}
