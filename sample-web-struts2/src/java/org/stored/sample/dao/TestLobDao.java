/*
 * Stored Framework
 * 
 * Copyright (C) 2006 Satoshi Nagashiba, All Rights Reserved.
 */
package org.stored.sample.dao;

/* $Id: TestLobDao.java 407 2009-01-23 06:51:15Z nagashiba $ */

import java.util.List;

import org.stored.sample.entity.TestLob;
import org.stored.sample.exception.SampleException;

/**
 * データアクセスインターフェースです。
 * 
 * @author <a href="mailto:sato-vista@tbb.t-com.ne.jp">Satoshi Nagashiba</a>
 * @version $Revision: 407 $ $Date: 2009-01-23 15:51:15 +0900 $
 */
public interface TestLobDao {
	
	/**
	 * 検索します。
	 * @param testLob エンティティ
	 * @throws SampleException システム一般例外
	 */
	@SuppressWarnings("unchecked")
    public List find(TestLob testLob) throws SampleException;

	/**
	 * 登録します。
	 * @param testLob エンティティ
	 * @throws SampleException システム一般例外
	 */
    public void save(TestLob testLob) throws SampleException;
    
	/**
	 * 更新します。
	 * @param testLob エンティティ
	 * @throws SampleException システム一般例外
	 */
    public void update(TestLob testLob) throws SampleException;
    
	/**
	 * CLOBを更新します。
	 * @param testLob エンティティ
	 * @throws SampleException システム一般例外
	 */
    public void updateClob(TestLob testLob) throws SampleException;

	/**
	 * 削除します。
	 * @param testLob エンティティ
	 * @throws SampleException システム一般例外
	 */
    public void delete(TestLob testLob) throws SampleException;
}
