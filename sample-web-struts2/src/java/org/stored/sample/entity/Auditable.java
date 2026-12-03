/*
 * Stored Framework
 * 
 * Copyright (C) 2006 Satoshi Nagashiba, All Rights Reserved.
 */
package org.stored.sample.entity;

/* $Id: Auditable.java 407 2009-01-23 06:51:15Z nagashiba $ */

import java.io.Serializable;
import java.sql.Timestamp;

/**
 * 登録日時、更新日時を提供するインターフェースです。
 * 
 * @author <a href="mailto:sato-vista@tbb.t-com.ne.jp">Satoshi Nagashiba</a>
 * @version $Revision: 407 $ $Date: 2009-01-23 15:51:15 +0900 $
 */
public interface Auditable extends Serializable {

    /**
     * エンティティの登録日時を取得します。
     * @return エンティティの登録日時
     */
    public Timestamp getCreateDate();

    /**
     * エンティティの登録日時を設定します。
     * @param createDate エンティティの登録日時
     */
    public void setCreateDate(Timestamp createDate);

    /**
     * エンティティの更新日時を取得します。
     * @return エンティティの更新日時
     */
    public Timestamp getUpdateDate();

    /**
     * エンティティの更新日時を設定します。
     * @param updateDate エンティティの更新日時
     */
    public void setUpdateDate(Timestamp updateDate);
}
