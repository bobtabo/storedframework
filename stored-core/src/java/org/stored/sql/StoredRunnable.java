/*
 * Stored Framework
 * 
 * Copyright (C) 2006 Satoshi Nagashiba, All Rights Reserved.
 */
package org.stored.sql;

import org.stored.jaxb.StoredType;
import org.stored.sql.parameter.Parameters;

/* $Id: StoredRunnable.java 258 2008-06-16 14:38:29Z nagashiba $ */

/**
 * ストアド実行処理を提供する為のインターフェースです。
 * 
 * @author <a href="mailto:sato-vista@tbb.t-com.ne.jp">Satoshi Nagashiba</a>
 * @version $Revision: 258 $ $Date: 2008-06-16 23:38:29 +0900 (Mon, 16 Jun 2008) $
 * @since 1.0.0
 */
public interface StoredRunnable {
	
    /**
     * ストアドを実行します。
     * @param type ストアドを実行する為の定義情報
     * @param parameters ストアド引数情報オブジェクト
     * @throws Exception 不正なストアド実行処理がある場合スローします。
     */
    public void execute(StoredType type, Parameters parameters) throws Exception;
}
