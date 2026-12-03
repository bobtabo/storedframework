/*
 * Stored Framework
 * 
 * Copyright (C) 2006 Satoshi Nagashiba, All Rights Reserved.
 */
package org.stored.sample.parameter;

/* $Id: StoredParameter.java 280 2008-06-16 15:44:38Z nagashiba $ */

import org.stored.sql.parameter.Parameters;

/**
 * ストアド引数を提供するインターフェースです。 
 * @author <a href="mailto:sato-vista@tbb.t-com.ne.jp">Satoshi Nagashiba</a>
 * @version $Revision: 280 $ $Date: 2008-06-17 00:44:38 +0900 (Tue, 17 Jun 2008) $
 */
public interface StoredParameter {

	/**
	 * ストアド引数情報を返します。
	 * @return ストアド引数情報
	 */
	public Parameters getParameter();
}
