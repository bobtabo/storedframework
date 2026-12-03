/*
 * Stored Framework
 * 
 * Copyright (C) 2006 Satoshi Nagashiba, All Rights Reserved.
 */
package org.stored.sql.bind;

/* $Id: BaseParameterBinding.java 462 2009-04-01 14:33:56Z nagashiba $ */

import org.stored.sql.bind.parser.Parser;
import org.stored.sql.parameter.Parameters;

/**
 * データバインディングを行う為の基本クラスです。
 * 
 * @author <a href="mailto:sato-vista@tbb.t-com.ne.jp">Satoshi Nagashiba</a>
 * @version $Revision: 462 $ $Date: 2009-04-01 23:33:56 +0900 (Wed, 01 Apr 2009) $
 * @since 1.0.0
 */
public abstract class BaseParameterBinding implements Binding {

    /**
     * {@inheritDoc}
     */
	@Override
	public void setBinding(Parser parser, Object object) throws BindingException {
		if (object instanceof Parameters) {
			parser.parse(object);
			setBindingProcess((Parameters) object);
		}
		else {
			throw new BindingException("バインドするオブジェクトが違います。");
		}
	}
	
	/**
	 * オブジェクトにデータをバインドします。
	 * @param params ストアド引数情報
	 * @throws BindingException データバインディング例外
	 */
	protected abstract void setBindingProcess(Parameters params) throws BindingException;
}
