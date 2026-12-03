/*
 * Stored Framework
 * 
 * Copyright (C) 2006 Satoshi Nagashiba, All Rights Reserved.
 */
package org.stored.sample.web.action.sample;

/* $Id: RemoveAction.java 395 2009-01-23 06:36:39Z nagashiba $ */

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.struts2.config.Namespace;
import org.apache.struts2.config.Result;
import org.apache.struts2.config.Results;
import org.apache.struts2.dispatcher.ServletDispatcherResult;
import org.springframework.beans.factory.annotation.Autowired;
import org.stored.sample.entity.TestTable;
import org.stored.sample.exception.SampleException;
import org.stored.sample.service.TestTableService;
import org.stored.sample.web.WebConstants;
import org.stored.sample.web.action.BaseActionSupport;
import org.stored.sample.web.bean.SampleInputBean;

import com.opensymphony.xwork2.inject.Inject;

/**
 * 削除画面アクションクラスです。
 * 
 * @author <a href="mailto:sato-vista@tbb.t-com.ne.jp">Satoshi Nagashiba</a>
 * @version $Revision: 395 $ $Date: 2009-01-23 15:36:39 +0900 $
 */
@Namespace(value = WebConstants.SAMPLE_NAMESPACE)
@Results({
	@Result(name=WebConstants.RESULT_SUCCESS, value="/jsp/sample/search.jsp", type=ServletDispatcherResult.class),
	@Result(name=WebConstants.RESULT_CANCEL, value="/jsp/sample/search.jsp", type=ServletDispatcherResult.class)
})
public class RemoveAction extends BaseActionSupport {
	
	/** シリアルバージョンID */
	private static final long serialVersionUID = -5261836853327185079L;

	/** このクラスで発生した実行状況をログに記録するためのオブジェクトです。 */
    private static final Log _log = LogFactory.getLog(RemoveAction.class);

    /** テストテーブル情報サービス */
    @Autowired(required = true)
    private TestTableService testTableService;

    @Inject(required = true)
    private SampleInputBean sampleInputBean;

//	public SampleInputBean getSampleInputBean() {
//		return sampleInputBean;
//	}
//
//	public void setSampleInputBean(SampleInputBean sampleInputBean) {
//		this.sampleInputBean = sampleInputBean;
//	}

	/**
	 * アクションの初期処理を行います。
	 * @throws Exception 例外
	 */
	public void prepare() throws Exception {
		if (testTableService == null) {
			_log.warn("testTableService == null");
		}
		if (sampleInputBean == null) {
			_log.warn("sampleInputBean == null");
		}
	}

	/**
	 * 削除アクションを処理します。
     * @return 指定された非HTTPリクエストを処理して、 対応する非HTTPレスポンスを生成します
     * （またはレスポンスを生成する他のWebコンポーネントにリクエストをフォワードします）。
     * @throws SampleException システム例外
	 */
	public String success() throws Exception {

		TestTable testTable = new TestTable();
		testTable.setId(new Integer(getRequest().getParameter("id")));
		testTable.setHoge1(sampleInputBean.getHoge1());
		testTable.setHoge2(sampleInputBean.getHoge2());
		testTable.setHoge3(sampleInputBean.getHoge3());
		
		testTableService.delete(testTable);
		getRequest().getSession().setAttribute("list", testTableService.findByStruct(new TestTable()));
		
		return SUCCESS;
	}
}
