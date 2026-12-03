/*
 * Stored Framework
 * 
 * Copyright (C) 2006 Satoshi Nagashiba, All Rights Reserved.
 */
package org.stored.sample.web.interceptor;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.stored.sample.exception.TimeoutException;
import org.stored.sample.web.action.SessionTimeoutManager;

import com.opensymphony.xwork2.ActionInvocation;
import com.opensymphony.xwork2.interceptor.AbstractInterceptor;

/* $Id: SessionManagementInterceptor.java 331 2008-11-19 03:25:57Z nagashiba $ */

/**
 * セッション管理を行うインターセプタークラスです。
 *
 * @author <a href="mailto:sato-vista@tbb.t-com.ne.jp">Satoshi Nagashiba</a>
 * @version $Revision: 331 $ $Date: 2008-11-19 12:25:57 +0900 $
 */
public class SessionManagementInterceptor extends AbstractInterceptor {
	
    /** シリアルバージョンID */
	private static final long serialVersionUID = 8636447810482822162L;

	/** このクラスで発生した実行状況をログに記録するためのオブジェクトです。 */
    private Log _log = null;

	/**
	 * 実行メソッドをインターセプトします。
	 * @param invocation 
	 */
	@Override
	public String intercept(ActionInvocation invocation) throws Exception {
		_log = LogFactory.getLog(invocation.getAction().getClass());
		
    	_log.debug("#timeout check start");
    	SessionTimeoutManager timeoutManager;
    	
    	Object action = invocation.getAction();
    	if (action instanceof SessionTimeoutManager) {
    		timeoutManager = (SessionTimeoutManager) action;
    	}
    	else {
        	_log.debug("#timeout check end");
    		return invocation.invoke();
    	}
		
		//セッションタイムアウトのチェック
		if (timeoutManager.isSessionTimeout()) {
	    	_log.warn("#TimeOut Error");
			throw new TimeoutException("#TimeOut Error");
		}

		String result = invocation.invoke();
		
    	_log.debug("#timeout check end");
    	
    	return result;
	}
}
