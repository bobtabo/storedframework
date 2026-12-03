/*
 * Stored Framework
 * 
 * Copyright (C) 2006 Satoshi Nagashiba, All Rights Reserved.
 */
package org.stored.sample.web.action.other;

import org.apache.struts2.config.Namespace;
import org.apache.struts2.config.ParentPackage;
import org.apache.struts2.config.Result;
import org.apache.struts2.config.Results;
import org.apache.struts2.dispatcher.ServletDispatcherResult;
import org.stored.sample.web.WebConstants;
import org.stored.sample.web.action.BaseInitializeAction;

/* $Id: CategoryInitializeAction.java,v 1.1 2009/01/08 05:47:05 nagashiba Exp $ */

/**
 * 初期化アクションクラスです。
 * 
 * @author <a href="mailto:sato-vista@tbb.t-com.ne.jp">Satoshi Nagashiba</a>
 * @version $Revision: 1.1 $ $Date: 2009/01/08 05:47:05 $
 */
@ParentPackage(value = WebConstants.STORED_DEFAULT_PACKAGE)
@Namespace(value = WebConstants.OTHER_NAMESPACE)
@Results({
	@Result(name=WebConstants.RESULT_SUCCESS, value="/jsp/other/menu.jsp", type=ServletDispatcherResult.class)
})
public class InitializeAction extends BaseInitializeAction {
	
	/** シリアルバージョンID */
	private static final long serialVersionUID = 3027175234734603831L;

    /**
     * {@inheritDoc}
     */
	@Override
	protected String initialize() throws Exception {
		return SUCCESS;
	}
}
