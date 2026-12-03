/*
 * Stored Framework
 * 
 * Copyright (C) 2006 Satoshi Nagashiba, All Rights Reserved.
 */
package org.stored.sample.web.bean;

/* $Id: SelectBean.java 395 2009-01-23 06:36:39Z nagashiba $ */

import java.io.Serializable;

import org.stored.sample.entity.Selectable;

/**
 * UIから選択可能なデータを格納するクラスです。
 * 
 * @author <a href="mailto:sato-vista@tbb.t-com.ne.jp">Satoshi Nagashiba</a>
 * @version $Revision: 395 $ $Date: 2009-01-23 15:36:39 +0900 $
 */
public class SelectBean implements Serializable, Selectable {

	/** シリアルバージョンID */
	private static final long serialVersionUID = 8001137997416837456L;

	private String label;
	
	private String value;

	public SelectBean() {
		this(null, null);
	}
	
	public SelectBean(String label, String value) {
		setLabel(label);
		setValue(value);
	}
	
	public String getLabel() {
		return label;
	}

	public void setLabel(String label) {
		this.label = label;
	}

	public String getValue() {
		return value;
	}

	public void setValue(String value) {
		this.value = value;
	}
}
