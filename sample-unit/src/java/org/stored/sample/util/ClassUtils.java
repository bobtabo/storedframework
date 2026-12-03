/*
 * Stored Framework
 * 
 * Copyright (C) 2006 Satoshi Nagashiba, All Rights Reserved.
 */
package org.stored.sample.util;

/* $Id: ClassUtils.java 311 2008-08-12 03:18:14Z nagashiba $ */

/**
 * クラス関連のユーティリティクラスです。
 * 
 * @author Satoshi Nagashiba
 * @version $Revision: 311 $ $Date: 2008-08-12 12:18:14 +0900 (Tue, 12 Aug 2008) $
 */
public final class ClassUtils {

    /**
     * コンストラクタ（外部からのインスタンス生成を許可しない）
     */
    private ClassUtils() {}

    /**
     * 指定クラスのインスタンスを作成します。
     * @param classes 指定クラス
     * @return 指定クラスのインスタンス
     */
    public static Object newInstance(Class<?> classes) {
    	try {
        	return classes.newInstance();
    	}
    	catch (IllegalAccessException e) {
    		throw new RuntimeException(e);
    	}
    	catch (InstantiationException e) {
    		throw new RuntimeException(e);
    	}
    }
    
    /**
     * 指定クラスのインスタンスを作成します。
     * @param className 指定クラス名
     * @return 指定クラスのインスタンス
     */
    public static Object createInstance(String className) {
    	try {
    		return newInstance(Class.forName(className));
    	}
    	catch (ClassNotFoundException e) {
    		throw new RuntimeException(e);
    	}
    }
}
