/*
 * Stored Framework
 * 
 * Copyright (C) 2006 Satoshi Nagashiba, All Rights Reserved.
 */
package org.stored.xml.service;

/* $Id: StoredConfigService.java 462 2009-04-01 14:33:56Z nagashiba $ */

import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import javax.naming.InitialContext;
import javax.naming.NamingException;
import javax.sql.DataSource;

import org.stored.jaxb.StoredConfig;
import org.stored.jaxb.StoredType;
import org.stored.jaxb.service.ConfigService;
import org.stored.jaxb.service.ServiceException;
import org.stored.sql.handler.DatabaseHandler;

/**
 * ストアド設定ファイル解析サービスクラスです。
 * 
 * @author <a href="mailto:sato-vista@tbb.t-com.ne.jp">Satoshi Nagashiba</a>
 * @version $Revision: 462 $ $Date: 2009-04-01 23:33:56 +0900 (Wed, 01 Apr 2009) $
 * @since 1.0.0
 */
class StoredConfigService implements ConfigService {

	/** XMLファイルの解析オブジェクト */
	private ConfigXao _xao;

    /**
     * コンストラクタ
     * @param xao XML解析オブジェクト
     */
    public StoredConfigService(ConfigXao xao) {
        _xao = xao;
    }

    /**
     * {@inheritDoc}
     */
	@Override
	@SuppressWarnings("unchecked")
    public Map config(InputStream stream) throws ServiceException {
		try {
	    	StoredConfig config = (StoredConfig) _xao.read(stream);
	    	DatabaseHandler handler = getHandler(config);
	    	handler.setConnection(getConnection(config));
	        Map map = new HashMap();
	        map.put(DatabaseHandler.ID, handler);
	        List list = config.getStored();
	        for (Iterator it = list.iterator(); it.hasNext();) {
	        	StoredType type = (StoredType) it.next();
	        	convertArgsNull(type.getArgs());
	            map.put(type.getId(), type);
	        }
	        return map;
		}
		catch (IllegalAccessException e) {
			throw new ServiceException(e);
		}
		catch (InstantiationException e) {
			throw new ServiceException(e);
		}
		catch (ClassNotFoundException e) {
			throw new ServiceException(e);
		}
		catch (NamingException e) {
			throw new ServiceException(e);
		}
		catch (SQLException e) {
			throw new ServiceException(e);
		}
    }
    
    /**
     * データベースを識別する為のハンドラを取得します。
     * @param config  ストアド設定情報
     * @return データベースを識別する為のハンドラ
     * @throws Exception 例外
     * @throws ClassNotFoundException 指定された名前のクラスの定義が見つからなかった場合
     * @throws InstantiationException 指定されたオブジェクトのインスタンスを生成できない場合
     * @throws IllegalAccessException クラスまたはその引数なしのコンストラクタにアクセスできない場合
     */
    private DatabaseHandler getHandler(StoredConfig config)
			throws ClassNotFoundException, InstantiationException, IllegalAccessException {
   		return (DatabaseHandler) Class.forName(config.getHandler()).newInstance();
    }
    
	/**
	 * コネクションを取得します。
	 * @param config ストアド設定情報
	 * @return コネクション
	 * @throws ClassNotFoundException 指定された名前のクラスの定義が見つからなかった場合
	 * @throws NamingException ネーミング例外が発生した場合
	 * @throws SQLException データベースアクセスエラーが発生した場合
	 */
    private Connection getConnection(StoredConfig config)
			throws ClassNotFoundException, NamingException, SQLException {
    	Connection conn = null;

		if (!isEmpty(config.getJndi())) {
			String jndiName = config.getJndi();
			if ((!jndiName.startsWith("java:comp/env/")) && (jndiName.indexOf(':') == -1)) {
				jndiName = "java:comp/env/" + jndiName;
			}
			InitialContext initialContext = new InitialContext();
			DataSource dataSource = (DataSource) initialContext.lookup(jndiName);
			conn = dataSource.getConnection();
		}
		else {
    		if (!isEmpty(config)) {
        		Class.forName(config.getDriver());
        		conn = DriverManager.getConnection(config.getUrl(), config.getUser(), config.getPassword());
    		}
		}

    	return conn;
    }
    
    /**
     * ストアド設定情報の項目が設定されているか確認します。
     * @param config ストアド設定情報
     * @return true、false
     */
    private boolean isEmpty(StoredConfig config) {
    	return isEmpty(config.getDriver()) || isEmpty(config.getUrl())
				|| isEmpty(config.getUser()) || isEmpty(config.getPassword()); 
    }
    
    /**
     * 対象文字列が設定されているか確認します。
     * @param arg 対象文字列
     * @return true、false
     */
    private boolean isEmpty(String arg) {
    	return ((arg == null) || (arg.equals("")));
    }
    
    /**
     * ストアド引数の属性値が空文字の場合は Null に変換する
     * @param list ストアド引数の属性リスト
     */
    @SuppressWarnings("unchecked")
    private void convertArgsNull(List list) {
    	for (int i = 0; i < list.size(); i++) {
    		if ("".equals(list.get(i))) {
    			list.set(i, null);
    		}
    	}
    }
}
