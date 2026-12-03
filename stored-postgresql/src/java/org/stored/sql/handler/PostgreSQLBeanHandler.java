/*
 * Stored Framework
 * 
 * Copyright (C) 2006 Satoshi Nagashiba, All Rights Reserved.
 */
package org.stored.sql.handler;

/* $Id: PostgreSQLBeanHandler.java 465 2009-04-01 14:43:20Z nagashiba $ */

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.util.LinkedList;
import java.util.List;

import org.postgresql.jdbc3.AbstractJdbc3ResultSet;
import org.stored.jaxb.StoredMapping;
import org.stored.sql.bind.ColumnOid;
import org.stored.sql.bind.PostgreSQLResultSetMappingBean;
import org.stored.sql.bind.ResultSetMappingBean;
import org.stored.util.ConfigUtils;

/**
 * PostgreSQL固有の結果セットをオブジェクトへ格納する為のクラスです。
 * 
 * @author <a href="mailto:sato-vista@tbb.t-com.ne.jp">Satoshi Nagashiba</a>
 * @version $Revision: 465 $ $Date: 2009-04-01 23:43:20 +0900 (Wed, 01 Apr 2009) $
 * @since 1.0.0.0
 */
public class PostgreSQLBeanHandler extends BeanHandler {

    /**
     * {@inheritDoc}
     */
	@Override
	public Object mapping(StoredMapping mapping, ResultSet rs, Connection con) throws SQLException {
		List<ColumnOid> oids = createOids(mapping, rs);
		ResultSetMappingBean mappingBean = new PostgreSQLResultSetMappingBean(mapping, rs, oids);
        return mappingBean.toBean(rs);
    }
	
	/**
	 * 参照レコードのカラム情報を作成します。
	 * @param mapping マッピング設定
	 * @param rs データベースの結果
	 * @return 参照レコードのカラム情報
	 * @throws SQLException SQL例外
	 */
	private List<ColumnOid> createOids(StoredMapping mapping, ResultSet rs) throws SQLException {
		List<ColumnOid> result = new LinkedList<ColumnOid>();
		ResultSetMetaData meta = rs.getMetaData();
		for (int i = 1; i < meta.getColumnCount() + 1; i++) {
			ColumnOid column = new ColumnOid();
			column.setColumn(meta.getColumnName(i));
			column.setOid(((AbstractJdbc3ResultSet) rs).getColumnOID(i));
			column.setProperty(ConfigUtils.getColumnMapping(mapping, column.getColumn()).getProperty());
			result.add(column);
		}
		return result;
	}
}
