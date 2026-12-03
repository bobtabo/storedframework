/*
 * Stored Framework
 * 
 * Copyright (C) 2006 Satoshi Nagashiba, All Rights Reserved.
 */
package org.stored.sample.dao;

/* $Id: TestLobDaoImpl.java 407 2009-01-23 06:51:15Z nagashiba $ */

import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.springframework.stereotype.Repository;
import org.stored.sample.entity.TestLob;
import org.stored.sample.exception.SampleException;
import org.stored.sql.parameter.Parameters;

/**
 * データアクセスクラスです。
 * 
 * @spring.bean id="testLobDao" 
 * @spring.property name="storedRunnerResource" ref="storedRunner"
 * @spring.property name="dataSource" ref="dataSource" 
 * 
 * @author <a href="mailto:sato-vista@tbb.t-com.ne.jp">Satoshi Nagashiba</a>
 * @version $Revision: 407 $ $Date: 2009-01-23 15:51:15 +0900 $
 */
@Repository
public class TestLobDaoImpl extends BaseDao implements TestLobDao {
	
    /** このクラスで発生した実行状況をログに記録するためのオブジェクトです。 */
    private static final Log _log = LogFactory.getLog(TestLobDaoImpl.class);

	/**
	 * 検索します。
	 * @param testLob エンティティ
	 * @throws SampleException システム一般例外
	 */
    @SuppressWarnings("unchecked")
    public List find(TestLob testLob) throws SampleException {
		Parameters parameters = new Parameters();
		parameters.out(null, getDbTypes().getCURSOR());
		parameters.in(null, toCondition(testLob.getId()), getDbTypes().getNUMBER());
		parameters.in(null, toCondition(testLob.getHoge()), getDbTypes().getVARCHAR());
		_log.info("query FIND_TEST_LOB");
    	return queryForList("FIND_TEST_LOB", parameters);
    }

	/**
	 * 登録します。
	 * @param testLob エンティティ
	 * @throws SampleException システム一般例外
	 */
    public void save(TestLob testLob) throws SampleException {
		Parameters parameters = new Parameters();
		parameters.in(null, testLob.getHoge(), getDbTypes().getVARCHAR());
		parameters.in(null, testLob.getHogeBlob(), getDbTypes().getBLOB());
		parameters.in(null, testLob.getHogeClob(), getDbTypes().getCLOB());
		_log.info("execute INSERT_TEST_LOB");
    	execute("INSERT_TEST_LOB", parameters);
    }

	/**
	 * 更新します。
	 * @param testLob エンティティ
	 * @throws SampleException システム一般例外
	 */
    public void update(TestLob testLob) throws SampleException {
		Parameters parameters = new Parameters();
		parameters.in(null, testLob.getId(), getDbTypes().getNUMBER());
		parameters.in(null, testLob.getHoge(), getDbTypes().getVARCHAR());
		parameters.in(null, testLob.getHogeBlob(), getDbTypes().getBLOB());
		parameters.in(null, testLob.getHogeClob(), getDbTypes().getCLOB());
		_log.info("execute UPDATE_TEST_LOB");
		execute("UPDATE_TEST_LOB", parameters);
    }
    
	/**
	 * CLOBを更新します。
	 * @param testLob エンティティ
	 * @throws SampleException システム一般例外
	 */
    public void updateClob(TestLob testLob) throws SampleException {
		Parameters parameters = new Parameters();
		parameters.in(null, testLob.getId(), getDbTypes().getNUMBER());
		parameters.in(null, testLob.getHogeClob(), getDbTypes().getCLOB());
		_log.info("execute UPDATE_TEST_CLOB");
		execute("UPDATE_TEST_CLOB", parameters);
    }

	/**
	 * 削除します。
	 * @param testLob エンティティ
	 * @throws SampleException システム一般例外
	 */
    public void delete(TestLob testLob) throws SampleException {
		Parameters parameters = new Parameters();
		parameters.in(null, testLob.getId(), getDbTypes().getNUMBER());
		_log.info("execute DELETE_TEST_LOB");
    	execute("DELETE_TEST_LOB", parameters);
    }
}
