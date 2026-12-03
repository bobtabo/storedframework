/*
 * Stored Framework
 * 
 * Copyright (C) 2006 Satoshi Nagashiba, All Rights Reserved.
 */
package org.stored.sample.entity;

/* $Id: TestDatetime.java 191 2008-04-13 15:42:07Z nagashiba $ */

import java.io.Serializable;
import java.util.Date;

/**
 * テストテーブルのエンティティクラスです。
 * 
 * @author <a href="mailto:sato-vista@tbb.t-com.ne.jp">Satoshi Nagashiba</a>
 * @version $Revision: 191 $ $Date: 2008-04-14 00:42:07 +0900 (Mon, 14 Apr 2008) $
 */
@SuppressWarnings("serial")
public class TestDatetime implements Serializable {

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
