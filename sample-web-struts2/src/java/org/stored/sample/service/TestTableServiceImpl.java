/*
 * Stored Framework
 * 
 * Copyright (C) 2006 Satoshi Nagashiba, All Rights Reserved.
 */
package org.stored.sample.service;

/* $Id: TestTableServiceImpl.java 407 2009-01-23 06:51:15Z nagashiba $ */

import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.stored.sample.dao.TestTableDao;
import org.stored.sample.entity.TestTable;
import org.stored.sample.exception.SampleException;

/** 
 * テストテーブル情報のサービスクラスです。
 * 
 * @spring.bean id="testTableService" 
 * @spring.property name="testTableDao" ref="testTableDao"
 * 
 * @author <a href="mailto:sato-vista@tbb.t-com.ne.jp">Satoshi Nagashiba</a>
 * @version $Revision: 407 $ $Date: 2009-01-23 15:51:15 +0900 $
 */
@Service("testTableService")
@Transactional
public class TestTableServiceImpl implements TestTableService {
	
    /** このクラスで発生した実行状況をログに記録するためのオブジェクトです。 */
    private static final Log _log = LogFactory.getLog(TestTableServiceImpl.class);

	/** テストテーブル情報DAO */
    @Autowired
	private TestTableDao testTableDao;

	public void setTestTableDao(TestTableDao testTableDao) {
		this.testTableDao = testTableDao;
	}

	/**
	 * 検索します。
	 * @param testTable エンティティ
	 * @return エンティティのリスト
	 * @throws SampleException システム一般例外
	 */
	@SuppressWarnings("unchecked")
    public List findByStruct(TestTable testTable) throws SampleException {
		_log.info("FIND_TEST_STRUCT");
    	return testTableDao.find(testTable, "FIND_TEST_STRUCT");
    }
    
	/**
	 * 検索します。
	 * @param testTable エンティティ
	 * @return エンティティのリスト
	 * @throws SampleException システム一般例外
	 */
	@SuppressWarnings("unchecked")
    public List findBySQLData(TestTable testTable) throws SampleException {
		_log.info("FIND_TEST_SQLDATA");
    	return testTableDao.find(testTable, "FIND_TEST_SQLDATA");
    }
    
	/**
	 * 検索します。
	 * @param testTable エンティティ
	 * @return エンティティのリスト
	 * @throws SampleException システム一般例外
	 */
	@SuppressWarnings("unchecked")
    public List findByVArray(TestTable testTable) throws SampleException {
		_log.info("FIND_TEST_ARRAY");
    	return testTableDao.find(testTable, "FIND_TEST_ARRAY");
    }
    
	/**
	 * 検索します。
	 * @param testTable エンティティ
	 * @return エンティティのリスト
	 * @throws SampleException システム一般例外
	 */
	@SuppressWarnings("unchecked")
    public List findByTable(TestTable testTable) throws SampleException {
		_log.info("FIND_TEST_TABLE_TYPE");
    	return testTableDao.find(testTable, "FIND_TEST_TABLE_TYPE");
    }
    
	/**
	 * 検索します。
	 * @param testTable エンティティ
	 * @return エンティティのリスト
	 * @throws SampleException システム一般例外
	 */
	@SuppressWarnings("unchecked")
    public List findByVarChar(TestTable testTable) throws SampleException {
		_log.info("FIND_TEST_VARCHAR");
    	return testTableDao.find(testTable, "FIND_TEST_VARCHAR");
    }
    
	/**
	 * 検索します。
	 * @param testTable エンティティ
	 * @return エンティティのリスト
	 * @throws SampleException システム一般例外
	 */
	@SuppressWarnings("unchecked")
    public List findByCostum(TestTable testTable) throws SampleException {
		_log.info("FIND_TEST_VARCHAR");
    	return testTableDao.find(testTable, "FIND_TEST_CUSTOM");
    }
    
	/**
	 * 登録します。
	 * @param testTable エンティティ
	 * @throws SampleException システム一般例外
	 */
    public void save(TestTable testTable) throws SampleException {
    	testTableDao.save(testTable);
    }

	/**
	 * 更新します。
	 * @param testTable エンティティ
	 * @throws SampleException システム一般例外
	 */
    public void update(TestTable testTable) throws SampleException {
    	testTableDao.update(testTable);
    }
    
	/**
	 * 削除します。
	 * @param testTable エンティティ
	 * @throws SampleException システム一般例外
	 */
    public void delete(TestTable testTable) throws SampleException {
    	testTableDao.delete(testTable);
    }
}
