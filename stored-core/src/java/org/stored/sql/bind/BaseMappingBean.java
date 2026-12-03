/*
 * Stored Framework
 * 
 * Copyright (C) 2006 Satoshi Nagashiba, All Rights Reserved.
 */
package org.stored.sql.bind;

/* $Id: BaseMappingBean.java 315 2008-08-12 03:19:07Z nagashiba $ */

import java.beans.IntrospectionException;
import java.beans.Introspector;
import java.beans.PropertyDescriptor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.sql.SQLException;

import org.stored.jaxb.StoredMapping;

/**
 * データをオブジェクトへ格納する為の基本クラスです。
 * 
 * @author <a href="mailto:sato-vista@tbb.t-com.ne.jp">Satoshi Nagashiba</a>
 * @version $Revision: 315 $ $Date: 2008-08-12 12:19:07 +0900 (Tue, 12 Aug 2008) $
 * @since 1.0.0
 */
public abstract class BaseMappingBean {
	
	/** マッピング設定 */
	private StoredMapping _mapping;

	
	/**
	 * コンストラクタ
	 * @param mapping マッピング設定
	 */
	public BaseMappingBean(StoredMapping mapping) {
		_mapping = mapping;
	}
	
	/**
	 * マッピング設定を取得します
	 * @return マッピング設定
	 */
	protected StoredMapping getStoredMapping() {
		return _mapping;
	}
	
    /**
     * クラスオブジェクトを取得します
     * @param className クラス名
     * @return クラスオブジェクト
     * @throws SQLException SQL例外
     */
    protected Class<?> getClass(String className) throws SQLException {
    	try {
    		return Class.forName(className);
    	}
    	catch (ClassNotFoundException e) {
    		throw new SQLException(e.getMessage());
    	}
    }
    
    /**
     * 対象クラスのインスタンスを生成します
     * @param classes 対象クラス
     * @return 対象クラスのインスタンス
     * @throws SQLException SQL例外
     */
    protected Object createInstance(Class<?> classes) throws SQLException {
        Object result = null;
        try {
            result = classes.newInstance();
        }
        catch (IllegalAccessException e) {
            throw new SQLException(e.getMessage());
        }
        catch (InstantiationException e) {
            throw new SQLException(e.getMessage());
        }
        return result;
    }
    
    /**
     * 対象クラスのプロパティ情報を取得します
     * @param classes 対象Bean
     * @return 対象クラスのプロパティ情報
     * @throws SQLException SQL例外
     */
    protected PropertyDescriptor[] getPropertyDescriptor(Class<?> classes) throws SQLException {
        try {
            return Introspector.getBeanInfo(classes).getPropertyDescriptors();
        }
        catch (IntrospectionException e) {
            throw new SQLException(e.getMessage());
        }
    }
    
    /**
     * オブジェクトのSetterメソッドを実行する
     * @param method Setterメソッド
     * @param instance Setterメソッドを実行するオブジェクト
     * @param value Setterメソッドのパラメータ
     * @throws SQLException SQL例外
     */
    protected void setBean(Method method, Object instance, Object value) throws SQLException {
        try {
            method.invoke(instance, new Object[] {value});
        }
        catch (InvocationTargetException e) {
            throw new SQLException(e.getMessage());
        }
        catch (IllegalAccessException e) {
            throw new SQLException(e.getMessage());
        }
    }
    
    /**
     * プロパティ情報から指定プロパティを検索し一致したインデックスを取得します
     * @param descriptor プロパティ情報
     * @param property 検索するプロパティ名
     * @return 一致したプロパティのインデックス
     */
    protected int getPropertyIndex(PropertyDescriptor[] descriptor, String property) {
        int result = -1;
        for (int i = 0; i < descriptor.length; i++) {
            if (descriptor[i].getName().equalsIgnoreCase(property)) {
                result = i;
                break;
            }
        }
        return result;
    }
}
