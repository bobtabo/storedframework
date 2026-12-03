/*
 * Stored Framework
 * 
 * Copyright (C) 2006 Satoshi Nagashiba, All Rights Reserved.
 */
package org.stored.sample.entity;

/* $Id: AuditableEntity.java 407 2009-01-23 06:51:15Z nagashiba $ */

import java.sql.Timestamp;

/**
 * 登録日時、更新日時を実装したエンティティクラスです。
 * 
 * @author <a href="mailto:sato-vista@tbb.t-com.ne.jp">Satoshi Nagashiba</a>
 * @version $Revision: 407 $ $Date: 2009-01-23 15:51:15 +0900 $
 */
public abstract class AuditableEntity implements Auditable {

    /** シリアルバージョンID */
	private static final long serialVersionUID = -1822393806381546516L;

	/** nullable persistent field */
    private Timestamp createDate;

    /** nullable persistent field */
    private Timestamp updateDate;


    /**
     * エンティティの登録日時を取得します。
     * @return エンティティの登録日時
     */
    public Timestamp getCreateDate() {
        return this.createDate;
    }

    /**
     * エンティティの登録日時を設定します。
     * @param createDate エンティティの登録日時
     */
    public void setCreateDate(Timestamp createDate) {
        this.createDate = createDate;
    }

    /**
     * エンティティの更新日時を取得します。
     * @return エンティティの更新日時
     */
    public Timestamp getUpdateDate() {
        return this.updateDate;
    }

    /**
     * エンティティの更新日時を設定します。
     * @param updateDate エンティティの更新日時
     */
    public void setUpdateDate(Timestamp updateDate) {
        this.updateDate = updateDate;
    }
}
