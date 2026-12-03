/*
 * Stored Framework
 * 
 * Copyright (C) 2006 Satoshi Nagashiba, All Rights Reserved.
 */
package org.stored.sample.service;

/* $Id: TestOtherOracleServiceImpl.java 407 2009-01-23 06:51:15Z nagashiba $ */

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.stored.sample.dao.BfileDao;
import org.stored.sample.dao.BinaryDoubleDao;
import org.stored.sample.dao.BinaryFloatDao;
import org.stored.sample.dao.DateTimeDao;
import org.stored.sample.dao.FloatDao;
import org.stored.sample.dao.LongDao;
import org.stored.sample.dao.MlsLabelDao;
import org.stored.sample.dao.NcharDao;
import org.stored.sample.dao.Nvarchar2Dao;
import org.stored.sample.dao.RawDao;
import org.stored.sample.dao.RowIdDao;
import org.stored.sample.dao.XmlTypeDao;
import org.stored.sample.entity.TestBfile;
import org.stored.sample.entity.TestBinaryDouble;
import org.stored.sample.entity.TestBinaryFloat;
import org.stored.sample.entity.TestDatetime;
import org.stored.sample.entity.TestFloat;
import org.stored.sample.entity.TestLong;
import org.stored.sample.entity.TestMlslabel;
import org.stored.sample.entity.TestNchar;
import org.stored.sample.entity.TestNvarchar2;
import org.stored.sample.entity.TestRaw;
import org.stored.sample.entity.TestRowid;
import org.stored.sample.entity.TestXmltype;
import org.stored.sample.exception.SampleException;

/** 
 * その他データ型テーブル情報のサービスクラスです。
 * 
 * @spring.bean id="testOtherOracleService" 
 * @spring.property name="bfileDao" ref="bfileDao"
 * @spring.property name="binaryDoubleDao" ref="binaryDoubleDao"
 * @spring.property name="binaryFloatDao" ref="binaryFloatDao"
 * @spring.property name="dateTimeDao" ref="dateTimeDao"
 * @spring.property name="floatDao" ref="floatDao"
 * @spring.property name="longDao" ref="longDao"
 * @spring.property name="mlsLabelDao" ref="mlsLabelDao"
 * @spring.property name="ncharDao" ref="ncharDao"
 * @spring.property name="nvarchar2Dao" ref="nvarchar2Dao"
 * @spring.property name="rawDao" ref="rawDao"
 * @spring.property name="rowIdDao" ref="rowIdDao"
 * @spring.property name="xmlTypeDao" ref="xmlTypeDao"
 * 
 * @author <a href="mailto:sato-vista@tbb.t-com.ne.jp">Satoshi Nagashiba</a>
 * @version $Revision: 407 $ $Date: 2009-01-23 15:51:15 +0900 $
 */
@Service("testOtherOracleService")
@Transactional
public class TestOtherOracleServiceImpl implements TestOtherOracleService {
	
    /** このクラスで発生した実行状況をログに記録するためのオブジェクトです。 */
    private static final Log _log = LogFactory.getLog(TestOtherOracleServiceImpl.class);

    /** DAO */
    @Autowired
    private BfileDao bfileDao;

    /** DAO */
    @Autowired
    private BinaryDoubleDao binaryDoubleDao;

    /** DAO */
    @Autowired
    private BinaryFloatDao binaryFloatDao;

    /** DAO */
    @Autowired
    private DateTimeDao dateTimeDao;

    /** DAO */
    @Autowired
    private FloatDao floatDao;

    /** DAO */
    @Autowired
    private LongDao longDao;

    /** DAO */
    @Autowired
    private MlsLabelDao mlsLabelDao;

    /** DAO */
    @Autowired
    private NcharDao ncharDao;

    /** DAO */
    @Autowired
    private Nvarchar2Dao nvarchar2Dao;

    /** DAO */
    @Autowired
    private RawDao rawDao;

    /** DAO */
    @Autowired
    private RowIdDao rowIdDao;

    /** DAO */
    @Autowired
    private XmlTypeDao xmlTypeDao;

	public void setBfileDao(BfileDao bfileDao) {
		this.bfileDao = bfileDao;
	}

	public void setBinaryDoubleDao(BinaryDoubleDao binaryDoubleDao) {
		this.binaryDoubleDao = binaryDoubleDao;
	}

	public void setBinaryFloatDao(BinaryFloatDao binaryFloatDao) {
		this.binaryFloatDao = binaryFloatDao;
	}

	public void setDateTimeDao(DateTimeDao dateTimeDao) {
		this.dateTimeDao = dateTimeDao;
	}

	public void setFloatDao(FloatDao floatDao) {
		this.floatDao = floatDao;
	}

	public void setLongDao(LongDao longDao) {
		this.longDao = longDao;
	}

	public void setMlsLabelDao(MlsLabelDao mlsLabelDao) {
		this.mlsLabelDao = mlsLabelDao;
	}

	public void setNcharDao(NcharDao ncharDao) {
		this.ncharDao = ncharDao;
	}

	public void setNvarchar2Dao(Nvarchar2Dao nvarchar2Dao) {
		this.nvarchar2Dao = nvarchar2Dao;
	}

	public void setRawDao(RawDao rawDao) {
		this.rawDao = rawDao;
	}

	public void setRowIdDao(RowIdDao rowIdDao) {
		this.rowIdDao = rowIdDao;
	}

	public void setXmlTypeDao(XmlTypeDao xmlTypeDao) {
		this.xmlTypeDao = xmlTypeDao;
	}

	/**
	 * 検索します。
	 * @param entity エンティティ
	 * @return エンティティのリスト
	 * @throws SampleException システム一般例外
	 */
	@SuppressWarnings("unchecked")
    public List find(Object entity) throws SampleException {
    	_log.info("find");
    	Object result = executeDao(entity, "find");
    	return (result == null) ? new ArrayList() : (List) result;
    }

	/**
	 * 登録します。
	 * @param entity エンティティ
	 * @throws SampleException システム一般例外
	 */
    public void save(Object entity) throws SampleException {
    	_log.info("save");
    	executeDao(entity, "save");
    }

	/**
	 * 更新します。
	 * @param entity エンティティ
	 * @throws SampleException システム一般例外
	 */
    public void update(Object entity) throws SampleException {
    	_log.info("update");
    	executeDao(entity, "update");
    }
    
	/**
	 * 削除します。
	 * @param entity エンティティ
	 * @throws SampleException システム一般例外
	 */
    public void delete(Object entity) throws SampleException {
    	_log.info("delete");
    	executeDao(entity, "delete");
    }
    
    /**
     * DAOを実行します。
     * @param entity エンティティ
     * @param process 処理名
     * @return DAOの戻り値
     * @throws SampleException システム一般例外
     */
    protected Object executeDao(Object entity, String process) throws SampleException {
    	try {
        	Object dao = getDao(entity);
    		Method method = dao.getClass().getMethod(process, new Class[] {entity.getClass()});
    		return method.invoke(dao, new Object[] {entity});
    	}
    	catch (NoSuchMethodException e) {
    		throw new SampleException(e);
    	}
    	catch (IllegalAccessException e) {
    		throw new SampleException(e);
    	}
    	catch (InvocationTargetException e) {
    		Throwable exception = e.getTargetException();
    		if (exception instanceof SampleException) {
    			throw (SampleException) exception;
    		}
    		else {
    			throw new SampleException(exception);
    		}
    	}
    }
    
    /**
     * DAOを取得します。
     * @param entity エンティティ
     * @return DAO
     */
    private Object getDao(Object entity) {
    	Object dao = null;
    	if (entity instanceof TestBfile) {
    		dao = bfileDao;
    	}
    	else if (entity instanceof TestBinaryDouble) {
    		dao = binaryDoubleDao;
    	}
    	else if (entity instanceof TestBinaryFloat) {
    		dao = binaryFloatDao;
    	}
    	else if (entity instanceof TestDatetime) {
    		dao = dateTimeDao;
    	}
    	else if (entity instanceof TestFloat) {
    		dao = floatDao;
    	}
    	else if (entity instanceof TestLong) {
    		dao = longDao;
    	}
    	else if (entity instanceof TestMlslabel) {
    		dao = mlsLabelDao;
    	}
    	else if (entity instanceof TestNchar) {
    		dao = ncharDao;
    	}
    	else if (entity instanceof TestNvarchar2) {
    		dao = nvarchar2Dao;
    	}
    	else if (entity instanceof TestRaw) {
    		dao = rawDao;
    	}
    	else if (entity instanceof TestRowid) {
    		dao = rowIdDao;
    	}
    	else if (entity instanceof TestXmltype) {
    		dao = xmlTypeDao;
    	}
    	return dao;
    }
}
