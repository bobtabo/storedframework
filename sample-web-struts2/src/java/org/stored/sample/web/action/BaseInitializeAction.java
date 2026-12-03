/*
 * Stored Framework
 * 
 * Copyright (C) 2006 Satoshi Nagashiba, All Rights Reserved.
 */
package org.stored.sample.web.action;

/* $Id: MenuAction.java 395 2009-01-23 06:36:39Z nagashiba $ */

import javax.servlet.http.HttpServletRequest;

import org.apache.struts2.dispatcher.mapper.ActionMapping;
import org.apache.struts2.interceptor.validation.SkipValidation;
import org.stored.sample.exception.SampleException;
import org.stored.sample.web.SessionManager;

/**
 * メニュー画面アクションクラスです。
 * 
 * @author <a href="mailto:sato-vista@tbb.t-com.ne.jp">Satoshi Nagashiba</a>
 * @version $Revision: 395 $ $Date: 2009-01-23 15:36:39 +0900 $
 */
public abstract class BaseInitializeAction extends BaseActionSupport {

	/** シリアルバージョンID */
	private static final long serialVersionUID = -7040939427775369418L;

	/**
	 * アクションの初期処理を行います。
	 * @throws Exception 例外
	 */
	public void prepare() throws Exception { }

	/**
	 * メニューアクションを処理します。
     * @return 指定された非HTTPリクエストを処理して、 対応する非HTTPレスポンスを生成します
     * （またはレスポンスを生成する他のWebコンポーネントにリクエストをフォワードします）。
     * @throws SampleException システム例外
	 */
	@SkipValidation
	public String success() throws Exception {

		if (getSession().getAttribute(SessionManager.ID) == null) {
			getSession().setAttribute(SessionManager.ID, new SessionManager());
		}

		return initialize();
    }

    /**
     * {@inheritDoc}
     */
	@Override
	public boolean isSkipTimeOut(ActionMapping mapping, HttpServletRequest request) {
		return true;
	}
	
	protected abstract String initialize() throws Exception;
}
