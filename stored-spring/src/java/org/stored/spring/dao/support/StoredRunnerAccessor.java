/*
 * Stored Framework
 * 
 * Copyright (C) 2006 Satoshi Nagashiba, All Rights Reserved.
 */
package org.stored.spring.dao.support;

/* $Id: StoredRunnerAccessor.java 318 2008-08-12 03:19:50Z nagashiba $ */

import java.util.List;

import javax.sql.DataSource;

import org.springframework.beans.factory.InitializingBean;
import org.stored.jaxb.StoredType;
import org.stored.sql.Stored;
import org.stored.sql.StoredRunner;
import org.stored.sql.handler.DatabaseHandler;
import org.stored.sql.parameter.Parameters;
import org.stored.util.ConfigUtils;

/**
 * ストアドを実行するクラスです。
 * 
 * @author <a href="mailto:sato-vista@tbb.t-com.ne.jp">Satoshi Nagashiba</a>
 * @version $Revision: 318 $ $Date: 2008-08-12 12:19:50 +0900 (Tue, 12 Aug 2008) $
 * @since 1.0.0
 */
public abstract class StoredRunnerAccessor extends StoredRunner implements InitializingBean {
	
	/** OUTパラメータ */
	private Object[] _results;
	
	/** データソース */
	private DataSource dataSource;
	
	/**
	 * コンストラクタ
	 * @param handler データベースを識別するためのハンドラ
	 */
	public StoredRunnerAccessor(DatabaseHandler handler) {
		super(handler);
	}
	
    /**
     * {@inheritDoc}
     */
	@Override
    public void process(Stored stored, StoredType type, Parameters parameters) throws Exception {
		//ストアドを実行します
		stored.execute(parameters);
		
    	//プロシージャで且つ引数が未設定の場合は処理を抜けます
    	if (stored.isProcedure()) {
    		if (ConfigUtils.isParameterEmpty(type.getArgs())) return;
    	}
    	
		//OUTパラメータを取得します
		_results = stored.getOutParameterValues();
    }
    
    /**
     * データベースの結果セットをマッピングしたオブジェクトリストを取得します。
     * @param mappingName マッピング設定ID
     * @return データベースの結果セットをマッピングしたオブジェクトリスト
     */
	@SuppressWarnings("unchecked")
    protected abstract List getResults(String mappingName);
    
    /**
     * データベースの結果セットをマッピングしたオブジェクトを取得します。
     * @param mappingName マッピング設定ID
     * @return データベースの結果セットをマッピングしたオブジェクト
     */
	@SuppressWarnings("unchecked")
    protected Object getResult(String mappingName) {
		List result = getResults(mappingName);
		return (result.isEmpty()) ? null : result.get(0);
    }
    
    /**
     * OUTパラメータを取得します。
     * @return OUTパラメータ
     */
    protected Object[] getResult() {
    	return _results;
    }

    /**
     * データソースを設定します。
     * @param dataSource データソース
     */
    public void setDataSource(DataSource dataSource) {
        this.dataSource = dataSource;
    }

    /**
     * データソースを取得します。
     * @return データソース
     */
    public DataSource getDataSource() {
        return dataSource;
    }
}
