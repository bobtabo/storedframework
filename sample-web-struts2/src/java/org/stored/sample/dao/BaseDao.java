/*
 * Stored Framework
 * 
 * Copyright (C) 2006 Satoshi Nagashiba, All Rights Reserved.
 */
package org.stored.sample.dao;

/* $Id: BaseDao.java 406 2009-01-23 06:51:07Z nagashiba $ */

import java.sql.SQLException;
import java.util.List;

import org.apache.commons.lang.ObjectUtils;
import org.apache.commons.lang.StringUtils;
import org.stored.sample.exception.SampleException;
import org.stored.spring.dao.support.StoredRunnerDaoSupport;
import org.stored.spring.dao.support.StoredRunnerTemplate;
import org.stored.sql.parameter.Parameters;

/**
 * 基本データアクセスクラスです。
 * 
 * @spring.property name="detabeseType" value="${database.type}"
 * 
 * @author <a href="mailto:sato-vista@tbb.t-com.ne.jp">Satoshi Nagashiba</a>
 * @version $Revision: 406 $ $Date: 2009-01-23 15:51:07 +0900 $
 */
public abstract class BaseDao extends StoredRunnerDaoSupport {
    
	/** データベース種別 */
	private String detabeseType;
	
	/** SQL 型変換オブジェクト */
	private DbTypes _types;
	
	/**
	 * データベース種別を設定します。
	 * @param detabeseType データベース種別
	 */
	public void setDetabeseType(String detabeseType) {
		this.detabeseType = detabeseType;
		_types = new DbTypes(detabeseType);
	}
	
	/**
	 * データベース種別を取得します。
	 * @return データベース種別
	 */
	protected String getDetabeseType() {
		return detabeseType;
	}

	/**
	 * SQL 型変換オブジェクトを取得します。
	 * @return SQL 型変換オブジェクト
	 */
	protected DbTypes getDbTypes() {
		return _types;
	}
	
	/**
	 * ストアドを実行し、リストオブジェクトを取得します。
	 * @param id ストアドID
	 * @param parameters ストアド引数情報オブジェクト
	 * @return ストアドを実行して取得したリストオブジェクト
	 * @throws SampleException 一般例外
	 */
	@SuppressWarnings("unchecked")
    protected List queryForList(String id, Parameters parameters) throws SampleException {
    	StoredRunnerTemplate template = super.getStoredRunnerTemplate();
		try {
			return template.queryForList(id, parameters);
		}
		catch (SQLException e) {
			throw new SampleException(e);
		}
    }
    
	/**
	 * ストアドを実行し、オブジェクトを取得します。
	 * @param id ストアドID
	 * @param parameters ストアド引数情報オブジェクト
	 * @return ストアドを実行して取得したオブジェクト
	 * @throws SampleException 一般例外
	 */
    protected Object queryForObject(String id, Parameters parameters) throws SampleException {
    	StoredRunnerTemplate template = super.getStoredRunnerTemplate();
		try {
			return template.queryForObject(id, parameters);
		}
		catch (SQLException e) {
			throw new SampleException(e);
		}
    }
    
	/**
	 * ストアドを実行します。
	 * @param id ストアドID
	 * @param parameters ストアド引数情報オブジェクト
	 * @throws SampleException 一般例外
	 */
    protected void execute(String id, Parameters parameters) throws SampleException {
		try {
	    	super.getStoredRunnerTemplate().execute(id, parameters);
		}
		catch (SQLException e) {
			throw new SampleException(e);
		}
    }

    /**
     * 検索用の条件文字列に変換します。
     * @param value 変換する文字列、または<tt>null</tt>
     * @return 前方一致の<tt>LIKE</tt>の条件
     */
    public Integer toCondition(Integer value) {
        return (value == null) ? new Integer(-1) : new Integer(value.intValue());
    }

    /**
     * 検索用の条件文字列に変換します。
     * @param value 変換する文字列、または<tt>null</tt>
     * @return 前方一致の<tt>LIKE</tt>の条件
     */
    public String toCondition(String value) {
        if (StringUtils.isEmpty(value)) {
            return (_types.isPostgreSQL()) ? StringUtils.EMPTY : null;
        }
        return value;
    }

    /**
     * 検索用の条件文字列に変換します。
     * @param value 変換する文字列、または<tt>null</tt>
     * @return 前方一致の<tt>LIKE</tt>の条件
     */
    public Object toCondition(Object value) {
    	if (value == null) {
    		return value;
    	}
    	else if (value instanceof String) {
    		return toCondition((String) value);
    	}
    	else if (value instanceof Integer) {
    		return toCondition((Integer) value);
    	}
    	else {
    		if (StringUtils.isEmpty(ObjectUtils.toString(value))) {
    			return (_types.isPostgreSQL()) ? StringUtils.EMPTY : null;
    		}
        }
        return value;
    }

}
