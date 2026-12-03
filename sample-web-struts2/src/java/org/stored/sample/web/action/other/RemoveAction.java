/*
 * Stored Framework
 * 
 * Copyright (C) 2006 Satoshi Nagashiba, All Rights Reserved.
 */
package org.stored.sample.web.action.other;

/* $Id: RemoveAction.java 395 2009-01-23 06:36:39Z nagashiba $ */

import org.apache.struts2.config.Namespace;
import org.apache.struts2.config.Result;
import org.apache.struts2.config.Results;
import org.apache.struts2.dispatcher.ServletDispatcherResult;
import org.springframework.beans.factory.annotation.Autowired;
import org.stored.sample.entity.Othertable;
import org.stored.sample.exception.SampleException;
import org.stored.sample.service.TestOtherOracleService;
import org.stored.sample.util.PropertyUtilsWrapper;
import org.stored.sample.web.WebConstants;

/**
 * 削除画面アクションクラスです。
 *
 * @author <a href="mailto:sato-vista@tbb.t-com.ne.jp">Satoshi Nagashiba</a>
 * @version $Revision: 395 $ $Date: 2009-01-23 15:36:39 +0900 $
 */
@Namespace(value = WebConstants.OTHER_NAMESPACE)
@Results({
	@Result(name=WebConstants.RESULT_SUCCESS, value="/jsp/other/search.jsp", type=ServletDispatcherResult.class),
	@Result(name=WebConstants.RESULT_CANCEL, value="/jsp/other/search.jsp", type=ServletDispatcherResult.class),
	@Result(name="download", value="/jsp/other/remove.jsp", type=ServletDispatcherResult.class)
})
public class RemoveAction extends BaseOtherAction {

	/** シリアルバージョンID */
	private static final long serialVersionUID = -3930585119735161271L;

	/** その他データ型テーブル情報サービス */
	@Autowired(required = true)
    private TestOtherOracleService testOtherOracleService;

	/**
	 * 削除アクションを処理します。
     * @return 指定された非HTTPリクエストを処理して、 対応する非HTTPレスポンスを生成します
     * （またはレスポンスを生成する他のWebコンポーネントにリクエストをフォワードします）。
     * @throws SampleException システム例外
	 */
	public String remove() throws Exception {
		Othertable entity = (Othertable) getEntity();
		PropertyUtilsWrapper.copyProperties(entity, getOtherInputBean());
		entity.setId(new Integer(getRequest().getParameter("id")));
		
		testOtherOracleService.delete(entity);
		getRequest().getSession().setAttribute("list", testOtherOracleService.find(getEntity()));

		return SUCCESS;
	}
}
