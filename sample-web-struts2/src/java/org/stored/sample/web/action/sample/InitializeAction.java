/*
 * Stored Framework
 * 
 * Copyright (C) 2006 Satoshi Nagashiba, All Rights Reserved.
 */
package org.stored.sample.web.action.sample;

import java.text.MessageFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;

import org.apache.struts2.config.Namespace;
import org.apache.struts2.config.ParentPackage;
import org.apache.struts2.config.Result;
import org.apache.struts2.config.Results;
import org.apache.struts2.dispatcher.ServletDispatcherResult;
import org.stored.sample.web.WebConstants;
import org.stored.sample.web.action.BaseInitializeAction;
import org.stored.sample.web.bean.SelectBean;

/* $Id: CategoryInitializeAction.java,v 1.1 2009/01/08 05:47:05 nagashiba Exp $ */

/**
 * 初期化アクションクラスです。
 * 
 * @author <a href="mailto:sato-vista@tbb.t-com.ne.jp">Satoshi Nagashiba</a>
 * @version $Revision: 1.1 $ $Date: 2009/01/08 05:47:05 $
 */
@ParentPackage(value = WebConstants.STORED_DEFAULT_PACKAGE)
@Namespace(value = WebConstants.SAMPLE_NAMESPACE)
@Results({
	@Result(name=WebConstants.RESULT_SUCCESS, value="/jsp/sample/search.jsp", type=ServletDispatcherResult.class)
})
public class InitializeAction extends BaseInitializeAction {
	
	/** シリアルバージョンID */
	private static final long serialVersionUID = 3027175234734603831L;

    /**
     * {@inheritDoc}
     */
	@Override
	public void prepare() throws Exception {
		getSession().removeAttribute("PROCESSES");
		getSession().removeAttribute("LIST");
	}

    /**
     * {@inheritDoc}
     */
	@Override
	protected String initialize() throws Exception {
		//検索方法をリクエストに設定します
		ResourceBundle bundle = ResourceBundle.getBundle("MessageResources");
		String dbType = getServletContext().getAttribute("dbType").toString();
		String process = bundle.getString(MessageFormat.format("find.process.{0}", new Object[] {dbType}));

		List<SelectBean> processes = (new ArrayList<SelectBean>());
		
		for (int i = 0;  i < process.split(",").length; i++) {
			SelectBean selectBean = new SelectBean(process.split(",")[i], process.split(",")[i]);
			processes.add(selectBean);
		}

		getSession().setAttribute("PROCESSES", processes);
		getSession().setAttribute("LIST", new ArrayList<Object>());

		return SUCCESS;
	}
}
