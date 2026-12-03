/*
 * Stored Framework
 * 
 * Copyright (C) 2006 Satoshi Nagashiba, All Rights Reserved.
 */
package org.stored.sample.entity;

/**
 * UIから選択可能なオブジェクトを示すインタフェースです。
 * 
 * @author Satoshi Nagashiba
 * @version $Revision: 407 $ $Date: 2009-01-23 15:51:15 +0900 $
 */
public interface Selectable {

    /**
     * 選択時の値として使用できる識別子を返します。
     * @return 選択時の値として使用できる識別子
     */
    public Object getValue();

    /**
     * 選択時に表示させる文字列を返します。
     * @return 選択時に表示させる文字列
     */
    public String getLabel();
}
