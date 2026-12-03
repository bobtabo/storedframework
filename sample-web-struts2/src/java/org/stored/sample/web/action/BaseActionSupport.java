/*
 * Stored Framework
 * 
 * Copyright (C) 2006 Satoshi Nagashiba, All Rights Reserved.
 */
package org.stored.sample.web.action;

/* $Id: BaseActionSupport.java 409 2009-01-23 06:51:48Z nagashiba $ */

import javax.servlet.ServletContext;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.commons.lang.ObjectUtils;
import org.apache.struts2.dispatcher.mapper.ActionMapping;
import org.apache.struts2.interceptor.ServletRequestAware;
import org.apache.struts2.interceptor.ServletResponseAware;
import org.apache.struts2.util.ServletContextAware;
import org.stored.sample.exception.SampleException;
import org.stored.sample.web.SessionManager;
import org.stored.sample.web.WebConstants;

import com.opensymphony.xwork2.ActionContext;
import com.opensymphony.xwork2.ActionSupport;
import com.opensymphony.xwork2.Preparable;

/**
 * 基本アクションクラスです。
 *
 * @author <a href="mailto:sato-vista@tbb.t-com.ne.jp">Satoshi Nagashiba</a>
 * @version $Revision: 409 $ $Date: 2009-01-23 15:51:48 +0900 $
 */
public abstract class BaseActionSupport extends ActionSupport implements
		ServletRequestAware, ServletResponseAware, ServletContextAware,	Preparable, SessionTimeoutManager {

	/** シリアルバージョンUID */
	private static final long serialVersionUID = 8088211157441566736L;

	/** 頁番号であることを意味します */
	private static final String PAGE_NUMBER = "pageNum";
	
	/** サーブレットコンテキスト */
	private ServletContext _context;
	
	/** HTTPリクエスト */
	private HttpServletRequest _request;
	
	/** HTTPレスポンス */
	private HttpServletResponse _response;
	
    /**
     * サーブレットコンテキストを設定します。
     * @param context サーブレットコンテキスト
     */
	public void setServletContext(ServletContext context) {
    	_context = context;
	}
	
	/**
	 * サーブレットコンテキストを取得します。
	 * @return サーブレットコンテキスト
	 */
	protected ServletContext getServletContext() {
		return _context;
	}

	/**
	 * HTTPリクエストを設定します。
	 * @param request HTTPリクエスト
	 */
	public void setServletRequest(HttpServletRequest request) {
		_request = request;
	}
	
	/**
	 * HTTPリクエストを取得します。
	 * @return HTTPリクエスト
	 */
	protected HttpServletRequest getRequest() {
		return _request;
	}

    /**
     * HTTPレスポンスを設定します。
     * @param request HTTPレスポンス
     */
	public void setServletResponse(HttpServletResponse response) {
		_response = response;
	}
	
	/**
	 * HTTPレスポンスを取得します。
	 * @return HTTPレスポンス
	 */
	protected HttpServletResponse getResponse() {
		return _response;
	}
	
	/**
	 * HTTPセッションを取得します。
	 * @return HTTPセッション
	 */
	protected HttpSession getSession() {
		return getRequest().getSession();
	}

	/**
	 * セッションからセッション管理オブジェクトを取得します。
	 * @param session  処理しているHTTPセッション
	 * @return セッション管理オブジェクト
	 */
    public SessionManager getSessionManager() {
		return (SessionManager) ActionContext.getContext().getSession().get(SessionManager.ID);
	}
	
    /**
	 * セッションがタイムアウトしたか確認します。
	 * @return セッションがタイムアウトした場合は true を返します。
     */
	public boolean isSessionTimeout() {
		return getRequest().getSession().getAttribute(SessionManager.ID) == null;
	}

	/**
	 * タイムアウト確認を行なわないかを確認します。
	 * @param mapping  このインスタンスを選択するために使用したActionMapping
     * @param request  処理しているHTTPリクエスト
	 * @return true[行わない]、false[行う]
	 */
	public boolean isSkipTimeOut(ActionMapping mapping, HttpServletRequest request) {
		return false;
	}

	/**
	 * 改頁アクションを処理します。
     * @return 指定された非HTTPリクエストを処理して、 対応する非HTTPレスポンスを生成します
     * （またはレスポンスを生成する他のWebコンポーネントにリクエストをフォワードします）。
     * @throws SampleException システム例外
	 */
	public String page() throws Exception {
		//改頁後の頁番号をリクエストに設定する
		getRequest().setAttribute(PAGE_NUMBER, ObjectUtils.toString(getRequest().getParameter("pageNum"), "-1"));
    	return getRequest().getParameter(getRequest().getParameter("event"));
	}

    /**
     * 戻るアクションを処理します。
     * @return 指定された非HTTPリクエストを処理して、 対応する非HTTPレスポンスを生成します
     * （またはレスポンスを生成する他のWebコンポーネントにリクエストをフォワードします）。
     * @throws SampleException システム例外
     */
	public String cancel() throws Exception {
    	return WebConstants.RESULT_CANCEL;
    }
}
