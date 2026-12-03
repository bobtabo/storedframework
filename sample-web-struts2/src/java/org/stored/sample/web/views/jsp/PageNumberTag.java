/*
 * Stored Framework
 * 
 * Copyright (C) 2006 Satoshi Nagashiba, All Rights Reserved.
 */
package org.stored.sample.web.views.jsp;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts2.components.Component;
import org.apache.struts2.views.jsp.ComponentTagSupport;

import com.opensymphony.xwork2.util.ValueStack;

/* $Id: ContentTag.java,v 1.3 2009/01/08 12:33:07 nagashiba Exp $ */

/**
 * コンテンツ情報を出力するカスタムタグクラスです。
 * 
 * @author <a href="mailto:sato-vista@tbb.t-com.ne.jp">Satoshi Nagashiba</a>
 * @version $Revision: 1.3 $ $Date: 2009/01/08 12:33:07 $
 */
public class PageNumberTag extends ComponentTagSupport {

    /**　シリアルバージョンID */
	private static final long serialVersionUID = 8942950987209029058L;

	/**
     * {@inheritDoc}
     */
	@Override
	public Component getBean(ValueStack stack, HttpServletRequest request, HttpServletResponse response) {
		return new Pager(stack, request, response);
	}

    /**
     * {@inheritDoc}
     */
	@Override
	protected void populateParams() {
		super.populateParams();
		Pager content = (Pager) component;
	}
}
