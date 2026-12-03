/*
 * Stored Framework
 * 
 * Copyright (C) 2006 Satoshi Nagashiba, All Rights Reserved.
 */
package org.stored.sample.entity;

/* $Id: TestTable.java 191 2008-04-13 15:42:07Z nagashiba $ */

import java.io.Serializable;
import java.sql.Timestamp;

/**
 * テストテーブルのエンティティクラスです。
 * @author <a href="mailto:sato-vista@tbb.t-com.ne.jp">Satoshi Nagashiba</a>
 * @version $Revision: 191 $ $Date: 2008-04-14 00:42:07 +0900 (Mon, 14 Apr 2008) $
 */
@SuppressWarnings("serial")
public class TestTable implements Serializable {

    /** identifier field */
    private Integer id;

    /** nullable persistent field */
    private String hoge1;

    /** nullable persistent field */
    private String hoge2;

    /** nullable persistent field */
    private String hoge3;

    /** nullable persistent field */
    private Timestamp createDate;

    /** nullable persistent field */
    private Timestamp updateDate;

    /**
     *  full constructor
     */
    public TestTable(Integer id, String hoge1, String hoge2, String hoge3, Timestamp createDate, Timestamp updateDate) {
        this.id = id;
        this.hoge1 = hoge1;
        this.hoge2 = hoge2;
        this.hoge3 = hoge3;
        this.createDate = createDate;
        this.updateDate = updateDate;
    }

    /**
     * default constructor
     */
    public TestTable() {
    }

    /** 
     * minimal constructor
     */
    public TestTable(Integer id) {
        this.id = id;
    }

    /**
     * 
     * @return
     */
    public Integer getId() {
        return this.id;
    }

    /**
     * 
     * @param id
     */
    public void setId(Integer id) {
        this.id = id;
    }

    /**
     * 
     * @return
     */
    public String getHoge1() {
        return this.hoge1;
    }

    /**
     * 
     * @param hoge1
     */
    public void setHoge1(String hoge1) {
        this.hoge1 = hoge1;
    }

    /**
     * 
     * @return
     */
    public String getHoge2() {
        return this.hoge2;
    }

    /**
     * 
     * @param hoge2
     */
    public void setHoge2(String hoge2) {
        this.hoge2 = hoge2;
    }

    /**
     * 
     * @return
     */
    public String getHoge3() {
        return this.hoge3;
    }

    /**
     * 
     * @param hoge3
     */
    public void setHoge3(String hoge3) {
        this.hoge3 = hoge3;
    }

    /**
     * 
     * @return
     */
    public Timestamp getCreateDate() {
        return this.createDate;
    }

    /**
     * 
     * @param createDate
     */
    public void setCreateDate(Timestamp createDate) {
        this.createDate = createDate;
    }

    /**
     * 
     * @return
     */
    public Timestamp getUpdateDate() {
        return this.updateDate;
    }

    /**
     * 
     * @param updateDate
     */
    public void setUpdateDate(Timestamp updateDate) {
        this.updateDate = updateDate;
    }
}
