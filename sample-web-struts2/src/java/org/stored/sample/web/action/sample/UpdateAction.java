/*
 * Stored Framework
 * 
 * Copyright (C) 2006 Satoshi Nagashiba, All Rights Reserved.
 */
package org.stored.sample.web.action.sample;

/* $Id: UpdateAction.java 392 2009-01-21 10:13:06Z nagashiba $ */

import java.util.Iterator;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.struts2.config.Namespace;
import org.apache.struts2.config.ParentPackage;
import org.apache.struts2.config.Result;
import org.apache.struts2.config.Results;
import org.apache.struts2.dispatcher.ServletDispatcherResult;
import org.springframework.beans.factory.annotation.Autowired;
import org.stored.sample.entity.TestTable;
import org.stored.sample.exception.SampleException;
import org.stored.sample.service.TestTableService;
import org.stored.sample.util.PropertyUtilsWrapper;
import org.stored.sample.web.WebConstants;
import org.stored.sample.web.action.BaseActionSupport;
import org.stored.sample.web.bean.SampleInputBean;

import com.opensymphony.xwork2.inject.Inject;
import com.opensymphony.xwork2.validator.annotations.RequiredStringValidator;
import com.opensymphony.xwork2.validator.annotations.Validations;

/**
 * 更新画面のアクションクラスです。
 *
 * @author <a href="mailto:sato-vista@tbb.t-com.ne.jp">Satoshi Nagashiba</a>
 * @version $Revision: 392 $ $Date: 2009-01-21 19:13:06 +0900 $
 */
@ParentPackage(value = WebConstants.STORED_TOKEN_PACKAGE)
@Namespace(value = WebConstants.SAMPLE_NAMESPACE)
@Results({
	@Result(name=WebConstants.RESULT_INPUT, value="/jsp/sample/search.jsp", type=ServletDispatcherResult.class),
	@Result(name=WebConstants.RESULT_SUCCESS, value="/jsp/sample/search.jsp", type=ServletDispatcherResult.class),
	@Result(name=WebConstants.RESULT_CANCEL, value="/jsp/sample/search.jsp", type=ServletDispatcherResult.class)
})
@Validations
public class UpdateAction extends BaseActionSupport {

	/** シリアルバージョンID */
	private static final long serialVersionUID = 8582266465784932425L;

	/** このクラスで発生した実行状況をログに記録するためのオブジェクトです。 */
    private static final Log _log = LogFactory.getLog(UpdateAction.class);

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
	 * 更新アクションを処理します。
     * @return 指定された非HTTPリクエストを処理して、 対応する非HTTPレスポンスを生成します
     * （またはレスポンスを生成する他のWebコンポーネントにリクエストをフォワードします）。
     * @throws SampleException システム例外
	 */
	@SuppressWarnings("unchecked")
	@RequiredStringValidator(
			fieldName = "sampleInputBean.hoge1,sampleInputBean.hoge2,sampleInputBean.hoge3", 
			message = "", 
			key = "errors.requiredstring")
	public String success() throws Exception {

		TestTable testTable = new TestTable();
		PropertyUtilsWrapper.copyProperties(testTable, sampleInputBean);
		testTable.setId(new Integer(getRequest().getParameter("id")));

		List list = (List) getRequest().getSession().getAttribute("list");
		for (Iterator it = list.iterator(); it.hasNext();) {
			TestTable entity = (TestTable) it.next();
			if (testTable.getId().intValue() == entity.getId().intValue()) {
				testTable.setCreateDate(entity.getCreateDate());
				break;
			}
		}
		
		testTableService.update(testTable);
		getRequest().getSession(false).setAttribute("list", testTableService.findByStruct(new TestTable()));

		return SUCCESS;
	}
}
