/*
 * Stored Framework
 * 
 * Copyright (C) 2006 Satoshi Nagashiba, All Rights Reserved.
 */
package org.stored.sample.dao;

/* $Id: MlsLabelDao.java 407 2009-01-23 06:51:15Z nagashiba $ */

import java.util.List;

import org.stored.sample.entity.TestMlslabel;
import org.stored.sample.exception.SampleException;

/**
 * データアクセスインターフェースです。
 * 
 * @author <a href="mailto:sato-vista@tbb.t-com.ne.jp">Satoshi Nagashiba</a>
 * @version $Revision: 407 $ $Date: 2009-01-23 15:51:15 +0900 $
 */
public interface MlsLabelDao {
	
	/**
	 * 検索します。
	 * @param entity エンティティ
	 * @throws SampleException システム一般例外
	 */
	@SuppressWarnings("unchecked")
    public List find(TestMlslabel entity) throws SampleException;

	/**
	 * 登録します。
	 * @param entity エンティティ
	 * @throws SampleException システム一般例外
	 */
    public void save(TestMlslabel entity) throws SampleException;
    
	/**
	 * 更新します。
	 * @param entity エンティティ
	 * @throws SampleException システム一般例外
	 */
    public void update(TestMlslabel entity) throws SampleException;
    
	/**
	 * 削除します。
	 * @param entity エンティティ
	 * @throws SampleException システム一般例外
	 */
    public void delete(TestMlslabel entity) throws SampleException;
}
