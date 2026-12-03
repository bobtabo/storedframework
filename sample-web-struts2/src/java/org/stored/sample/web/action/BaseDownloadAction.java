/*
 * Stored Framework
 * 
 * Copyright (C) 2006 Satoshi Nagashiba, All Rights Reserved.
 */
package org.stored.sample.web.action;

/* $Id: BaseDownloadAction.java 409 2009-01-23 06:51:48Z nagashiba $ */

import java.io.BufferedOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;

import org.stored.sample.exception.SampleException;
import org.stored.sample.io.Encode;
import org.stored.sample.web.WebConstants;

/**
 * ダウンロード機能を実装したアクションクラスです。
 *
 * @author <a href="mailto:sato-vista@tbb.t-com.ne.jp">Satoshi Nagashiba</a>
 * @version $Revision: 409 $ $Date: 2009-01-23 15:51:48 +0900 $
 */
public abstract class BaseDownloadAction extends BaseActionSupport implements Encode {

    /** シリアルバージョンID */
	private static final long serialVersionUID = 3191846786746295538L;

	/**
     * ファイルをダウンロードします。
     * @param mapping  このインスタンスを選択するために使用したActionMapping
     * @param form     存在するならば、このリクエストのためのActionForm Bean
     * @param request  処理しているHTTPリクエスト
     * @param response 処理しているHTTPレスポンス
     * @return 指定された非HTTPリクエストを処理して、 対応する非HTTPレスポンスを生成します
     * （またはレスポンスを生成する他のWebコンポーネントにリクエストをフォワードします）。
     * @throws SampleException システム例外
     */
	public String download() throws Exception {
    	getResponse().setContentType(getContentType());
    	getResponse().setHeader(WebConstants.HEADER_DISPOSITION, WebConstants.HEADER_VALUE  + encode(getDisplayFileName()));

		try {
			if (isFileOutput()) {
		    	InputStream fis = createDownloadFile(getServletContext().getRealPath(getDownloadFileName()));
				BufferedOutputStream fos = new BufferedOutputStream(getResponse().getOutputStream());
		        int i;
				while((i = fis.read()) != -1){
		        	fos.write(i);
		        }
				fis.close();
				fos.flush();
				fos.close();
			}
			else {
				createDownloadFile();
			}
        }
        catch (IOException e) {
        	throw new SampleException(e);
        }
        
        return null;
    }

    /**
     * 日本語の文字化け防止のエンコーディング
     * @param str 対象文字列
     * @return String 変換後の文字列
     * @throws Exception 例外
     */
    protected String encode(String str) throws Exception {
    	String result = null;
    	try {
    		if (str != null) {
    			result = URLEncoder.encode(str, UTF8);
    		}
        }
    	catch (UnsupportedEncodingException e) {
    		throw new SampleException(e);
    	}
    	return result;
    }

    /**
     * クライアントに送り返されるレスポンスのコンテントタイプを取得します。
     * @return クライアントに送り返されるレスポンスのコンテントタイプ
     */
    protected String getContentType() {
    	return WebConstants.CONTENT_TYPE_STREAM;
    }
    
    /**
     * ダウンロードファイルの出力有無を取得します。
     * @return 出力する場合は true を返します。
     */
    protected boolean isFileOutput() {
    	return false;
    }
    
    /**
     * ダウンロードファイル表示名を取得します。
     * @return ダウンロードファイル表示名
     */
    protected abstract String getDisplayFileName();
    
    /**
     * ダウンロードファイル名を取得します。
     * @return ダウンロードファイル名
     */
    protected String getDownloadFileName() {
    	return null;
    }
    
    /**
     * ダウンロードファイルを生成します。
     * @param filepath ダウンロードファイルパス
     * @return ダウンロードファイルの入力ストリーム
     * @throws IOException I/O例外
     */
    protected InputStream createDownloadFile(String filepath) throws IOException {
    	return null;
    }
    
    /**
     * ダウンロードファイルを生成します。
     * @throws IOException I/O例外
     */
    protected void createDownloadFile() throws IOException { }
}
