/*
 * Stored Framework
 * 
 * Copyright (C) 2006 Satoshi Nagashiba, All Rights Reserved.
 */
package org.stored.sql.bind;

/* $Id: Binding.java 258 2008-06-16 14:38:29Z nagashiba $ */

import org.stored.sql.bind.parser.Parser;

/**
 * データバインディングを提供するインターフェースです。
 * 
 * @author <a href="mailto:sato-vista@tbb.t-com.ne.jp">Satoshi Nagashiba</a>
 * @version $Revision: 258 $ $Date: 2008-06-16 23:38:29 +0900 (Mon, 16 Jun 2008) $
 * @since 1.0.0
 */
public interface Binding {

	/**
	 * オブジェクトにデータをバインドします。
	 * @param parser データ解析を行うオブジェクト
	 * @param object バインドするオブジェクト
	 * @throws BindingException データバインディング例外
	 */
	public void setBinding(Parser parser, Object object) throws BindingException;
	
	/**
	 * バインドしたオブジェクトを取得します。
	 * @return バインドしたオブジェクト
	 */
	public Object getBindObject();
}
