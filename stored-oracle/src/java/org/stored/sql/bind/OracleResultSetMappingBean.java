/*
 * Stored Framework
 * 
 * Copyright (C) 2006 Satoshi Nagashiba, All Rights Reserved.
 */
package org.stored.sql.bind;

/* $Id: OracleResultSetMappingBean.java 290 2008-06-16 16:07:35Z nagashiba $ */

import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Method;
import java.math.BigDecimal;
import java.sql.SQLException;

import oracle.sql.BLOB;
import oracle.sql.CLOB;
import oracle.sql.TIMESTAMP;

import org.stored.jaxb.StoredMapping;
import org.stored.util.ConvertUtils;
import org.stored.util.LobUtils;

/**
 * ORACLE固有の結果セットをオブジェクトへ格納する為のクラスです。
 * 
 * @author <a href="mailto:sato-vista@tbb.t-com.ne.jp">Satoshi Nagashiba</a>
 * @version $Revision: 290 $ $Date: 2008-06-17 01:07:35 +0900 (Tue, 17 Jun 2008) $
 * @since 1.0.0.1
 */
public class OracleResultSetMappingBean extends ResultSetMappingBean {
	
	/**
	 * コンストラクタ
	 * @param mapping マッピング設定
	 */
	public OracleResultSetMappingBean(StoredMapping mapping) {
		super(mapping);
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

		try {
	    	if (value instanceof BigDecimal) {
	    		super.setBean(method, instance, new Integer(((BigDecimal) value).intValue()));
	    	}
	    	else if (value instanceof TIMESTAMP) {
	    		super.setBean(method, instance, ((TIMESTAMP) value).timestampValue());
	    	}
	    	else if (value instanceof CLOB) {
	    			super.setBean(method, instance, LobUtils.stringValue((CLOB) value));
	    	}
	    	else if (value instanceof BLOB) {
	    		InputStream stream = ((BLOB) value).binaryStreamValue();
	   			super.setBean(method, instance, ConvertUtils.streamToBytes(stream));
	    	}
	    	else {
	    		super.setBean(method, instance, value);
	    	}
		}
		catch (IOException e) {
			throw new SQLException(e.getMessage());
		}
	}
}
