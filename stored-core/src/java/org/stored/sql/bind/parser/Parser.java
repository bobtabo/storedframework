/*
 * Stored Framework
 * 
 * Copyright (C) 2006 Satoshi Nagashiba, All Rights Reserved.
 */
package org.stored.sql.bind.parser;

/* $Id: Parser.java 258 2008-06-16 14:38:29Z nagashiba $ */

import org.stored.sql.bind.BindingException;

/**
 * データ解析を提供するインターフェースです。
 * 
 * @author <a href="mailto:sato-vista@tbb.t-com.ne.jp">Satoshi Nagashiba</a>
 * @version $Revision: 258 $ $Date: 2008-06-16 23:38:29 +0900 (Mon, 16 Jun 2008) $
 * @since 1.0.0
 */
public interface Parser {

	/**
	 * バインドするデータを解析します。
	 * @param value バインドするデータ
	 * @throws BindingException データバインディング例外
	 */
	public abstract void parse(Object value) throws BindingException;
}
