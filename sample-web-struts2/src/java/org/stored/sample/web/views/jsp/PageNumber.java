/*
 * Stored Framework
 * 
 * Copyright (C) 2006 Satoshi Nagashiba, All Rights Reserved.
 */
package org.stored.sample.web.views.jsp;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts2.components.UIBean;

import com.opensymphony.xwork2.util.ValueStack;

/* $Id: Content.java,v 1.5 2009/01/09 12:06:17 nagashiba Exp $ */

/**
 * ページャー出力情報UIBeanクラスです。
 * 
 * @author <a href="mailto:sato-vista@tbb.t-com.ne.jp">Satoshi Nagashiba</a>
 * @version $Revision: 1.5 $ $Date: 2009/01/09 12:06:17 $
 */
public class PageNumber extends UIBean {

	/** テンプレート */
	public static final String TEMPLATE = "pager";

	/**
	 * コンストラクタ
	 * @param stack ValueStack
	 * @param request HTTPリクエスト
	 * @param response HTTPレスポンス
	 */
	public PageNumber(ValueStack stack, HttpServletRequest request, HttpServletResponse response) {
		super(stack, request, response);
		this.request = request;
        this.response = response;
	}

    /**
     * {@inheritDoc}
     */
	@Override
	public void evaluateParams() {
		super.evaluateParams();
	}

    /**
     * {@inheritDoc}
     */
	@Override
	protected String getDefaultTemplate() {
		return TEMPLATE;
	}
}
