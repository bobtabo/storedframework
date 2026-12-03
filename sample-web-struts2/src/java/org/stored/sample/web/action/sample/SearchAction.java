/*
 * Stored Framework
 * 
 * Copyright (C) 2006 Satoshi Nagashiba, All Rights Reserved.
 */
package org.stored.sample.web.action.sample;

/* $Id: SearchAction.java 392 2009-01-21 10:13:06Z nagashiba $ */

import java.io.IOException;
import java.util.List;

import org.apache.commons.lang.StringUtils;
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
import org.stored.sample.io.report.ReportGenerator;
import org.stored.sample.service.TestTableService;
import org.stored.sample.util.PropertyUtilsWrapper;
import org.stored.sample.web.WebConstants;
import org.stored.sample.web.action.BaseDownloadAction;
import org.stored.sample.web.bean.SampleInputBean;
import org.stored.sample.web.report.SampleReportGenerator;

import com.opensymphony.xwork2.inject.Inject;
import com.opensymphony.xwork2.validator.annotations.RequiredStringValidator;

/**
 * 検索画面アクションクラスです。
 *
 * @author <a href="mailto:sato-vista@tbb.t-com.ne.jp">Satoshi Nagashiba</a>
 * @version $Revision: 392 $ $Date: 2009-01-21 19:13:06 +0900 $
 */
@ParentPackage(value = WebConstants.STORED_TOKEN_PACKAGE)
@Namespace(value = WebConstants.SAMPLE_NAMESPACE)
@Results({
	@Result(name=WebConstants.RESULT_INPUT, value="/jsp/sample/search.jsp", type=ServletDispatcherResult.class),
	@Result(name=WebConstants.RESULT_SUCCESS, value="/jsp/sample/search.jsp", type=ServletDispatcherResult.class),
	@Result(name=WebConstants.RESULT_CANCEL, value="/jsp/common/menu.jsp", type=ServletDispatcherResult.class),
	@Result(name="update", value="/jsp/sample/update.jsp", type=ServletDispatcherResult.class),
	@Result(name="remove", value="/jsp/sample/remove.jsp", type=ServletDispatcherResult.class),
	@Result(name="page", value="/jsp/sample/search.jsp", type=ServletDispatcherResult.class)
})
public class SearchAction extends BaseDownloadAction {
	
	/** シリアルバージョンID */
	private static final long serialVersionUID = -7311481437989539417L;

	/** このクラスで発生した実行状況をログに記録するためのオブジェクトです。 */
    private static final Log _log = LogFactory.getLog(SearchAction.class);

    /** テストテーブル情報サービス */
    @Autowired(required = true)
    private TestTableService testTableService;

    @Inject(required = true)
    private SampleInputBean sampleInputBean;
    
//    public SampleInputBean getSampleInputBean() {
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
     * 検索アクションを処理します。
     * @return 指定された非HTTPリクエストを処理して、 対応する非HTTPレスポンスを生成します
     * （またはレスポンスを生成する他のWebコンポーネントにリクエストをフォワードします）。
     * @throws SampleException システム例外
     */
	@SuppressWarnings("unchecked")
	public String search() throws Exception {
		
		TestTable testTable = new TestTable();
		PropertyUtilsWrapper.copyProperties(testTable, sampleInputBean);
		
		testTable.setHoge1(StringUtils.trimToNull(sampleInputBean.getHoge1()));
		testTable.setHoge2(StringUtils.trimToNull(sampleInputBean.getHoge2()));
		testTable.setHoge3(StringUtils.trimToNull(sampleInputBean.getHoge3()));
		
		List result = null;
		
		String process = sampleInputBean.getProcess();
		String dbType = getServletContext().getAttribute("dbType").toString();
		
		if ("oracle".equals(dbType)) {
			if (WebConstants.FIND_PROCESS_STRUCT_ORACLE.equals(process)) {
				result = testTableService.findByStruct(testTable);
			}
			else if (WebConstants.FIND_PROCESS_SQLDATA_ORACLE.equals(process)) {
				result = testTableService.findBySQLData(testTable);
			}
			else if (WebConstants.FIND_PROCESS_ARRAY_ORACLE.equals(process)) {
				result = testTableService.findByVArray(testTable);
			}
			else if (WebConstants.FIND_PROCESS_TABLE_ORACLE.equals(process)) {
				result = testTableService.findByTable(testTable);
			}
			else if (WebConstants.FIND_PROCESS_VARCHAR_ORACLE.equals(process)) {
				result = testTableService.findByVarChar(testTable);
			}
		}
		else {
			if (WebConstants.FIND_PROCESS_ARRAY.equals(process)) {
				result = testTableService.findByVArray(testTable);
			}
			else if (WebConstants.FIND_PROCESS_VARCHAR.equals(process)) {
				result = testTableService.findByVarChar(testTable);
			}
		}
		
		getSession().setAttribute("LIST", result);

    	return SUCCESS;
    }

	/**
	 * 登録アクションを処理します。
     * @return 指定された非HTTPリクエストを処理して、 対応する非HTTPレスポンスを生成します
     * （またはレスポンスを生成する他のWebコンポーネントにリクエストをフォワードします）。
     * @throws SampleException システム例外
	 */
	@RequiredStringValidator(
			fieldName = "sampleInputBean.hoge1,sampleInputBean.hoge2,sampleInputBean.hoge3", 
			message = "", 
			key = "errors.requiredstring")
	public String save() throws Exception {
		_log.info("save");
		
		testTableService.save(sampleInputBean);
		getRequest().getSession().setAttribute("list", testTableService.findByStruct(new TestTable()));

    	return SUCCESS;
    }
    
    /**
     * 更新アクションを処理します。
     * @return 指定された非HTTPリクエストを処理して、 対応する非HTTPレスポンスを生成します
     * （またはレスポンスを生成する他のWebコンポーネントにリクエストをフォワードします）。
     * @throws SampleException システム例外
     */
	@SuppressWarnings("unchecked")
	public String update() throws Exception {
		Object searchBean = getRequest().getSession().getAttribute("searchBean");
		PropertyUtilsWrapper.copyProperties(searchBean, sampleInputBean);

    	int index = Integer.parseInt(getRequest().getParameter("index"));
    	List list = (List) getRequest().getSession().getAttribute("list");
    	getRequest().setAttribute("testTable", list.get(index));

    	return SUCCESS;
    }
    
    /**
     * 削除アクションを処理します。
     * @return 指定された非HTTPリクエストを処理して、 対応する非HTTPレスポンスを生成します
     * （またはレスポンスを生成する他のWebコンポーネントにリクエストをフォワードします）。
     * @throws SampleException システム例外
     */
	@SuppressWarnings("unchecked")
	public String remove() throws Exception {
		Object searchBean = getRequest().getSession().getAttribute("searchBean");
		PropertyUtilsWrapper.copyProperties(searchBean, sampleInputBean);

		int index = Integer.parseInt(getRequest().getParameter("index"));
    	List list = (List) getRequest().getSession().getAttribute("list");
    	getRequest().setAttribute("testTable", list.get(index));

    	return SUCCESS;
    }
    
    /**
     * {@inheritDoc}
     */
	@Override
	public String cancel() throws Exception {
		getSession().removeAttribute("LIST");
    	return super.cancel();
    }
	
    /**
     * {@inheritDoc}
     */
	@Override
	protected String getDisplayFileName() {
		return "ほげ.txt";
	}

    /**
     * {@inheritDoc}
     */
	@Override
	@SuppressWarnings("unchecked")
    protected void createDownloadFile() throws IOException {
    	ReportGenerator genetator = new SampleReportGenerator();
    	List list = (List) getSession().getAttribute("LIST");
		genetator.generate(getResponse().getOutputStream(), list);
	}

    /**
     * {@inheritDoc}
     */
	@Override
	public String page() throws Exception {
		Object searchBean = getRequest().getSession().getAttribute("searchBean");
		PropertyUtilsWrapper.copyProperties(searchBean, sampleInputBean);
		return super.page();
	}
}
