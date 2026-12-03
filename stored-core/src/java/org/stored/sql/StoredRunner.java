/*
 * Stored Framework
 * 
 * Copyright (C) 2006 Satoshi Nagashiba, All Rights Reserved.
 */
package org.stored.sql;

/* $Id: StoredRunner.java 461 2009-04-01 14:27:35Z nagashiba $ */

import java.sql.SQLException;

import org.stored.jaxb.StoredType;
import org.stored.sql.handler.DatabaseHandler;
import org.stored.sql.parameter.Parameters;

/**
 * ストアドを実行する為の抽象クラスです。
 * 
 * @author <a href="mailto:sato-vista@tbb.t-com.ne.jp">Satoshi Nagashiba</a>
 * @version $Revision: 461 $ $Date: 2009-04-01 23:27:35 +0900 (Wed, 01 Apr 2009) $
 * @since 1.0.0
 */
public abstract class StoredRunner implements StoredRunnable {
	
    /** データベースを識別する為のハンドラ */
    private DatabaseHandler _handler;
	
    /**
     * コンストラクタ
     * @param handler データベースを識別するためのハンドラ
     */
    protected StoredRunner(DatabaseHandler handler) {
    	_handler = handler;
    }

    /**
     * {@inheritDoc}
     */
	@Override
    public void execute(StoredType type, Parameters parameters) throws Exception {
    	Stored stored = null;

    	if (type == null) {
    		throw new SQLException("ストアド設定オブジェクト[" + StoredType.class.getName() + "] が Null です。");
    	}

    	if (Stored.PROCEDURE.equalsIgnoreCase(type.getType())) {
    		stored = new StoredProcedure();
    	}
    	else if (Stored.FUNCTION.equalsIgnoreCase(type.getType())) {
    		stored = new StoredFunction();
    	}
    	else {
    		try {
    			Class<?> typeClass = getClass().getClassLoader().loadClass(type.getType());
    			stored = (Stored) typeClass.newInstance();
    			
    		}
    		catch (Exception e) {
        		throw new SQLException("不正なストアド種別です。\n" +  e.getMessage());
    		}
    	}

    	stored.init(_handler, type);
    	
    	process(stored, type, parameters);
    	
    	stored.destroy();
    }
    
    /**
     * データベースを識別する為のハンドラを取得します。
     * @return データベースを識別する為のハンドラ
     */
    protected DatabaseHandler getDatabaseHandler() {
    	return _handler;
    }
    
    /**
     * ストアドを実行します。
     * @param stored ストアド実行オブジェクト
     * @param type ストアドを実行する為の定義情報
     * @param parameters ストアド引数情報オブジェクト
     * @throws Exception 不正なストアド実行処理がある場合スローします。
     */
    protected abstract void process(Stored stored, StoredType type, Parameters parameters) throws Exception;
}
