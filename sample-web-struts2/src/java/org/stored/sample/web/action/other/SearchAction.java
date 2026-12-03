/*
 * Stored Framework
 * 
 * Copyright (C) 2006 Satoshi Nagashiba, All Rights Reserved.
 */
package org.stored.sample.web.action.other;

/* $Id: SearchAction.java 395 2009-01-23 06:36:39Z nagashiba $ */

import java.util.List;

import org.apache.struts2.config.Namespace;
import org.apache.struts2.config.Result;
import org.apache.struts2.config.Results;
import org.apache.struts2.dispatcher.ServletDispatcherResult;
import org.springframework.beans.factory.annotation.Autowired;
import org.stored.sample.exception.SampleException;
import org.stored.sample.service.TestOtherOracleService;
import org.stored.sample.util.PropertyUtilsWrapper;
import org.stored.sample.web.WebConstants;

/**
 * 検索画面アクションクラスです。
 *
 * @author <a href="mailto:sato-vista@tbb.t-com.ne.jp">Satoshi Nagashiba</a>
 * @version $Revision: 395 $ $Date: 2009-01-23 15:36:39 +0900 $
 */
@Namespace(value = WebConstants.OTHER_NAMESPACE)
@Results({
	@Result(name=WebConstants.RESULT_SUCCESS, value="/jsp/other/search.jsp", type=ServletDispatcherResult.class),
	@Result(name=WebConstants.RESULT_CANCEL, value="/jsp/other/menu.jsp", type=ServletDispatcherResult.class),
	@Result(name="save", value="/jsp/other/save.jsp", type=ServletDispatcherResult.class),
	@Result(name="update", value="/jsp/other/update.jsp", type=ServletDispatcherResult.class),
	@Result(name="remove", value="/jsp/other/remove.jsp", type=ServletDispatcherResult.class),
	@Result(name="page", value="/jsp/other/search.jsp", type=ServletDispatcherResult.class)
})
public class SearchAction extends BaseOtherAction {

	/** シリアルバージョンID */
	private static final long serialVersionUID = 5189036609510047885L;
	/** その他データ型テーブル情報サービス */

	@Autowired(required = true)
    private TestOtherOracleService testOtherOracleService;
    
    /**
     * 検索アクションを処理します。
     * @return 指定された非HTTPリクエストを処理して、 対応する非HTTPレスポンスを生成します
     * （またはレスポンスを生成する他のWebコンポーネントにリクエストをフォワードします）。
     * @throws SampleException システム例外
     */
	@SuppressWarnings("unchecked")
	public String search() throws Exception {
		Object entity = getEntity();
		
		List result = testOtherOracleService.find(entity);
		getRequest().getSession().setAttribute("list", result);
		
    	return SUCCESS;
    }

	/**
	 * 登録アクションを処理します。
     * @return 指定された非HTTPリクエストを処理して、 対応する非HTTPレスポンスを生成します
     * （またはレスポンスを生成する他のWebコンポーネントにリクエストをフォワードします）。
     * @throws SampleException システム例外
	 */
	public String save() throws Exception {
    	getRequest().setAttribute("otherBean", getEntity());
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
//		Object lobBean = getRequest().getSession().getAttribute("lobBean");
//		PropertyUtilsWrapper.copyProperties(((DynaValidatorActionForm) form).getMap(), lobBean);

    	int index = Integer.parseInt(getRequest().getParameter("index"));
    	List list = (List) getRequest().getSession().getAttribute("list");
    	Object entity = list.get(index);

    	getRequest().setAttribute("otherBean", entity);
    	getRequest().setAttribute("index", String.valueOf(index));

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
//		Object lobBean = getRequest().getSession().getAttribute("lobBean");
//		PropertyUtilsWrapper.copyProperties(((DynaValidatorActionForm) form).getMap(), lobBean);

		int index = Integer.parseInt(getRequest().getParameter("index"));
    	List list = (List) getRequest().getSession().getAttribute("list");

    	getRequest().setAttribute("otherBean", list.get(index));
    	getRequest().setAttribute("index", String.valueOf(index));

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
	public String page() throws Exception {
		Object entity = getRequest().getSession().getAttribute("otherBean");
		PropertyUtilsWrapper.copyProperties(entity, getOtherInputBean());
		return super.page();
	}
}
