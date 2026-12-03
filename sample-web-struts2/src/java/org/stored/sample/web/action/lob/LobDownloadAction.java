/*
 * Stored Framework
 * 
 * Copyright (C) 2006 Satoshi Nagashiba, All Rights Reserved.
 */
package org.stored.sample.web.action.lob;

/* $Id: LobDownloadAction.java 386 2009-01-21 08:01:22Z nagashiba $ */

import java.io.IOException;
import java.io.InputStream;
import java.util.List;

import org.stored.sample.entity.TestLob;
import org.stored.sample.exception.SampleException;
import org.stored.sample.web.action.BaseDownloadAction;

/**
 * ファイルのダウンロードを行う為の抽象クラスです。
 * 
 * @author <a href="mailto:sato-vista@tbb.t-com.ne.jp">Satoshi Nagashiba</a>
 * @version $Revision: 386 $ $Date: 2009-01-21 17:01:22 +0900 $
 */
public abstract class LobDownloadAction extends BaseDownloadAction {

	/** シリアルバージョンID */
	private static final long serialVersionUID = 5054516108636028348L;

	/**
     * {@inheritDoc}
     */
	@Override
	@SuppressWarnings("unchecked")
    protected InputStream createDownloadFile(String filepath) throws IOException {
    	int index = Integer.parseInt(getRequest().getParameter("index"));
    	List list = (List) getRequest().getSession().getAttribute("list");
    	TestLob testLob = (TestLob) list.get(index);
    	try {
    		return getInputStream(testLob.getId());
    	}
    	catch (SampleException e) {
    		throw new RuntimeException(e);
    	}
    }
	
    /**
     * {@inheritDoc}
     */
	@Override
	@SuppressWarnings("unchecked")
	protected String getDisplayFileName() {
    	int index = Integer.parseInt(getRequest().getParameter("index"));
    	List list = (List) getRequest().getSession().getAttribute("list");
    	TestLob testLob = (TestLob) list.get(index);
		return testLob.getHoge();
	}
	
    /**
     * {@inheritDoc}
     */
	@Override
	protected String getDownloadFileName() {
		return getDisplayFileName();
	}
	
    /**
     * {@inheritDoc}
     */
	@Override
	protected boolean isFileOutput() {
		return true;
	}

	/**
     * 入力ストリームを取得します。
     * @param id ID
     * @return 入力ストリーム
     * @throws SampleException 一般例外
     */
    protected abstract InputStream getInputStream(Integer id) throws SampleException;
}
