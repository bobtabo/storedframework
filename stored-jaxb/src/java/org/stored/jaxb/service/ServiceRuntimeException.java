/*
 * Stored Framework
 * 
 * Copyright (C) 2006 Satoshi Nagashiba, All Rights Reserved.
 */
package org.stored.jaxb.service;

/* $Id: ServiceRuntimeException.java 469 2009-04-01 14:55:28Z nagashiba $ */

/**
 * サービスアクセス例外ランタイムクラスです。 
 * 
 * @author <a href="mailto:sato-vista@tbb.t-com.ne.jp">Satoshi Nagashiba</a>
 * @version $Revision: 469 $ $Date: 2009-04-01 23:55:28 +0900 (Wed, 01 Apr 2009) $
 * @since 1.0.0
 */
public class ServiceRuntimeException extends RuntimeException {

    /** シリアルバージョンID */
	private static final long serialVersionUID = -434605438349377470L;

	/**
     * 空のインスタンスを構築します。
     */
    public ServiceRuntimeException() {}

    /**
     * この例外のメッセージを指定してインスタンスを構築します。
     * @param msg この例外のメッセージ
     */
    public ServiceRuntimeException(String msg) {
        super(msg);
    }

    /**
     * この例外の原因となった例外とメッセージを指定してインスタンスを構築します。
     * @param msg この例外のメッセージ
     * @param cause この例外の原因となった例外
     */
    public ServiceRuntimeException(String msg, Throwable cause) {
        super(msg, cause);
    }

    /**
     * この例外の原因となった例外を指定してインスタンスを構築します。
     * @param cause この例外の原因となった例外
     */
    public ServiceRuntimeException(Throwable cause) {
        super(cause);
    }
}
