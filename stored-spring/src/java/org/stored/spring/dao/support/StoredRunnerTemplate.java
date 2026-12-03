/*
 * Stored Framework
 * 
 * Copyright (C) 2006 Satoshi Nagashiba, All Rights Reserved.
 */
package org.stored.spring.dao.support;

/* $Id: StoredRunnerTemplate.java 466 2009-04-01 14:45:37Z nagashiba $ */

import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.MessageFormat;
import java.util.ArrayList;
import java.util.List;

import org.springframework.jdbc.datasource.DataSourceUtils;
import org.stored.jaxb.StoredMapping;
import org.stored.jaxb.StoredType;
import org.stored.spring.StoredRunnerResource;
import org.stored.sql.bind.Binding;
import org.stored.sql.bind.ResultSetBinding;
import org.stored.sql.handler.DatabaseHandler;
import org.stored.sql.parameter.Parameters;

/**
 * ストアド実行テンプレートクラスです。
 * 
 * @author <a href="mailto:sato-vista@tbb.t-com.ne.jp">Satoshi Nagashiba</a>
 * @version $Revision: 466 $ $Date: 2009-04-01 23:45:37 +0900 (Wed, 01 Apr 2009) $
 * @since 1.0.0
 */
public class StoredRunnerTemplate extends StoredRunnerAccessor implements StoredRunnerOperations {

	/** ストアド実行リソース */
	private StoredRunnerResource storedRunnerResource;

	/**
	 * コンストラクタ
	 * @param handler データベース固有のステートメント設定を行うオブジェクト
	 */
	public StoredRunnerTemplate(DatabaseHandler handler) {
		super(handler);
	}
	
	/**
	 * プロパティの初期化処理を行います。
	 * @throws Exception 例外
	 */
	public void afterPropertiesSet() throws Exception {}
	
    /**
     * {@inheritDoc}
     */
	@Override
	public Object queryForObject(String id, Parameters parameters) throws SQLException {
		execute(id, parameters);
		return super.getResult(getStoredType(id).getResult());
	}
	
    /**
     * {@inheritDoc}
     */
	@Override
	@SuppressWarnings("unchecked")
	public List queryForList(String id, Parameters parameters) throws SQLException {
		execute(id, parameters);
		return getResults(getStoredType(id).getResult());
	}
	
    /**
     * {@inheritDoc}
     */
	@Override
	public void execute(String id, Parameters parameters) throws SQLException {
    	execute(getStoredType(id), parameters);
	}
	
    /**
     * {@inheritDoc}
     */
	@Override
	public void execute(StoredType type, Parameters parameters) throws SQLException {
		getDatabaseHandler().setConnection(DataSourceUtils.getConnection(getDataSource()));
		
		try {
			super.execute(type, parameters);
		}
		catch (Exception e) {
			DataSourceUtils.releaseConnection(getDatabaseHandler().getConnection(), getDataSource());
			if (e instanceof SQLException) {
				throw (SQLException) e;
			}
			else {
				throw new SQLException(e.getMessage());
			}
		}
		
		DataSourceUtils.releaseConnection(getDatabaseHandler().getConnection(), getDataSource());
	}

    /**
     * ストアド実行リソースを取得します。
	 * @return ストアド実行リソース
	 */
	public StoredRunnerResource getStoredRunnerResource() {
		return storedRunnerResource;
	}

	/**
	 * ストアド実行リソースを設定します。
	 * @param storedRunnerResource ストアド実行リソース
	 */
	public void setStoredRunnerResource(StoredRunnerResource storedRunnerResource) {
		this.storedRunnerResource = storedRunnerResource;
	}
    
    /**
     * ストアドを実行する為の定義情報を取得します。
     * @param id ストアドID
     * @return ストアドを実行する為の定義情報
     * @throws SQLException 不正なストアドIDが指定された場合にスローします。
     */
    protected StoredType getStoredType(String id) throws SQLException {
    	Object storedType = getStoredRunnerResource().getStoredConfig().get(id);
    	if (storedType == null) {
    		String message = MessageFormat.format("id：[{0}] に該当するストアド設定がありません。", new Object[] {id});
    		throw new SQLException(message);
    	}
    	return (StoredType) storedType;
    }

    /**
     * {@inheritDoc}
     */
	@Override
	@SuppressWarnings("unchecked")
	protected List getResults(String mappingName) {
		StoredMapping mapping = (StoredMapping) getStoredRunnerResource().getMappingConfig().get(mappingName);
		Binding binding = new ResultSetBinding(mapping, getDatabaseHandler());
		ResultSet rs = getResultSet();
		if (rs != null) {
			binding.setBinding(getDatabaseHandler().getResultSetParser(), rs);
			return (List) binding.getBindObject();
		}
		else {
			return new ArrayList();
		}
    }
    
    /**
     * データベースの結果セットオブジェクトを取得します。
     * @return データベースの結果セットオブジェクト
     */
    private ResultSet getResultSet() {
    	ResultSet rs = null;
		for (int i = 0; i < getResult().length; i++) {
			if (getResult()[i] instanceof ResultSet) {
				rs = (ResultSet) getResult()[i];
				break;
			}
		}
		return rs;
    }
}
