/*
 * Stored Framework
 * 
 * Copyright (C) 2006 Satoshi Nagashiba, All Rights Reserved.
 */
package org.stored.sample.web.action;

/* $Id: SessionTimeoutManager.java 409 2009-01-23 06:51:48Z nagashiba $ */

import javax.servlet.http.HttpServletRequest;

import org.apache.struts2.dispatcher.mapper.ActionMapping;
import org.stored.sample.web.SessionManager;

/**
 * セッション管理機能を提供するインターフェースです。
 *
 * @author <a href="mailto:sato-vista@tbb.t-com.ne.jp">Satoshi Nagashiba</a>
 * @version $Revision: 409 $ $Date: 2009-01-23 15:51:48 +0900 $
 */
public interface SessionTimeoutManager {

	/**
	 * セッションからセッション管理オブジェクトを取得します。
	 * @param session  処理しているHTTPセッション
	 * @return セッション管理オブジェクト
	 */
	public SessionManager getSessionManager();
	
	/**
	 * セッションがタイムアウトしたか確認します。
	 * @return セッションがタイムアウトした場合は true を返します。
	 */
	public boolean isSessionTimeout();
	
	/**
	 * タイムアウト確認を行なわないかを確認します。
	 * @param mapping  このインスタンスを選択するために使用したActionMapping
     * @param request  処理しているHTTPリクエスト
	 * @return true[行わない]、false[行う]
	 */
	public boolean isSkipTimeOut(ActionMapping mapping, HttpServletRequest request);
}
