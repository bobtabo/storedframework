/*
 * Stored Framework
 * 
 * Copyright (C) 2006 Satoshi Nagashiba, All Rights Reserved.
 */
package org.stored.sql.bind;

/* $Id: BindingException.java 468 2009-04-01 14:54:45Z nagashiba $ */

/**
 * データバインディング例外クラスです。 
 * 
 * @author <a href="mailto:sato-vista@tbb.t-com.ne.jp">Satoshi Nagashiba</a>
 * @version $Revision: 468 $ $Date: 2009-04-01 23:54:45 +0900 (Wed, 01 Apr 2009) $
 * @since 1.0.0
 */
public class BindingException extends RuntimeException {

    /** シリアルバージョンID */
	private static final long serialVersionUID = -6985627255519548684L;

	/**
     * 空のインスタンスを構築します。
     */
    public BindingException() {}

    /**
     * この例外のメッセージを指定してインスタンスを構築します。
     * @param msg この例外のメッセージ
     */
    public BindingException(String msg) {
        super(msg);
    }

    /**
     * この例外の原因となった例外とメッセージを指定してインスタンスを構築します。
     * @param msg この例外のメッセージ
     * @param cause この例外の原因となった例外
     */
    public BindingException(String msg, Throwable cause) {
        super(msg, cause);
    }

    /**
     * この例外の原因となった例外を指定してインスタンスを構築します。
     * @param cause この例外の原因となった例外
     */
    public BindingException(Throwable cause) {
        super(cause);
    }
}
