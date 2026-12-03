/*
 * Stored Framework
 * 
 * Copyright (C) 2006 Satoshi Nagashiba, All Rights Reserved.
 */
package org.stored.sample.parameter;

/* $Id: ParameterFactory.java 311 2008-08-12 03:18:14Z nagashiba $ */

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Locale;

import org.apache.commons.lang.ClassUtils;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.stored.sql.handler.DatabaseHandler;
import org.stored.sql.parameter.Parameters;

/**
 * パラメータを生成するクラスです。 
 * @author <a href="mailto:sato-vista@tbb.t-com.ne.jp">Satoshi Nagashiba</a>
 * @version $Revision: 311 $ $Date: 2008-08-12 12:18:14 +0900 (Tue, 12 Aug 2008) $
 */
public final class ParameterFactory {

    /** このクラスで発生した実行状況をログに記録するためのオブジェクトです。 */
    private static final Log _log = LogFactory.getLog(ParameterFactory.class);
	
    /** ストアド引数を取得するメソッド名を意味します */
	private static final String METHOD_NAME = "getParameter";
	
	
	/**
	 * ストアドIDに関連付くパラメータを返します。
	 * @param id ストアドID
	 * @param handler データベースを識別するハンドラオブジェクト
	 * @return パラメータ
	 */
	public static Parameters create(String id, DatabaseHandler handler) {
		Object result = null;
		try {
			String name = createClassName(getPackageName(handler), id.split("_"));
			Class<?> classes = Class.forName(name);
			
			Method method = ClassUtils.getPublicMethod(classes, METHOD_NAME, null);
			result = method.invoke(classes.newInstance(), new Object[] {null});
		}
		catch (ClassNotFoundException e) {
			_log.error(e.getMessage());
			throw new RuntimeException(e);
		}
		catch (NoSuchMethodException e) {
			_log.error(e.getMessage());
		}
		catch (IllegalAccessException e) {
			_log.error(e.getMessage());
		}
		catch (InstantiationException e) {
			_log.error(e.getMessage());
		}
		catch (InvocationTargetException e) {
			_log.error(e.getMessage());
		}
		return (Parameters) result;
	}
	
	/**
	 * ストアド引数を取得するクラス名を作成します。
	 * @param args ストアドID配列
	 * @return クラス名
	 */
	private static String createClassName(String packageName, String[] args) {
		StringBuffer buffer = new StringBuffer(packageName);
		for (int i = 0; i < args.length; i++) {
			buffer.append(args[i].substring(0, 1).toUpperCase(Locale.JAPAN));
			buffer.append(args[i].substring(1).toLowerCase(Locale.JAPAN));
		}
		return buffer.toString();
	}
	
	/**
	 * ストアド引数クラスの属するパッケージ名を取得します
	 * @param handler データベースを識別するハンドラオブジェクト
	 * @return ストアド引数クラスの属するパッケージ名
	 */
	private static String getPackageName(DatabaseHandler handler) {
		StringBuffer result = new StringBuffer(ParameterFactory.class.getPackage().getName());
		int last = handler.getClass().getName().lastIndexOf(".");
		String buffer = handler.getClass().getName().substring(last);
		result.append(buffer.replaceAll("Handler", "").toLowerCase()).append(".");
		return result.toString();
	}
}
