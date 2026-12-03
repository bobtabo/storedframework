/*
 * Stored Framework
 * 
 * Copyright (C) 2006 Satoshi Nagashiba, All Rights Reserved.
 */
package org.stored.sample.dao;

/* $Id: MlsLabelDaoImpl.java 407 2009-01-23 06:51:15Z nagashiba $ */

import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.springframework.stereotype.Repository;
import org.stored.sample.entity.TestMlslabel;
import org.stored.sample.exception.SampleException;
import org.stored.sql.parameter.Parameters;

/**
 * データアクセスクラスです。
 * 
 * @spring.bean id="mlsLabelDao" 
 * @spring.property name="storedRunnerResource" ref="storedRunner"
 * @spring.property name="dataSource" ref="dataSource" 
 * 
 * @author <a href="mailto:sato-vista@tbb.t-com.ne.jp">Satoshi Nagashiba</a>
 * @version $Revision: 407 $ $Date: 2009-01-23 15:51:15 +0900 $
 */
@Repository
public class MlsLabelDaoImpl extends BaseDao implements MlsLabelDao {
	
    /** このクラスで発生した実行状況をログに記録するためのオブジェクトです。 */
    private static final Log _log = LogFactory.getLog(MlsLabelDaoImpl.class);
	
	/**
	 * 検索します。
	 * @param entity エンティティ
	 * @throws SampleException システム一般例外
	 */
    @SuppressWarnings("unchecked")
    public List find(TestMlslabel entity) throws SampleException {
		_log.info("query FIND_TEST_MLSLABEL");
		Parameters parameters = new Parameters();
		parameters.out(null, getDbTypes().getCURSOR());
		parameters.in(null, entity.getId(), getDbTypes().getNUMBER());
		parameters.in(null, entity.getHoge(), getDbTypes().getOTHER());
    	return queryForList("FIND_TEST_MLSLABEL", parameters);
    }

	/**
	 * 登録します。
	 * @param entity エンティティ
	 * @throws SampleException システム一般例外
	 */
    public void save(TestMlslabel entity) throws SampleException {
		_log.info("execute INSERT_TEST_MLSLABEL");
		Parameters parameters = new Parameters();
		parameters.in(null, entity.getHoge(), getDbTypes().getOTHER());
    	execute("INSERT_TEST_MLSLABEL", parameters);
    }
    
	/**
	 * 更新します。
	 * @param entity エンティティ
	 * @throws SampleException システム一般例外
	 */
    public void update(TestMlslabel entity) throws SampleException {
		_log.info("execute UPDATET_TEST_MLSLABEL");
		Parameters parameters = new Parameters();
		parameters.in(null, entity.getId(), getDbTypes().getNUMBER());
		parameters.in(null, entity.getHoge(), getDbTypes().getOTHER());
    	execute("UPDATET_TEST_MLSLABEL", parameters);
    }
    
	/**
	 * 削除します。
	 * @param entity エンティティ
	 * @throws SampleException システム一般例外
	 */
    public void delete(TestMlslabel entity) throws SampleException {
		_log.info("execute DELETE_TEST_MLSLABEL");
		Parameters parameters = new Parameters();
		parameters.in(null, entity.getId(), getDbTypes().getNUMBER());
    	execute("DELETE_TEST_MLSLABEL", parameters);
    }
}
