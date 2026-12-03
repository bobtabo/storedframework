/*
 * Stored Framework
 * 
 * Copyright (C) 2006 Satoshi Nagashiba, All Rights Reserved.
 */
package org.stored.sample.entity;

/* $Id: TestTable.java 407 2009-01-23 06:51:15Z nagashiba $ */


/**
 * テストテーブルのエンティティクラスです。
 * 
 * @author <a href="mailto:sato-vista@tbb.t-com.ne.jp">Satoshi Nagashiba</a>
 * @version $Revision: 407 $ $Date: 2009-01-23 15:51:15 +0900 $
 */
public class TestTable extends AuditableEntity {

    /** シリアルバージョンID */
	private static final long serialVersionUID = 3431719037287607722L;

	/** identifier field */
    private Integer id;

    /** nullable persistent field */
    private String hoge1;

    /** nullable persistent field */
    private String hoge2;

    /** nullable persistent field */
    private String hoge3;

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
}
