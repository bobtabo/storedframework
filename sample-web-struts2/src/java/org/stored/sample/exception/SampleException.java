/*
 * Stored Framework
 * 
 * Copyright (C) 2006 Satoshi Nagashiba, All Rights Reserved.
 */
package org.stored.sample.exception;

/* $Id: SampleException.java 407 2009-01-23 06:51:15Z nagashiba $ */

/**
 * システムで発生した一般例外クラスです。
 * 
 * @author <a href="mailto:sato-vista@tbb.t-com.ne.jp">Satoshi Nagashiba</a>
 * @version $Revision: 407 $ $Date: 2009-01-23 15:51:15 +0900 $
 */
public class SampleException extends Exception {

    /** シリアルバージョンID */
	private static final long serialVersionUID = -8403334816091340039L;

	/**
	 * コンストラクタ
	 * @param message 例外メッセージ
	 */
	public SampleException(String message) {
		super(message);
	}

	/**
	 * コンストラクタ
	 * @param cause 例外
	 */
	public SampleException(Throwable cause) {
		super(cause);
	}

	/**
	 * コンストラクタ
	 * @param message 例外メッセージ
	 * @param cause 例外
	 */
	public SampleException(String message, Throwable cause) {
		super(message, cause);
	}

	/**
	 * コンストラクタ
	 * @param source 例外元オブジェクト
	 * @param cause 例外
	 */
	public SampleException(Object source, Throwable cause) {
		super(cause);
	}
}
