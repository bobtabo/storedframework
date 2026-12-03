/*
 * Stored Framework
 * 
 * Copyright (C) 2006 Satoshi Nagashiba, All Rights Reserved.
 */
package org.stored.sample.web.action.lob;

/* $Id: SearchAction.java 395 2009-01-23 06:36:39Z nagashiba $ */

import java.util.List;

import org.apache.commons.beanutils.PropertyUtils;
import org.apache.commons.lang.ObjectUtils;
import org.apache.commons.lang.StringUtils;
import org.apache.struts2.config.Namespace;
import org.apache.struts2.config.Result;
import org.apache.struts2.config.Results;
import org.apache.struts2.dispatcher.ServletDispatcherResult;
import org.springframework.beans.factory.annotation.Autowired;
import org.stored.sample.entity.TestLob;
import org.stored.sample.exception.SampleException;
import org.stored.sample.service.TestLobService;
import org.stored.sample.util.PropertyUtilsWrapper;
import org.stored.sample.web.WebConstants;
import org.stored.sample.web.action.BaseActionSupport;
import org.stored.sample.web.bean.LobBean;

import com.opensymphony.xwork2.inject.Inject;

/**
 * 検索画面アクションクラスです。
 *
 * @author <a href="mailto:sato-vista@tbb.t-com.ne.jp">Satoshi Nagashiba</a>
 * @version $Revision: 395 $ $Date: 2009-01-23 15:36:39 +0900 $
 */
@Namespace(value = WebConstants.LOB_NAMESPACE)
@Results({
	@Result(name=WebConstants.RESULT_SUCCESS, value="/jsp/lob/search.jsp", type=ServletDispatcherResult.class),
	@Result(name=WebConstants.RESULT_CANCEL, value="/jsp/common/menu.jsp", type=ServletDispatcherResult.class),
	@Result(name="save", value="/jsp/lob/save.jsp", type=ServletDispatcherResult.class),
	@Result(name="update", value="/jsp/lob/update.jsp", type=ServletDispatcherResult.class),
	@Result(name="remove", value="/jsp/lob/remove.jsp", type=ServletDispatcherResult.class),
	@Result(name="page", value="/jsp/lob/search.jsp", type=ServletDispatcherResult.class)
})
public class SearchAction extends BaseActionSupport {

    /** シリアルバージョンID */
	private static final long serialVersionUID = 9044838039174423849L;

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
     * 検索アクションを処理します。
     * @return 指定された非HTTPリクエストを処理して、 対応する非HTTPレスポンスを生成します
     * （またはレスポンスを生成する他のWebコンポーネントにリクエストをフォワードします）。
     * @throws SampleException システム例外
     */
	@SuppressWarnings("unchecked")
	public String search() throws Exception {
		
		LobBean lobBean = (LobBean) getRequest().getSession().getAttribute("lobBean");
		PropertyUtilsWrapper.copyProperties(lobBean, lobBean);

		lobBean.setHoge(StringUtils.trimToNull(lobBean.getHoge()));
		
		List result = testLobService.find(lobBean);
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
    	getRequest().setAttribute("lobBean", new LobBean());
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
		Object lobBean = getRequest().getSession().getAttribute("lobBean");
		PropertyUtilsWrapper.copyProperties(lobBean, lobBean);

    	int index = Integer.parseInt(getRequest().getParameter("index"));
    	List list = (List) getRequest().getSession().getAttribute("list");
    	Object entity = list.get(index);

    	getRequest().setAttribute("testLob", entity);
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
		Object lobBean = getRequest().getSession().getAttribute("lobBean");
		PropertyUtilsWrapper.copyProperties(lobBean, lobBean);

		int index = Integer.parseInt(getRequest().getParameter("index"));
    	List list = (List) getRequest().getSession().getAttribute("list");

    	//LOBエンティティのインスタンスを作成し、改行コードを改行タグに置き換える
    	TestLob entity = new TestLob();
    	PropertyUtils.copyProperties(entity, list.get(index));
    	if (StringUtils.isNotEmpty(ObjectUtils.toString(entity.getHogeClob()))) {
        	entity.setHogeClob(entity.getHogeClob().toString().replaceAll("\r\n", "<br>"));
    	}

    	getRequest().setAttribute("testLob", entity);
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
		Object lob = getRequest().getSession().getAttribute("lobBean");
		PropertyUtilsWrapper.copyProperties(lob, lobBean);
		return super.page();
	}
}
