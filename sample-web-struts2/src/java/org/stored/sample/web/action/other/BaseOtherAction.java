/*
 * Stored Framework
 * 
 * Copyright (C) 2006 Satoshi Nagashiba, All Rights Reserved.
 */
package org.stored.sample.web.action.other;

/* $Id: BaseOtherAction.java 392 2009-01-21 10:13:06Z nagashiba $ */

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.stored.sample.entity.TestBfile;
import org.stored.sample.entity.TestBinaryDouble;
import org.stored.sample.entity.TestBinaryFloat;
import org.stored.sample.entity.TestDatetime;
import org.stored.sample.entity.TestFloat;
import org.stored.sample.entity.TestLong;
import org.stored.sample.entity.TestMlslabel;
import org.stored.sample.entity.TestNchar;
import org.stored.sample.entity.TestNvarchar2;
import org.stored.sample.entity.TestRaw;
import org.stored.sample.entity.TestRowid;
import org.stored.sample.entity.TestXmltype;
import org.stored.sample.util.PropertyUtilsWrapper;
import org.stored.sample.web.action.BaseActionSupport;
import org.stored.sample.web.bean.OtherInputBean;

import com.opensymphony.xwork2.inject.Inject;

/**
 * その他データ型の基本アクションクラスです。
 *
 * @author <a href="mailto:sato-vista@tbb.t-com.ne.jp">Satoshi Nagashiba</a>
 * @version $Revision: 392 $ $Date: 2009-01-21 19:13:06 +0900 $
 */
public class BaseOtherAction extends BaseActionSupport {

	/** シリアルバージョンID */
	private static final long serialVersionUID = -5075646509102883289L;

	/** このクラスで発生した実行状況をログに記録するためのオブジェクトです。 */
    private static final Log _log = LogFactory.getLog(BaseOtherAction.class);

	@Inject(required = true)
    private OtherInputBean otherInputBean;

	public OtherInputBean getOtherInputBean() {
		return otherInputBean;
	}

//	public void setOtherInputBean(OtherInputBean bean) {
//		this.otherInputBean = bean;
//	}
    
	/**
	 * アクションの初期処理を行います。
	 * @throws Exception 例外
	 */
	public void prepare() throws Exception {
		if (otherInputBean == null) {
			_log.warn("otherInputBean == null");
		}
	}

    /**
     * エンティティを取得します。
     * @return エンティティ
     */
    protected Object getEntity() {
    	String dataType = getRequest().getSession().getAttribute("datatype").toString();
    	Object entity = null;
    	if ("bfile".equals(dataType)) {
    		entity = new TestBfile();
    	}
    	else if ("bdouble".equals(dataType)) {
    		entity = new TestBinaryDouble();
    	}
    	else if ("bfloat".equals(dataType)) {
    		entity = new TestBinaryFloat();
    	}
    	else if ("datetime".equals(dataType)) {
    		entity = new TestDatetime();
    	}
    	else if ("orafloat".equals(dataType)) {
    		entity = new TestFloat();
    	}
    	else if ("oralong".equals(dataType)) {
    		entity = new TestLong();
    	}
    	else if ("mlslabel".equals(dataType)) {
    		entity = new TestMlslabel();
    	}
    	else if ("nchar".equals(dataType)) {
    		entity = new TestNchar();
    	}
    	else if ("nvchar".equals(dataType)) {
    		entity = new TestNvarchar2();
    	}
    	else if ("raw".equals(dataType)) {
    		entity = new TestRaw();
    	}
    	else if ("rowid".equals(dataType)) {
    		entity = new TestRowid();
    	}
    	else if ("xml".equals(dataType)) {
    		entity = new TestXmltype();
    	}

   		PropertyUtilsWrapper.copyProperties(entity, getOtherInputBean());

    	return entity;
    }
}
