/*
 * Stored Framework
 * 
 * Copyright (C) 2006 Satoshi Nagashiba, All Rights Reserved.
 */
package org.stored.sample.dao;

/* $Id: RawDaoImpl.java 407 2009-01-23 06:51:15Z nagashiba $ */

import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.springframework.stereotype.Repository;
import org.stored.sample.entity.TestRaw;
import org.stored.sample.exception.SampleException;
import org.stored.sql.parameter.Parameters;

/**
 * データアクセスクラスです。
 * 
 * @spring.bean id="rawDao" 
 * @spring.property name="storedRunnerResource" ref="storedRunner"
 * @spring.property name="dataSource" ref="dataSource" 
 * 
 * @author <a href="mailto:sato-vista@tbb.t-com.ne.jp">Satoshi Nagashiba</a>
 * @version $Revision: 407 $ $Date: 2009-01-23 15:51:15 +0900 $
 */
@Repository
public class RawDaoImpl extends BaseDao implements RawDao {
	
    /** このクラスで発生した実行状況をログに記録するためのオブジェクトです。 */
    private static final Log _log = LogFactory.getLog(RawDaoImpl.class);
	
	/**
	 * 検索します。
	 * @param entity エンティティ
	 * @throws SampleException システム一般例外
	 */
	@SuppressWarnings("unchecked")
    public List find(TestRaw entity) throws SampleException {
		_log.info("query FIND_TEST_RAW");
		Parameters parameters = new Parameters();
		parameters.out(null, getDbTypes().getCURSOR());
		parameters.in(null, entity.getId(), getDbTypes().getNUMBER());
		parameters.in(null, entity.getHoge(), getDbTypes().getRAW());
    	return queryForList("FIND_TEST_RAW", parameters);
    }

	/**
	 * 登録します。
	 * @param entity エンティティ
	 * @throws SampleException システム一般例外
	 */
    public void save(TestRaw entity) throws SampleException {
		_log.info("execute INSERT_TEST_RAW");
		Parameters parameters = new Parameters();
		parameters.in(null, entity.getHoge(), getDbTypes().getRAW());
    	execute("INSERT_TEST_RAW", parameters);
    }
    
	/**
	 * 更新します。
	 * @param entity エンティティ
	 * @throws SampleException システム一般例外
	 */
    public void update(TestRaw entity) throws SampleException {
		_log.info("execute UPDATET_TEST_RAW");
		Parameters parameters = new Parameters();
		parameters.in(null, entity.getId(), getDbTypes().getNUMBER());
		parameters.in(null, entity.getHoge(), getDbTypes().getRAW());
    	execute("UPDATET_TEST_RAW", parameters);
    }
    
	/**
	 * 削除します。
	 * @param entity エンティティ
	 * @throws SampleException システム一般例外
	 */
    public void delete(TestRaw entity) throws SampleException {
		_log.info("execute DELETE_TEST_RAW");
		Parameters parameters = new Parameters();
		parameters.in(null, entity.getId(), getDbTypes().getNUMBER());
    	execute("DELETE_TEST_RAW", parameters);
    }
}
