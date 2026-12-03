/*
 * Stored Framework
 * 
 * Copyright (C) 2006 Satoshi Nagashiba, All Rights Reserved.
 */
package org.stored.sample.web.action.lob;

/* $Id: RemoveAction.java 395 2009-01-23 06:36:39Z nagashiba $ */

import java.io.ByteArrayInputStream;
import java.io.InputStream;

import org.apache.struts2.config.Namespace;
import org.apache.struts2.config.Result;
import org.apache.struts2.config.Results;
import org.apache.struts2.dispatcher.ServletDispatcherResult;
import org.springframework.beans.factory.annotation.Autowired;
import org.stored.sample.entity.TestLob;
import org.stored.sample.exception.SampleException;
import org.stored.sample.service.TestLobService;
import org.stored.sample.web.WebConstants;
import org.stored.sample.web.bean.LobBean;

import com.opensymphony.xwork2.inject.Inject;

/**
 * 削除画面アクションクラスです。
 * 
 * @author <a href="mailto:sato-vista@tbb.t-com.ne.jp">Satoshi Nagashiba</a>
 * @version $Revision: 395 $ $Date: 2009-01-23 15:36:39 +0900 $
 */
@Namespace(value = WebConstants.LOB_NAMESPACE)
@Results({
	@Result(name=WebConstants.RESULT_SUCCESS, value="/jsp/lob/remove.jsp", type=ServletDispatcherResult.class),
	@Result(name=WebConstants.RESULT_CANCEL, value="/jsp/lob/search.jsp", type=ServletDispatcherResult.class),
	@Result(name="download", value="/jsp/lob/remove.jsp", type=ServletDispatcherResult.class)
})
public class RemoveAction extends LobDownloadAction {

	/** シリアルバージョンID */
	private static final long serialVersionUID = -356137221126869246L;

	/** テストロブテーブル情報サービス */
	@Autowired(required = true)
    private TestLobService testLobService;

    @Inject(required = true)
    private LobBean lobBean;

//	public LobBean getLobBean() {
//		return lobBean;
//	}
//
//	public void setLobBean(LobBean lobBean) {
//		this.lobBean = lobBean;
//	}

	/**
	 * アクションの初期処理を行います。
	 * @throws Exception 例外
	 */
	public void prepare() throws Exception { }
	
	/**
	 * 削除アクションを処理します。
     * @return 指定された非HTTPリクエストを処理して、 対応する非HTTPレスポンスを生成します
     * （またはレスポンスを生成する他のWebコンポーネントにリクエストをフォワードします）。
     * @throws SampleException システム例外
	 */
	public String remove() throws Exception {

		TestLob testLob = new TestLob();
		testLob.setId(new Integer(getRequest().getParameter("id")));
		testLob.setHoge(lobBean.getHoge());
		
		testLobService.delete(testLob);
		getRequest().getSession().setAttribute("list", testLobService.find(new TestLob()));

		return SUCCESS;
	}

    /**
     * {@inheritDoc}
     */
	@Override
    protected InputStream getInputStream(Integer id) throws SampleException {
		TestLob result = testLobService.findById(id);
		return new ByteArrayInputStream(result.getHogeBlob());
    }
}
