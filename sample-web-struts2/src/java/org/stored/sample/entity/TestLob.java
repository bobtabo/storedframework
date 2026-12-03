/*
 * Stored Framework
 * 
 * Copyright (C) 2006 Satoshi Nagashiba, All Rights Reserved.
 */
package org.stored.sample.entity;

/* $Id: TestLob.java 407 2009-01-23 06:51:15Z nagashiba $ */


/**
 * テストロブテーブルのエンティティクラスです。
 * 
 * @author <a href="mailto:sato-vista@tbb.t-com.ne.jp">Satoshi Nagashiba</a>
 * @version $Revision: 407 $ $Date: 2009-01-23 15:51:15 +0900 $
 */
public class TestLob extends AuditableEntity {

    /** シリアルバージョンID */
	private static final long serialVersionUID = 6187393296541184993L;

	/** identifier field */
    private Integer id;

    /** nullable persistent field */
    private String hoge;

    /** nullable persistent field */
    private byte[] hogeBlob;

    /** nullable persistent field */
    private Object hogeClob;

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
}
