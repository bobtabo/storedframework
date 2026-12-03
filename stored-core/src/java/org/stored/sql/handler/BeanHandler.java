/*
 * Stored Framework
 * 
 * Copyright (C) 2006 Satoshi Nagashiba, All Rights Reserved.
 */
package org.stored.sql.handler;

/* $Id: BeanHandler.java 462 2009-04-01 14:33:56Z nagashiba $ */

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;

import org.stored.jaxb.StoredMapping;
import org.stored.sql.bind.ResultSetMappingBean;

/**
 * データベースの結果セットをオブジェクトへ格納する為のインターフェースです。
 * 
 * @author <a href="mailto:sato-vista@tbb.t-com.ne.jp">Satoshi Nagashiba</a>
 * @version $Revision: 462 $ $Date: 2009-04-01 23:33:56 +0900 (Wed, 01 Apr 2009) $
 * @since 1.0.0
 */
public class BeanHandler implements MappingHandler {

    /**
     * {@inheritDoc}
     */
	@Override
	public Object mapping(StoredMapping mapping, ResultSet rs, Connection con) throws SQLException {
		ResultSetMappingBean mappingBean = new ResultSetMappingBean(mapping);
        return mappingBean.toBean(rs);
    }
}
