/*
 * Stored Framework
 * 
 * Copyright (C) 2006 Satoshi Nagashiba, All Rights Reserved.
 */
package org.stored.util;

/* $Id: ConfigUtils.java 315 2008-08-12 03:19:07Z nagashiba $ */

import java.io.InputStream;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import org.stored.jaxb.PropertyMapping;
import org.stored.jaxb.StoredMapping;
import org.stored.jaxb.StoredType;
import org.stored.jaxb.service.ConfigService;
import org.stored.jaxb.service.ServiceRuntimeException;
import org.stored.xml.service.ServiceLocator;

/**
 * 設定ファイル関連のユーティリティクラスです。
 * 
 * @author <a href="mailto:sato-vista@tbb.t-com.ne.jp">Satoshi Nagashiba</a>
 * @version $Revision: 315 $ $Date: 2008-08-12 12:19:07 +0900 (Tue, 12 Aug 2008) $
 * @since 1.0.0
 */
public final class ConfigUtils {

	/**
	 * コンストラクタ（外部からのインスタンス生成を許可しない）
	 */
	private ConfigUtils() {}
	
	/**
	 * マッピング情報を取得します。
	 * @param config マッピング設定ファイル名
	 * @param id マッピング設定ID
	 * @return マッピング情報オブジェクト
	 * @throws Exception 例外
	 */
    public static StoredMapping getStoredMapping(String config, StoredType type) throws Exception {
        InputStream stream = ConfigUtils.class.getClassLoader().getResourceAsStream(config);
        return getStoredMapping(stream, type);
    }
    
	/**
	 * マッピング情報を取得します。
	 * @param stream マッピング設定ファイルの入力ストリーム
	 * @param id マッピング設定ID
	 * @return マッピング情報オブジェクト
	 * @throws Exception 例外
	 */
	@SuppressWarnings("unchecked")
    public static StoredMapping getStoredMapping(InputStream stream, StoredType type) throws Exception {
		ConfigService service = ServiceLocator.getMappingConfig();
		
    	StoredMapping result = null;
    	Map map = service.config(stream);
        Object[] key = map.keySet().toArray();
        StoredMapping[] mapping = new StoredMapping[key.length];
        for (int i = 0; i < key.length; i++) {
            mapping[i] = (StoredMapping) map.get(key[i]);
            if ((mapping[i]).getName().equals(type.getResult())) {
            	result = mapping[i];
            	break;
            }
        }
        if (result == null) throw new ServiceRuntimeException("該当するマッピング情報は存在しません。");

        return result;
    }

    /**
     * ストアド引数が設定されたか確認します。
     * @param args ストアド引数
     * @return true[未設定]、false[設定]
     */
    @SuppressWarnings("unchecked")
    public static boolean isParameterEmpty(List args) {
    	boolean result = ((args == null) || (args.isEmpty()));
    	if (!result) {
    		for (Iterator it = args.iterator(); it.hasNext();) {
    			if (it.next() != null) continue;
    			result = true;
    			break;
    		}
    	}
    	return result;
    }

    /**
     * 指定カラム名とマッピングされたプロパティ情報を取得します。
     * @param mapping マッピング設定
     * @param column カラム名
     * @return 指定カラム名とマッピングされたプロパティ情報
     */
    @SuppressWarnings("unchecked")
    public static PropertyMapping getColumnMapping(StoredMapping mapping, String column) {
    	PropertyMapping result = null;
    	List properties = mapping.getPropertyMapping();
    	for (Iterator it = properties.iterator(); it.hasNext();) {
    		PropertyMapping prop = (PropertyMapping) it.next();
    		if (column.toLowerCase().equals(prop.getColumn().toLowerCase())) {
    			result = prop;
    			break;
    		}
    	}
    	return result;
    }
    
    /**
     * 指定プロパティ名とマッピングされたプロパティ情報を取得します。
     * @param mapping マッピング設定
     * @param property プロパティ名
     * @return 指定プロパティ名とマッピングされたプロパティ情報
     */
    @SuppressWarnings("unchecked")
    public static PropertyMapping getPropertyMapping(StoredMapping mapping, String property) {
    	PropertyMapping result = null;
    	List properties = mapping.getPropertyMapping();
    	for (Iterator it = properties.iterator(); it.hasNext();) {
    		PropertyMapping prop = (PropertyMapping) it.next();
    		if (property.toLowerCase().equals(prop.getProperty().toLowerCase())) {
    			result = prop;
    			break;
    		}
    	}
    	return result;
    }
    
	/**
	 * 実行するストアドのパラメータ件数を取得します。
     * @param args ストアド引数
	 * @return 実行するストアドのパラメータ件数
	 */
	@SuppressWarnings("unchecked")
    public static int getParameterCount(List args) {
		return (ConfigUtils.isParameterEmpty(args)) ? -1 : args.size();
	}
}
