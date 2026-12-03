/*
 * Stored Framework
 * 
 * Copyright (C) 2006 Satoshi Nagashiba, All Rights Reserved.
 */
package org.stored.sample.web;

import com.opensymphony.xwork2.Action;

/* $Id: WebConstants.java 408 2009-01-23 06:51:27Z nagashiba $ */

/**
 * システム定数定義<BR>
 * 
 * @author <a href="mailto:sato-vista@tbb.t-com.ne.jp">Satoshi Nagashiba</a>
 * @version $Revision: 408 $ $Date: 2009-01-23 15:51:27 +0900 $
 */
public class WebConstants {
//
//	/** フォワード先 */
//	public static final String FORWARD_SUCCESS	= "success";
	/** フォワード先 - エラー時 */
	public static final String FORWARD_FAIL		= "fail";
	
	/** 検索方法 - オブジェクト型[STRUCT] */
	public static final String FIND_PROCESS_STRUCT_ORACLE = "オブジェクト型[STRUCT]";
	/** 検索方法 - オブジェクト型[SQLData] */
	public static final String FIND_PROCESS_SQLDATA_ORACLE = "オブジェクト型[SQLData]";
	/** 検索方法 - VARRAY型 */
	public static final String FIND_PROCESS_ARRAY_ORACLE = "VARRAY型";
	/** 検索方法 - TABLE型 */
	public static final String FIND_PROCESS_TABLE_ORACLE = "TABLE型";
	/** 検索方法 - VARCHAR2 */
	public static final String FIND_PROCESS_VARCHAR_ORACLE = "VARCHAR2";
	
	/** 検索方法 - VARRAY型 */
	public static final String FIND_PROCESS_ARRAY = "ARRAY型";
	/** 検索方法 - VARCHAR2 */
	public static final String FIND_PROCESS_VARCHAR = "VARCHAR";
	
	/** クライアントに送り返されるレスポンスのコンテントタイプ - バイナリデータ */
	public static final String CONTENT_TYPE_STREAM = "application/octet-stream";
	/** レスポンスヘッダ名称 */
	public static final String HEADER_DISPOSITION = "Content-Disposition";
	/** レスポンスヘッダへ追加する値 */
	public static final String HEADER_VALUE = "attachment; filename=";
	


	/** ネームスペースであることを意味します */
	public static final String COMMON_NAMESPACE = "/common";

	/** ネームスペースであることを意味します */
	public static final String SAMPLE_NAMESPACE = "/sample";

	/** ネームスペースであることを意味します */
	public static final String LOB_NAMESPACE = "/lob";

	/** ネームスペースであることを意味します */
	public static final String OTHER_NAMESPACE = "/other";

	/** アクションの戻り値が success であることを意味します */
	public static final String RESULT_SUCCESS = Action.SUCCESS;
	
	/** アクションの戻り値が input であることを意味します */
	public static final String RESULT_INPUT = Action.INPUT;
	
	/** アクションの戻り値が add であることを意味します */
	public static final String RESULT_ADD = "add";
	
	/** アクションの戻り値が modify であることを意味します */
	public static final String RESULT_MODIFY = "modify";
	
	/** アクションの戻り値が remove であることを意味します */
	public static final String RESULT_REMOVE = "remove";
	
	/** アクションの戻り値が regist であることを意味します */
	public static final String RESULT_REGIST = "save";
	
	/** アクションの戻り値が update であることを意味します */
	public static final String RESULT_UPDATE = "update";

	/** フォワード先 - 戻る */
	public static final String RESULT_CANCEL = "cancel";
	
	/** フレームワークのデフォルトパッケージであることを意味します */
	public static final String STORED_DEFAULT_PACKAGE = "stored-default";
	
	/** フレームワークのトークンパッケージであることを意味します */
	public static final String STORED_TOKEN_PACKAGE = "stored-default-token";
}
