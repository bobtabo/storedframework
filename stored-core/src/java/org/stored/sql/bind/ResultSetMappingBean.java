/*
 * Stored Framework
 * 
 * Copyright (C) 2006 Satoshi Nagashiba, All Rights Reserved.
 */
package org.stored.sql.bind;

/* $Id: ResultSetMappingBean.java 315 2008-08-12 03:19:07Z nagashiba $ */

import java.beans.PropertyDescriptor;
import java.lang.reflect.Method;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.util.LinkedHashMap;
import java.util.Map;

import org.stored.jaxb.PropertyMapping;
import org.stored.jaxb.StoredMapping;
import org.stored.util.ConfigUtils;

/**
 * データベースの結果セットをオブジェクトへ格納する為のクラスです。
 * 
 * @author <a href="mailto:sato-vista@tbb.t-com.ne.jp">Satoshi Nagashiba</a>
 * @version $Revision: 315 $ $Date: 2008-08-12 12:19:07 +0900 (Tue, 12 Aug 2008) $
 * @since 1.0.0
 */
public class ResultSetMappingBean extends BaseMappingBean {
	
	/**
	 * コンストラクタ
	 * @param mapping マッピング設定
	 */
	public ResultSetMappingBean(StoredMapping mapping) {
		super(mapping);
	}

    /**
     * データベースの結果セットをオブジェクトへ格納します
     * @param rs データベースの結果セット
     * @return 結果セットを格納したオブジェクト
     * @throws SQLException SQL例外
     */
	public Object toBean(ResultSet rs) throws SQLException {
        ResultSetMetaData meta = rs.getMetaData();
        
        Class<?> _class = getClass(getStoredMapping().getType());
        Object result = this.createInstance(_class);
        
        PropertyDescriptor[] descriptor = getPropertyDescriptor(_class);
        
        int index = -1;
        
        for (int i = 1; i < meta.getColumnCount() + 1; i++) {
    		PropertyMapping property = ConfigUtils.getColumnMapping(getStoredMapping(), meta.getColumnName(i));
            if (property == null) continue;
            index = getPropertyIndex(descriptor, property.getProperty());
            if (index == -1) continue;
           	Method method = descriptor[index].getWriteMethod();
            Object value = rs.getObject(property.getColumn());
            setBean(method, result, value);
        }
        return result;
	}
	
	/**
	 * データベースの結果セットをマップへ格納します
     * @param rs 結果セット
	 * @return 結果セットを格納したマップ
	 * @throws SQLException SQL例外
	 */
	@SuppressWarnings("unchecked")
	public Map toMap(ResultSet rs) throws SQLException {
        Map result = new LinkedHashMap();
        ResultSetMetaData meta = rs.getMetaData();
        for (int i = 1; i < meta.getColumnCount() + 1; i++) {
    		PropertyMapping property = ConfigUtils.getColumnMapping(getStoredMapping(), meta.getColumnName(i));
            result.put(property.getProperty(), rs.getObject(property.getColumn()));
        }
        return result;
	}
}
