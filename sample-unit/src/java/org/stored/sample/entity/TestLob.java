/*
 * Stored Framework
 * 
 * Copyright (C) 2006 Satoshi Nagashiba, All Rights Reserved.
 */
package org.stored.sample.entity;

/* $Id: TestLob.java 191 2008-04-13 15:42:07Z nagashiba $ */

import java.io.Serializable;
import java.sql.Timestamp;

/**
 * テストロブテーブルのエンティティクラスです。
 * 
 * @author <a href="mailto:sato-vista@tbb.t-com.ne.jp">Satoshi Nagashiba</a>
 */
@SuppressWarnings("serial")
public class TestLob implements Serializable {

    /** identifier field */
    private Integer id;

    /** nullable persistent field */
    private String hoge;

    /** nullable persistent field */
    private byte[] hogeBlob;

    /** nullable persistent field */
    private Object hogeClob;

    /** nullable persistent field */
    private Timestamp createDate;

    /** nullable persistent field */
    private Timestamp updateDate;

    /**
     * default constructor
     */
    public TestLob() {
    }

    /** 
     * minimal constructor
     */
    public TestLob(Integer id) {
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
    public String getHoge() {
        return this.hoge;
    }

    /**
     * 
     * @param hoge1
     */
    public void setHoge(String hoge1) {
        this.hoge = hoge1;
    }

    /**
     * 
     * @return
     */
    public byte[] getHogeBlob() {
        return this.hogeBlob;
    }

    /**
     * 
     * @param hogeBlob
     */
    public void setHogeBlob(byte[] hogeBlob) {
        this.hogeBlob = hogeBlob;
    }

    /**
     * 
     * @return
     */
    public Object getHogeClob() {
        return this.hogeClob;
    }

    /**
     * 
     * @param hogeClob
     */
    public void setHogeClob(Object hogeClob) {
        this.hogeClob = hogeClob;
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
