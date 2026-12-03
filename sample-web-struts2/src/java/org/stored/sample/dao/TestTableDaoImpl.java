/*
 * Stored Framework
 * 
 * Copyright (C) 2006 Satoshi Nagashiba, All Rights Reserved.
 */
package org.stored.sample.dao;

/* $Id: TestTableDaoImpl.java 407 2009-01-23 06:51:15Z nagashiba $ */

import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.springframework.stereotype.Repository;
import org.stored.sample.entity.TestTable;
import org.stored.sample.exception.SampleException;
import org.stored.sql.data.OracleObjectTypeData;
import org.stored.sql.parameter.Parameters;

/**
 * データアクセスクラスです。
 * 
 * @spring.bean id="testTableDao" 
 * @spring.property name="storedRunnerResource" ref="storedRunner"
 * @spring.property name="dataSource" ref="dataSource" 
 * 
 * @author <a href="mailto:sato-vista@tbb.t-com.ne.jp">Satoshi Nagashiba</a>
 * @version $Revision: 407 $ $Date: 2009-01-23 15:51:15 +0900 $
 */
@Repository
public class TestTableDaoImpl extends BaseDao implements TestTableDao {
	
    /** このクラスで発生した実行状況をログに記録するためのオブジェクトです。 */
    private static final Log _log = LogFactory.getLog(TestTableDaoImpl.class);
	
	/**
	 * 検索します。
	 * @param testTable エンティティ
	 * @param storedId ストアドID
	 * @return エンティティのリスト
	 * @throws SampleException システム一般例外
	 */
	@SuppressWarnings("unchecked")
    public List find(TestTable testTable, String storedId) throws SampleException {
		_log.info("query " + storedId);
		
		Parameters parameters = new Parameters();
		if (storedId.equals("FIND_TEST_STRUCT")) {
	    	Object[] values = toArray(testTable);
			parameters.out(null, getDbTypes().getCURSOR());
			parameters.in("TEST_OBJ", values, getDbTypes().getSTRUCT());
		}
		else if (storedId.equals("FIND_TEST_SQLDATA")) {
	    	Object[] values = toArray(testTable);
			parameters.out(null, getDbTypes().getCURSOR());
			parameters.in(null, new OracleObjectTypeData("TEST_OBJ", values), getDbTypes().getSTRUCT());
		}
		else if (storedId.equals("FIND_TEST_ARRAY")) {
	    	Object[] values = {testTable.getHoge1(), testTable.getHoge2(), testTable.getHoge3()};
	    	if (getDbTypes().isOracle()) {
	    		parameters.out(null, getDbTypes().getCURSOR());
	    		parameters.in("TEST_VARRAY", values, getDbTypes().getARRAY());
	    	}
	    	else {
	    		parameters.out(null, getDbTypes().getCURSOR());
	    		parameters.in(null, values, getDbTypes().getARRAY());
	    	}
		}
		else if (storedId.equals("FIND_TEST_TABLE_TYPE")) {
	    	Object[] values = {testTable.getHoge1(), testTable.getHoge2(), testTable.getHoge3()};
			parameters.out(null, getDbTypes().getCURSOR());
			parameters.in("TEST_TABLE_TYPE", values, getDbTypes().getARRAY());
		}
		else if (storedId.equals("FIND_TEST_VARCHAR")) {
			parameters.out(null, getDbTypes().getCURSOR());
			parameters.in(null, toCondition(testTable.getHoge1()), getDbTypes().getVARCHAR());
			parameters.in(null, toCondition(testTable.getHoge2()), getDbTypes().getVARCHAR());
			parameters.in(null, toCondition(testTable.getHoge3()), getDbTypes().getVARCHAR());
		}
		else if (storedId.equals("FIND_TEST_CUSTOM")) {
			parameters.out(null, getDbTypes().getCURSOR());
			parameters.in(null, toCondition(testTable.getHoge1()), getDbTypes().getVARCHAR());
			parameters.in(null, toCondition(testTable.getHoge2()), getDbTypes().getVARCHAR());
			parameters.in(null, toCondition(testTable.getHoge3()), getDbTypes().getVARCHAR());
		}
		
    	return super.queryForList(storedId, parameters);
    }

	/**
	 * 登録します。
	 * @param testTable エンティティ
	 * @throws SampleException システム一般例外
	 */
    public void save(TestTable testTable) throws SampleException {
    	Object[] values = toArray(testTable);
		Parameters parameters = new Parameters();
		parameters.in(null, new OracleObjectTypeData("TEST_OBJ", values), getDbTypes().getSTRUCT());
		_log.info("execute INSERT_TEST_TABLE");
    	execute("INSERT_TEST_TABLE", parameters);
    }

	/**
	 * 更新します。
	 * @param testTable エンティティ
	 * @throws SampleException システム一般例外
	 */
    public void update(TestTable testTable) throws SampleException {
    	Object[] values = toArray(testTable);
		Parameters parameters = new Parameters();
		parameters.in(null, new OracleObjectTypeData("TEST_OBJ", values), getDbTypes().getSTRUCT());
		_log.info("execute UPDATE_TEST_TABLE");
		execute("UPDATE_TEST_TABLE", parameters);
    }
    
	/**
	 * 削除します。
	 * @param testTable エンティティ
	 * @throws SampleException システム一般例外
	 */
    public void delete(TestTable testTable) throws SampleException {
		Parameters parameters = new Parameters();
		parameters.in(null, testTable.getId(), getDbTypes().getNUMBER());
		_log.info("execute DELETE_TEST_TABLE");
    	execute("DELETE_TEST_TABLE", parameters);
    }
    
    /**
     * エンティティを配列に変換します。
     * @param testTable エンティティ
     * @return 変換した配列
     */
    private Object[] toArray(TestTable testTable) {
    	return new Object[] { toCondition(testTable.getId()),
				toCondition(testTable.getHoge1()),
				toCondition(testTable.getHoge2()),
				toCondition(testTable.getHoge3()) };
    }
}
