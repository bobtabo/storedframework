/*
 * Stored Framework
 * 
 * Copyright (C) 2006 Satoshi Nagashiba, All Rights Reserved.
 */
package org.stored.sample.exception;


/* $Id: TokenValidException.java 407 2009-01-23 06:51:15Z nagashiba $ */

/**
 * トークンエラーが発生した場合の例外クラスです。
 * 
 * @author <a href="mailto:sato-vista@tbb.t-com.ne.jp">Satoshi Nagashiba</a>
 * @version $Revision: 407 $ $Date: 2009-01-23 15:51:15 +0900 $
 */
public class TokenValidException extends SampleException {

    /** シリアルバージョンID */
	private static final long serialVersionUID = -3175068563362081875L;

	/**
	 * コンストラクタ
	 * @param message 例外メッセージ
	 */
	public TokenValidException(String message) {
		super(message);
	}
}
