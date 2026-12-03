/*
 * Stored Framework
 * 
 * Copyright (C) 2006 Satoshi Nagashiba, All Rights Reserved.
 */
package org.stored.sample.parameter.postgresql;

/* $Id: FindTestLob.java 280 2008-06-16 15:44:38Z nagashiba $ */

import java.sql.Types;

import org.stored.sample.parameter.LobParameter;
import org.stored.sql.parameter.Parameters;

/**
 * ストアド引数を生成するクラスです。 
 * @author <a href="mailto:sato-vista@tbb.t-com.ne.jp">Satoshi Nagashiba</a>
 * @version $Revision: 280 $ $Date: 2008-06-17 00:44:38 +0900 (Tue, 17 Jun 2008) $
 */
public class FindTestLob extends LobParameter {

	/**
	 * ストアド引数情報を返します。
	 * @return ストアド引数情報
	 */
	public Parameters getParameter() {
		Parameters parameters = new Parameters();
		parameters.out(null, Types.OTHER);
//		parameters.add(new Parameter(new Integer(75), Types.INTEGER));
//		parameters.add(new Parameter(CONFIG, Types.VARCHAR));
		return parameters;
	}
}
