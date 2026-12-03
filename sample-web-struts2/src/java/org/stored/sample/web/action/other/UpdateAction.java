/*
 * Stored Framework
 * 
 * Copyright (C) 2006 Satoshi Nagashiba, All Rights Reserved.
 */
package org.stored.sample.web.action.other;

/* $Id: UpdateAction.java 395 2009-01-23 06:36:39Z nagashiba $ */

import java.util.Iterator;
import java.util.List;

import org.apache.commons.beanutils.PropertyUtils;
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
 * 更新画面のアクションクラスです。
 *
 * @author <a href="mailto:sato-vista@tbb.t-com.ne.jp">Satoshi Nagashiba</a>
 * @version $Revision: 395 $ $Date: 2009-01-23 15:36:39 +0900 $
 */
@Namespace(value = WebConstants.OTHER_NAMESPACE)
@Results({
	@Result(name=WebConstants.RESULT_SUCCESS, value="/jsp/other/search.jsp", type=ServletDispatcherResult.class),
	@Result(name=WebConstants.RESULT_CANCEL, value="/jsp/other/search.jsp", type=ServletDispatcherResult.class),
	@Result(name="download", value="/jsp/other/update.jsp", type=ServletDispatcherResult.class)
})
public class UpdateAction extends BaseOtherAction {

	/** シリアルバージョンID */
	private static final long serialVersionUID = -4938395207803902295L;

	/** その他データ型テーブル情報サービス */
	@Autowired(required = true)
    private TestOtherOracleService testOtherOracleService;
    
	/**
	 * 更新アクションを処理します。
     * @return 指定された非HTTPリクエストを処理して、 対応する非HTTPレスポンスを生成します
     * （またはレスポンスを生成する他のWebコンポーネントにリクエストをフォワードします）。
     * @throws SampleException システム例外
	 */
	@SuppressWarnings("unchecked")
	public String update() throws Exception {

		Othertable entity = (Othertable) getEntity();
		PropertyUtilsWrapper.copyProperties(entity, getOtherInputBean());
		entity.setId(new Integer(getRequest().getParameter("id")));

		List list = (List) getRequest().getSession().getAttribute("list");
		for (Iterator it = list.iterator(); it.hasNext();) {
			Othertable table = (Othertable) it.next();
			if (entity.getId().intValue() == table.getId().intValue()) {
				PropertyUtils.copyProperties(entity, table);
				break;
			}
		}
		
//		if (testLob.getHogeBlob() == null) {
//			Object object = ((DynaValidatorActionForm) form).get("upload");
//			if (object != null) {
//				FormFile formFile = (FormFile) object;
//				testLob.setHogeBlob(formFile.getFileData());
//				testLob.setHoge(formFile.getFileName());
//			}
//		}
//		testLob.setHogeClob(((DynaValidatorActionForm) form).getString("hogeClob"));
		
		testOtherOracleService.update(entity);
		getRequest().getSession(false).setAttribute("list", testOtherOracleService.find(getEntity()));

		return SUCCESS;
	}
}
