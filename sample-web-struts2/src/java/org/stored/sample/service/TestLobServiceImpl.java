/*
 * Stored Framework
 * 
 * Copyright (C) 2006 Satoshi Nagashiba, All Rights Reserved.
 */
package org.stored.sample.service;

/* $Id: TestLobServiceImpl.java 407 2009-01-23 06:51:15Z nagashiba $ */

import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.stored.sample.dao.TestLobDao;
import org.stored.sample.entity.TestLob;
import org.stored.sample.exception.SampleException;

/** 
 * テストテーブル情報のサービスクラスです。
 * 
 * @spring.bean id="testLobService" 
 * @spring.property name="testLobDao" ref="testLobDao"
 * 
 * @author <a href="mailto:sato-vista@tbb.t-com.ne.jp">Satoshi Nagashiba</a>
 * @version $Revision: 407 $ $Date: 2009-01-23 15:51:15 +0900 $
 */
@Service("testLobService")
@Transactional
public class TestLobServiceImpl implements TestLobService {
	
    /** このクラスで発生した実行状況をログに記録するためのオブジェクトです。 */
    private static final Log _log = LogFactory.getLog(TestLobServiceImpl.class);

	/** テストテーブル情報DAO */
    @Autowired
	private TestLobDao testLobDao;

	public void setTestLobDao(TestLobDao testLobDao) {
		this.testLobDao = testLobDao;
	}

	/**
	 * 検索します。
	 * @param testLob エンティティ
	 * @return エンティティのリスト
	 * @throws SampleException システム一般例外
	 */
	@SuppressWarnings("unchecked")
    public List find(TestLob testLob) throws SampleException {
    	_log.info("find");
    	return testLobDao.find(testLob);
    }

    /**
     * IDで検索します。
     * @param id ID
     * @return テストロブテーブルのエンティティ
     * @throws SampleException システム一般例外
     */
	@SuppressWarnings("unchecked")
    public TestLob findById(Integer id) throws SampleException {
    	TestLob testLob = new TestLob(id);
    	List result = find(testLob);
    	return result.isEmpty() ? null : (TestLob) result.get(0);
    }

	/**
	 * 登録します。
	 * @param testLob エンティティ
	 * @throws SampleException システム一般例外
	 */
    public void save(TestLob testLob) throws SampleException {
    	_log.info("save");
    	testLobDao.save(testLob);
    }

	/**
	 * 更新します。
	 * @param testLob エンティティ
	 * @throws SampleException システム一般例外
	 */
    public void update(TestLob testLob) throws SampleException {
    	_log.info("update");
    	if (testLob.getHogeBlob() == null) {
    		testLobDao.update(testLob);
    	}
    	else {
    		testLobDao.updateClob(testLob);
    	}
    }
    
	/**
	 * 削除します。
	 * @param testLob エンティティ
	 * @throws SampleException システム一般例外
	 */
    public void delete(TestLob testLob) throws SampleException {
    	_log.info("delete");
    	testLobDao.delete(testLob);
    }
}
