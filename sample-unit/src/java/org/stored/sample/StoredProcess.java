/*
 * Stored Framework
 * 
 * Copyright (C) 2006 Satoshi Nagashiba, All Rights Reserved.
 */
package org.stored.sample;

/* $Id: StoredProcess.java 311 2008-08-12 03:18:14Z nagashiba $ */

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.stored.jaxb.StoredMapping;
import org.stored.jaxb.StoredType;
import org.stored.sample.entity.TestLob;
import org.stored.sample.entity.TestTable;
import org.stored.sample.util.ClassUtils;
import org.stored.sql.Stored;
import org.stored.sql.StoredRunner;
import org.stored.sql.bind.Binding;
import org.stored.sql.bind.ResultSetBinding;
import org.stored.sql.handler.BeanHandler;
import org.stored.sql.handler.DatabaseHandler;
import org.stored.sql.handler.MapHandler;
import org.stored.sql.parameter.Parameters;
import org.stored.util.ConfigUtils;
import org.stored.util.StoredUtils;

/**
 * ストアド実行処理クラスです。
 * @author <a href="mailto:sato-vista@tbb.t-com.ne.jp">Satoshi Nagashiba</a>
 * @version $Revision: 311 $ $Date: 2008-08-12 12:18:14 +0900 (Tue, 12 Aug 2008) $
 */
public class StoredProcess extends StoredRunner {
	
    /** このクラスで発生した実行状況をログに記録するためのオブジェクトです。 */
    private static final Log _log = LogFactory.getLog(StoredProcess.class);
    
    /** マッピング設定ファイル */
    private final static String MAPPING = "mapping-config.xml";
 
	/**
	 * コンストラクタ
	 * @param handler データベースを識別するためのハンドラ
	 * @param map ストアドを実行する為の定義情報と引数のマップ
	 */
	public StoredProcess(DatabaseHandler handler) {
		super(handler);
	}
    
    /**
     * {@inheritDoc}
     */
	@Override
    public void process(Stored stored, StoredType type, Parameters parameters) throws Exception {
		//ストアドを実行します
		stored.execute(parameters);
		
    	//プロシージャで且つ引数が未設定の場合は処理を抜けます
    	if (stored.isProcedure()) {
    		if (ConfigUtils.isParameterEmpty(type.getArgs())) return;
    	}
    	
		//OUTパラメータを取得します
		Object[] results = stored.getOutParameterValues();
		for (int j = 0; j < results.length; j++) {
			if (results[j] instanceof ResultSet) {
				binding((ResultSet) results[j], type);
			} else {
				_log.info("戻り値：" + results[j]);
			}
		}
	}
	
    /**
     * データベースの結果セットをオブジェクトにバインドします
     * @param rs データベースの結果セットオブジェクト
     * @param type ストアドを実行する為の定義情報
     * @throws SQLException SQL例外
     */
	@SuppressWarnings("unchecked")
    protected void binding(ResultSet rs, StoredType type) throws Exception {
    	StoredMapping mapping = ConfigUtils.getStoredMapping(MAPPING, type);
		Binding bind = new ResultSetBinding(mapping, getDatabaseHandler());
		bind.setBinding(getDatabaseHandler().getResultSetParser(), rs);
		List list = (List) bind.getBindObject();
		
		if (ClassUtils.createInstance(mapping.getHandler()) instanceof BeanHandler) {
			_log.info("【エンティティへバインドしました。】");
	        StringBuffer buffer = new StringBuffer();
	        for (Iterator it = list.iterator(); it.hasNext();) {
	        	Object object = it.next();
	        	if (TestTable.class.getName().equals(object.getClass().getName())) {
		        	TestTable table = (TestTable) object;
		        	buffer.append(table.getId());
		        	buffer.append("\t");
		        	buffer.append(table.getHoge1());
		        	buffer.append("\t");
		        	buffer.append(table.getHoge2());
		        	buffer.append("\t");
		        	buffer.append(table.getHoge3());
		        	buffer.append("\t");
		        	buffer.append(table.getCreateDate());
		        	buffer.append("\t");
		        	buffer.append(table.getUpdateDate());
	        	}
	        	else {
		        	TestLob table = (TestLob) object;
		        	buffer.append(table.getId());
		        	buffer.append("\t");
		        	buffer.append(table.getHoge());
		        	buffer.append("\t");
		        	buffer.append(table.getHogeBlob());
		        	buffer.append("\t");
		        	buffer.append(table.getHogeClob());
		        	buffer.append("\t");
		        	buffer.append(table.getCreateDate());
		        	buffer.append("\t");
		        	buffer.append(table.getUpdateDate());

		        	StoredUtils.output(table.getHogeBlob(), "/temp/" + table.getHoge());
	        	}
	        	_log.info(buffer.toString());
	        	buffer.delete(0, buffer.toString().length());
	        }
		}
		else if (MapHandler.class.getName().equals(mapping.getHandler())) {
			_log.info("【マップへバインドします。】");
			for (Iterator it = list.iterator(); it.hasNext();) {
				Map map = (Map) it.next();
				Object[] keys = map.keySet().toArray();
				for (int i = 0; i < keys.length; i++) {
					_log.info(keys[i] + "=" + map.get(keys[i]));
				}
			}
		}
    }
}
