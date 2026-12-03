/*
 * Stored Framework
 * 
 * Copyright (C) 2006 Satoshi Nagashiba, All Rights Reserved.
 */
package org.stored.sample.entity;

/* $Id: TestDatetime.java 407 2009-01-23 06:51:15Z nagashiba $ */

import java.io.Serializable;
import java.util.Date;

/**
 * テストテーブルのエンティティクラスです。
 * 
 * @author <a href="mailto:sato-vista@tbb.t-com.ne.jp">Satoshi Nagashiba</a>
 * @version $Revision: 407 $ $Date: 2009-01-23 15:51:15 +0900 $
 */
public class TestDatetime implements Serializable {

    /** シリアルバージョンID */
	private static final long serialVersionUID = -1528149557443699347L;

	/** identifier field */
    private Integer id;

    /** nullable persistent field */
    private Date hogeDate;

    /** nullable persistent field */
    private Date hogeStamp;

    /** default constructor */
    public TestDatetime() {
    }

    /** minimal constructor */
    public TestDatetime(Integer id) {
        this.id = id;
    }

    public Integer getId() {
        return this.id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Date getHogeDate() {
        return this.hogeDate;
    }

    public void setHogeDate(Date hogeDate) {
        this.hogeDate = hogeDate;
    }

    public Date getHogeStamp() {
        return this.hogeStamp;
    }

    public void setHogeStamp(Date hogeStamp) {
        this.hogeStamp = hogeStamp;
    }
}
