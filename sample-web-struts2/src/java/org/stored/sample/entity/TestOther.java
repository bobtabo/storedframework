/*
 * Stored Framework
 * 
 * Copyright (C) 2006 Satoshi Nagashiba, All Rights Reserved.
 */
package org.stored.sample.entity;

/* $Id: TestOther.java 407 2009-01-23 06:51:15Z nagashiba $ */

import java.io.Serializable;

/**
 * テストテーブルのエンティティクラスです。
 * 
 * @author <a href="mailto:sato-vista@tbb.t-com.ne.jp">Satoshi Nagashiba</a>
 * @version $Revision: 407 $ $Date: 2009-01-23 15:51:15 +0900 $
 */
public class TestOther implements Serializable {

    /** シリアルバージョンID */
	private static final long serialVersionUID = 113317774733323226L;

	/** identifier field */
    private Integer id;

    /** nullable persistent field */
    private Double hogeFloat;

    /** nullable persistent field */
    private Object hogeMlslabel;

    /** nullable persistent field */
    private byte[] hogeRaw;

    /** nullable persistent field */
    private Object hogeNchar;

    /** nullable persistent field */
    private Object hogeNvarchar2;

    /** nullable persistent field */
    private String hogeLong;

    /** nullable persistent field */
    private Object hogeRowid;

    /** nullable persistent field */
    private Object hogeBfile;

    /** nullable persistent field */
    private Object hogeBinaryFloat;

    /** nullable persistent field */
    private Object hogeBinaryDouble;

    /** nullable persistent field */
    private Object hogeXmltype;

    /** default constructor */
    public TestOther() {
    }

    /** minimal constructor */
    public TestOther(Integer id) {
        this.id = id;
    }

    public Integer getId() {
        return this.id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Double getHogeFloat() {
        return this.hogeFloat;
    }

    public void setHogeFloat(Double hogeFloat) {
        this.hogeFloat = hogeFloat;
    }

    public Object getHogeMlslabel() {
        return this.hogeMlslabel;
    }

    public void setHogeMlslabel(Object hogeMlslabel) {
        this.hogeMlslabel = hogeMlslabel;
    }

    public byte[] getHogeRaw() {
        return this.hogeRaw;
    }

    public void setHogeRaw(byte[] hogeRaw) {
        this.hogeRaw = hogeRaw;
    }

    public Object getHogeNchar() {
        return this.hogeNchar;
    }

    public void setHogeNchar(Object hogeNchar) {
        this.hogeNchar = hogeNchar;
    }

    public Object getHogeNvarchar2() {
        return this.hogeNvarchar2;
    }

    public void setHogeNvarchar2(Object hogeNvarchar2) {
        this.hogeNvarchar2 = hogeNvarchar2;
    }

    public String getHogeLong() {
        return this.hogeLong;
    }

    public void setHogeLong(String hogeLong) {
        this.hogeLong = hogeLong;
    }

    public Object getHogeRowid() {
        return this.hogeRowid;
    }

    public void setHogeRowid(Object hogeRowid) {
        this.hogeRowid = hogeRowid;
    }

    public Object getHogeBfile() {
        return this.hogeBfile;
    }

    public void setHogeBfile(Object hogeBfile) {
        this.hogeBfile = hogeBfile;
    }

    public Object getHogeBinaryFloat() {
        return this.hogeBinaryFloat;
    }

    public void setHogeBinaryFloat(Object hogeBinaryFloat) {
        this.hogeBinaryFloat = hogeBinaryFloat;
    }

    public Object getHogeBinaryDouble() {
        return this.hogeBinaryDouble;
    }

    public void setHogeBinaryDouble(Object hogeBinaryDouble) {
        this.hogeBinaryDouble = hogeBinaryDouble;
    }

    public Object getHogeXmltype() {
        return this.hogeXmltype;
    }

    public void setHogeXmltype(Object hogeXmltype) {
        this.hogeXmltype = hogeXmltype;
    }
}
