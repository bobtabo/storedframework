/*
 * Stored Framework
 * 
 * Copyright (C) 2006 Satoshi Nagashiba, All Rights Reserved.
 */
package org.stored.sample.bean;

/* $Id: OtherTypeBean.java 401 2009-01-23 06:50:32Z nagashiba $ */

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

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

/**
 * 
 * 
 * @author <a href="mailto:sato-vista@tbb.t-com.ne.jp">Satoshi Nagashiba</a>
 * @version $Revision: 401 $ $Date: 2009-01-23 15:50:32 +0900 $
 */
public class OtherTypeBean implements Serializable {

    /** シリアルバージョンID */
	private static final long serialVersionUID = 5434621750413391111L;

	public static final String ID = OtherTypeBean.class.getName();

	private String name;
	
	private Class<?> type;

	public OtherTypeBean() {}
	
	public OtherTypeBean(String name, Class<?> type) {
		this.name = name;
		this.type = type;
	}
	
	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public Class<?> getType() {
		return type;
	}

	public void setType(Class<?> type) {
		this.type = type;
	}
	
	public static List<OtherTypeBean> getInstances() {
		List<OtherTypeBean> result = new ArrayList<OtherTypeBean>();
		result.add(new OtherTypeBean("bfile", TestBfile.class));
		result.add(new OtherTypeBean("bdouble", TestBinaryDouble.class));
		result.add(new OtherTypeBean("bfloat", TestBinaryFloat.class));
		result.add(new OtherTypeBean("datetime", TestDatetime.class));
		result.add(new OtherTypeBean("orafloat", TestFloat.class));
		result.add(new OtherTypeBean("oralong", TestLong.class));
		result.add(new OtherTypeBean("mlslabel", TestMlslabel.class));
		result.add(new OtherTypeBean("nchar", TestNchar.class));
		result.add(new OtherTypeBean("nvchar", TestNvarchar2.class));
		result.add(new OtherTypeBean("raw", TestRaw.class));
		result.add(new OtherTypeBean("rowid", TestRowid.class));
		result.add(new OtherTypeBean("xml", TestXmltype.class));
		return result;
	}
}
