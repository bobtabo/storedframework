/*
 * Stored Framework
 * 
 * Copyright (C) 2006 Satoshi Nagashiba, All Rights Reserved.
 */
package org.stored.sample.util;

/* $Id: PropertyUtilsWrapper.java 405 2009-01-23 06:51:00Z nagashiba $ */

import java.beans.PropertyDescriptor;
import java.lang.reflect.InvocationTargetException;
import java.util.Iterator;
import java.util.Map;

import org.apache.commons.beanutils.PropertyUtils;

/**
 * PropertyUtilsのラッパークラスです。
 * 
 * @author <a href="mailto:sato-vista@tbb.t-com.ne.jp">Satoshi Nagashiba</a>
 * @version $Revision: 405 $ $Date: 2009-01-23 15:51:00 +0900 $
 */
public final class PropertyUtilsWrapper {
    
    // --------------------------------------------------------- Constructor

    /**
     * コンストラクタ（外部からのインスタンス生成を許可しない）
     */
    private PropertyUtilsWrapper() {}

    // --------------------------------------------------------- Public Methods
    
    /**
     * プロパティをコピーします。
     * @param to コピー先オブジェクト
     * @param from コピー元オブジェクト
     */
    public static void copyProperties(Object to, Object from) {
        try {
        	PropertyUtils.copyProperties(to, from);
        }
        catch (IllegalAccessException e) {
        	throw new RuntimeException("プロパティのコピーエラー", e);
        }
        catch (NoSuchMethodException e) {
        	throw new RuntimeException("プロパティのコピーエラー", e);
        }
        catch (InvocationTargetException e) {
   			throw getTargetException(e);
        }
    }
    
    /**
     * プロパティをコピーします。
     * @param to コピー先オブジェクト
     * @param from コピー元のプロパティマップ
     */
    @SuppressWarnings("unchecked")
    public static void copyProperties(Object to, Map from) {
        for (Iterator it = from.keySet().iterator(); it.hasNext();) {
            String key = (String) it.next();
            Object value = from.get(key);
            setProperty(to, key, value);
        }
    }

    /**
     * 対象オブジェクトの指定プロパティにデータ型を取得します。
     * @param object 対象オブジェクト
     * @param property プロパティ名
     */
    public static Class<?> getPropertyType(Object object, String property) {
    	try {
        	return PropertyUtils.getPropertyType(object, property);
    	}
    	catch (InvocationTargetException e) {
   			throw getTargetException(e);
    	}
    	catch (NoSuchMethodException e) {
   			throw new RuntimeException(e);
    	}
    	catch (IllegalAccessException e) {
   			throw new RuntimeException(e);
    	}
    }
    
    /**
     * 対象オブジェクトの指定プロパティに値を設定します。
     * @param object 対象オブジェクト
     * @param property プロパティ名
     * @param value プロパティ値
     */
    public static void setProperty(Object object, String property, Object value) {
    	try {
    		//プロパティが設定可能である場合に値を設定します
    		if (PropertyUtils.isWriteable(object, property)) {
            	PropertyUtils.setProperty(object, property, value);
    		}
    	}
    	catch (IllegalAccessException e) {
    		throw new RuntimeException("プロパティの設定エラー", e);
    	}
    	catch (NoSuchMethodException e) {
    		throw new RuntimeException("プロパティの設定エラー", e);
    	}
    	catch (InvocationTargetException e) {
   			throw getTargetException(e);
    	}
    }
    
    /**
     * 対象オブジェクトの指定プロパティ値を取得します。
     * @param object 対象オブジェクト
     * @param property プロパティ名
     * @return プロパティ値
     */
    public static Object getProperty(Object object, String property) {
    	Object result = null;
    	try {
    		//プロパティが取得可能である場合に値を取得します
    		if (PropertyUtils.isReadable(object, property)) {
    			result = PropertyUtils.getProperty(object, property);
    		}
		}
    	catch (IllegalAccessException e) {
    		throw new RuntimeException(e);
    	}
    	catch (NoSuchMethodException e) {
    		throw new RuntimeException(e);
    	}
    	catch (InvocationTargetException e) {
   			throw getTargetException(e);
    	}
    	return result;
    }
    
    /**
     * 対象クラスのプロパティ情報を取得します。
     * @param classes 対象クラス
     * @return 対象クラスのプロパティ情報
     */
    public static PropertyDescriptor[] getPropertyDescriptors(Class<?> classes) {
    	return PropertyUtils.getPropertyDescriptors(classes);
    }
    
    /**
     * ターゲット例外を取得します。
     * @param exception 呼び出されるメソッドまたはコンストラクタがスローする例外をラップする例外
     * @throws RuntimeException ターゲット例外
     */
    private static RuntimeException getTargetException(InvocationTargetException exception) {
    	Throwable throwable = exception.getTargetException();
		if (throwable instanceof RuntimeException) {
			return (RuntimeException) throwable;
		}
		else {
			return new RuntimeException(throwable);
		}
    }
}
