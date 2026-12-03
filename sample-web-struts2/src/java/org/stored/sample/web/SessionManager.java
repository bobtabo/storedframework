/*
 * Stored Framework
 * 
 * Copyright (C) 2006 Satoshi Nagashiba, All Rights Reserved.
 */
package org.stored.sample.web;

/* $Id: SessionManager.java 408 2009-01-23 06:51:27Z nagashiba $ */

import java.io.Serializable;
import java.util.HashMap;

/**
 * 常にセッションに保持する情報を管理するクラスです。
 *
 * @author <a href="mailto:sato-vista@tbb.t-com.ne.jp">Satoshi Nagashiba</a>
 * @version $Revision: 408 $ $Date: 2009-01-23 15:51:27 +0900 $
 */
public final class SessionManager implements Serializable {

    /** シリアルバージョンID */
	private static final long serialVersionUID = -768114977771427431L;

	/** セッション格納キー */
	public static final String ID = SessionManager.class.getName();
	
	/** セッション管理マップ */
	@SuppressWarnings("unchecked")
	private HashMap sessionMap = null;

	/**
	 * コンストラクタ 
	 */
	@SuppressWarnings("unchecked")
	public SessionManager() {
		super();
		this.sessionMap = new HashMap();
	}

	/**
	 * セッションデータ設定
	 * @param key キー
	 * @param value オブジェクト
	 */
	@SuppressWarnings("unchecked")
	public void setAttribute(String key, Object value) {
		this.sessionMap.put(key, value);
	}

	/**
	 * セッションデータ取得
	 * @param key キー
	 * @return オブジェクト
	 */
	public Object getAttribute(String key) {
		return this.sessionMap.get(key);
	}
	
	/**
	 * セッションデータ削除
	 * @param key キー
	 */
	public void removeAttribute(String key) {
		this.sessionMap.remove(key);
	}
	
	/**
	 * クリア
	 */
	public void clear() {
		sessionMap.clear();
	}
}
