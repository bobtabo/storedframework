/*
 * Stored Framework
 * 
 * Copyright (C) 2006 Satoshi Nagashiba, All Rights Reserved.
 */
package org.stored.spring.dao.support;

/* $Id: StoredRunnerDaoSupport.java 294 2008-06-16 16:13:01Z nagashiba $ */

import java.sql.Connection;

import javax.sql.DataSource;

import org.springframework.dao.support.DaoSupport;
import org.springframework.jdbc.datasource.DataSourceUtils;
import org.stored.spring.StoredRunnerResource;
import org.stored.sql.handler.DatabaseHandler;

/**
 * ストアド実行DAOのサポートクラスです。
 * 
 * @author <a href="mailto:sato-vista@tbb.t-com.ne.jp">Satoshi Nagashiba</a>
 * @version $Revision: 294 $ $Date: 2008-06-17 01:13:01 +0900 (Tue, 17 Jun 2008) $
 * @since 1.0.0
 */
public abstract class StoredRunnerDaoSupport extends DaoSupport {

	/** ストアド実行テンプレート */
	private StoredRunnerTemplate storedRunnerTemplate;

	/** ストアド実行リソース */
	private StoredRunnerResource storedRunnerResource;
	
	/**
	 * ストアド実行テンプレートを取得します。
	 * @return ストアド実行テンプレート
	 */
	public final StoredRunnerTemplate getStoredRunnerTemplate() {
		return storedRunnerTemplate;
	}

	/**
	 * ストアド実行テンプレートを設定します。
	 * @param storedRunnerTemplate ストアド実行テンプレート
	 */
	public final void setStoredRunnerTemplate(StoredRunnerTemplate storedRunnerTemplate) {
		this.storedRunnerTemplate = storedRunnerTemplate;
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
     * データソースを設定します。
     * @param dataSource データソース
     */
    public final void setDataSource(DataSource dataSource) {
    	DatabaseHandler handler = (DatabaseHandler) getStoredRunnerResource().getStoredConfig().get(DatabaseHandler.ID);
    	Connection conn = DataSourceUtils.getConnection(dataSource);
    	handler.setConnection(conn);
    	setStoredRunnerTemplate(new StoredRunnerTemplate(handler));
    	getStoredRunnerTemplate().setStoredRunnerResource(getStoredRunnerResource());
    	getStoredRunnerTemplate().setDataSource(dataSource);
    }

    /**
     * DAOの設定を確認します。
     * @throws IllegalArgumentException 不正な場合にスローされる例外
     */
    @Override
    protected final void checkDaoConfig() throws IllegalArgumentException {
    	try {
    		getStoredRunnerTemplate().afterPropertiesSet();
    	}
    	catch (Exception e) {
    		throw new IllegalArgumentException(e.getMessage());
    	}
    }
}
