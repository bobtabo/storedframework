/*
 * Stored Framework
 * 
 * Copyright (C) 2006 Satoshi Nagashiba, All Rights Reserved.
 */
package org.stored.sql.bind;

/* $Id: PostgreSQLResultSetMappingBean.java 465 2009-04-01 14:43:20Z nagashiba $ */

import java.lang.reflect.Method;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Iterator;
import java.util.List;

import org.postgresql.core.Oid;
import org.stored.jaxb.StoredMapping;

/**
 * PostgreSQL固有の結果セットをオブジェクトへ格納する為のクラスです。
 * 
 * @author <a href="mailto:sato-vista@tbb.t-com.ne.jp">Satoshi Nagashiba</a>
 * @version $Revision: 465 $ $Date: 2009-04-01 23:43:20 +0900 (Wed, 01 Apr 2009) $
 * @since 1.0.0.0
 */
public class PostgreSQLResultSetMappingBean extends ResultSetMappingBean {
	
	/** PostgreSQLの結果セット */
	private ResultSet _rs;
	
	/** 参照カラムリスト */
	private List<ColumnOid> _list;

	
	/**
	 * コンストラクタ
	 * @param mapping マッピング設定
	 * @param rs 結果セット
	 * @param list 参照カラムリスト
	 */
	public PostgreSQLResultSetMappingBean(StoredMapping mapping, ResultSet rs, List<ColumnOid> list) {
		super(mapping);
		_rs = rs;
		_list = list;
	}
	
    /**
     * {@inheritDoc}
     */
	@Override
    protected void setBean(Method method, Object instance, Object value) throws SQLException {
		if (value == null) {
    		super.setBean(method, instance, value);
			return;
		}

		String property = method.getName().replaceFirst("set", "").toLowerCase();
		
		ColumnOid column = null;
		
		for (Iterator<ColumnOid> it = _list.iterator(); it.hasNext();) {
			column = it.next();
			if (property.equals(column.getProperty().toLowerCase())) break;
		}
		
		if (column.getOid() == Oid.OID) {
			super.setBean(method, instance, _rs.getBinaryStream(column.getColumn()));
		}
		else if (column.getOid() == Oid.BYTEA) {
			super.setBean(method, instance, _rs.getBinaryStream(column.getColumn()));
		}
    	else if (column.getOid() == Oid.TIMESTAMP) {
    		super.setBean(method, instance, _rs.getTimestamp(column.getColumn()));
    	}
    	else if (column.getOid() == Oid.TEXT) {
    		super.setBean(method, instance, _rs.getString(column.getColumn()));
    	}
    	else {
    		super.setBean(method, instance, value);
    	}
	}
}
