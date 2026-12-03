/*
 * Stored Framework
 * 
 * Copyright (C) 2006 Satoshi Nagashiba, All Rights Reserved.
 */
package org.stored.xml.service;

/* $Id: MappingConfigService.java 462 2009-04-01 14:33:56Z nagashiba $ */

import java.io.InputStream;
import java.text.MessageFormat;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import org.stored.jaxb.MappingConfig;
import org.stored.jaxb.StoredMapping;
import org.stored.jaxb.service.ConfigService;
import org.stored.jaxb.service.ServiceException;

/**
 * マッピング設定XMLファイルへアクセスするクラスです。
 * 
 * @author <a href="mailto:sato-vista@tbb.t-com.ne.jp">Satoshi Nagashiba</a>
 * @version $Revision: 462 $ $Date: 2009-04-01 23:33:56 +0900 (Wed, 01 Apr 2009) $
 * @since 1.0.0
 */
class MappingConfigService implements ConfigService {

	/** XMLファイルの解析オブジェクト */
	private ConfigXao _xao;

    /**
     * コンストラクタ
     * @param xao XML解析オブジェクト
     */
    public MappingConfigService(ConfigXao xao) {
        _xao = xao;
    }

    /**
     * {@inheritDoc}
     */
	@Override
    @SuppressWarnings("unchecked")
   public Map config(InputStream stream) throws ServiceException {
    	MappingConfig config = (MappingConfig) _xao.read(stream);
        Map<String, StoredMapping> map = new HashMap<String, StoredMapping>();
        List list = config.getStoredMapping();
        for (Iterator it = list.iterator(); it.hasNext();) {
        	StoredMapping mapping = (StoredMapping) it.next();
        	//マッピング設定クラスが存在するか確認します。
        	if (!isClass(mapping.getType())) {
        		String message = MessageFormat.format(
						"id：[{0}] に設定されたクラス [{1}] は存在しません。", 
								new Object[] {mapping.getName(), mapping.getType()});
        		throw new ServiceException(message);
        	}
        	//ハンドラクラスが存在するか確認します
        	if (!isClass(mapping.getHandler())) {
        		String message = MessageFormat.format(
						"id：[{0}] に設定されたハンドラクラス [{1}] は存在しません。", 
								new Object[] {mapping.getName(), mapping.getHandler()});
        		throw new ServiceException(message);
        	}
            map.put(mapping.getName(), mapping);
        }
        return map;
    }
    
    /**
     * 対象クラスが存在するか確認します。
     * @param className クラス名
     * @return 対象クラスが存在しない場合 false を返します。
     */
    private boolean isClass(String className) {
    	try {
        	ClassLoader classLoader = Thread.currentThread().getContextClassLoader();
        	if (classLoader == null) {
        		classLoader = getClass().getClassLoader();
        	}
        	classLoader.loadClass(className);
    	}
    	catch (ClassNotFoundException e) {
    		return false;
    	}
    	return true;
    }
}
