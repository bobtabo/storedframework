/*
 * Stored Framework
 * 
 * Copyright (C) 2006 Satoshi Nagashiba, All Rights Reserved.
 */
package org.stored.sample.service;

/* $Id: TestLobService.java 407 2009-01-23 06:51:15Z nagashiba $ */

import java.util.List;

import org.stored.sample.entity.TestLob;
import org.stored.sample.exception.SampleException;

/**
 * テストテーブル情報のサービスインターフェースです。
 * 
 * @author <a href="mailto:sato-vista@tbb.t-com.ne.jp">Satoshi Nagashiba</a>
 * @version $Revision: 407 $ $Date: 2009-01-23 15:51:15 +0900 $
 */
public interface TestLobService {

	/** BEAN ID であることを意味します */
	public static final String BEAN_ID = "testLobService";

	/**
	 * 検索します。
	 * @param testLob エンティティ
	 * @return エンティティのリスト
	 * @throws SampleException システム一般例外
	 */
	@SuppressWarnings("unchecked")
    public List find(TestLob testLob) throws SampleException;

    /**
     * IDで検索します。
     * @param id ID
     * @return テストロブテーブルのエンティティ
     * @throws SampleException システム一般例外
     */
    public TestLob findById(Integer id) throws SampleException;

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
	 * 削除します。
	 * @param testLob エンティティ
	 * @throws SampleException システム一般例外
	 */
    public void delete(TestLob testLob) throws SampleException;
}
