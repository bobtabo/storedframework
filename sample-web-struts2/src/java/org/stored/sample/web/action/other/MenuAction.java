/*
 * Stored Framework
 * 
 * Copyright (C) 2006 Satoshi Nagashiba, All Rights Reserved.
 */
package org.stored.sample.web.action.other;

/* $Id: MenuAction.java 395 2009-01-23 06:36:39Z nagashiba $ */

import org.apache.struts2.config.Namespace;
import org.apache.struts2.config.ParentPackage;
import org.apache.struts2.config.Result;
import org.apache.struts2.config.Results;
import org.apache.struts2.dispatcher.ServletDispatcherResult;
import org.stored.sample.exception.SampleException;
import org.stored.sample.web.WebConstants;
import org.stored.sample.web.action.BaseActionSupport;

/**
 * メニュー画面アクションクラスです。
 *
 * @author <a href="mailto:sato-vista@tbb.t-com.ne.jp">Satoshi Nagashiba</a>
 * @version $Revision: 395 $ $Date: 2009-01-23 15:36:39 +0900 $
 */
@ParentPackage(value = WebConstants.STORED_DEFAULT_PACKAGE)
@Namespace(value = WebConstants.OTHER_NAMESPACE)
@Results({
	@Result(name=WebConstants.RESULT_SUCCESS, value="/jsp/other/search.jsp", type=ServletDispatcherResult.class)
})
public class MenuAction extends BaseActionSupport {

	/** シリアルバージョンID */
	private static final long serialVersionUID = -4008245276186385435L;

	/**
	 * アクションの初期処理を行います。
	 * @throws Exception 例外
	 */
	public void prepare() throws Exception {
		String datatype = getRequest().getParameter("datatype");
		getSession().setAttribute("datatype", datatype);
	}
	
	/**
	 * メニューアクションを処理します。
     * @return 指定された非HTTPリクエストを処理して、 対応する非HTTPレスポンスを生成します
     * （またはレスポンスを生成する他のWebコンポーネントにリクエストをフォワードします）。
     * @throws SampleException システム例外
	 */
	public String success() throws Exception {
		return SUCCESS;
	}
}
