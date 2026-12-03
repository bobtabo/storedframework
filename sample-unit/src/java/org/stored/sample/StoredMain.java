/*
 * Stored Framework
 * 
 * Copyright (C) 2006 Satoshi Nagashiba, All Rights Reserved.
 */
package org.stored.sample;

/* $Id: StoredMain.java 311 2008-08-12 03:18:14Z nagashiba $ */

import java.io.InputStream;
import java.sql.Connection;
import java.text.MessageFormat;
import java.util.Map;

import org.apache.commons.dbutils.DbUtils;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.stored.jaxb.StoredType;
import org.stored.jaxb.service.ConfigService;
import org.stored.sample.parameter.ParameterFactory;
import org.stored.sql.StoredRunnable;
import org.stored.sql.handler.DatabaseHandler;
import org.stored.sql.parameter.Parameters;
import org.stored.xml.service.ServiceLocator;


/**
 * ストアドの呼び出しクラスです。 
 * <p>
 * <ul>
 *   <li>実行方法<br><br>
 *     <ul>
 *       <li>MySQLの場合<br>
 *         <pre>org.stored.sample.StoredMain <font color="blue"><b>mysql</b></font></pre><br>
 *     </ul>
 *     <ul>
 *       <li>Oracleの場合<br>
 *         <pre>org.stored.sample.StoredMain <font color="blue"><b>oracle</b></font></pre><br>
 *     </ul>
 *     <ul>
 *       <li>PostgreSQLの場合<br>
 *         <pre>org.stored.sample.StoredMain <font color="blue"><b>postgresql</b></font></pre><br>
 *     </ul>
 * </ui>
 * 
 * @author <a href="mailto:sato-vista@tbb.t-com.ne.jp">Satoshi Nagashiba</a>
 * @version $Revision: 311 $ $Date: 2008-08-12 12:18:14 +0900 (Tue, 12 Aug 2008) $
 */
public class StoredMain {
	
    /** このクラスで発生した実行状況をログに記録するためのオブジェクトです。 */
    private static final Log _log = LogFactory.getLog(StoredMain.class);

	/** ストアド設定ファイル */
	private static final String CONFIG = "stored-config-{0}.xml";
	
	/**
	 * ストアド処理を実行します。
	 * @param args 実行引数
	 */
	@SuppressWarnings("unchecked")
	public static void main(String[] args) {
        _log.info("ストアド処理【開始】");
        
        Connection con = null;
        
        try {
    		String xml = MessageFormat.format(CONFIG, args[0]);
    		
    		//ストアド実行情報を取得します
    		ConfigService service = ServiceLocator.getStoredConfig();
            InputStream stream = StoredMain.class.getClassLoader().getResourceAsStream(xml);
            Map config = service.config(stream);
            DatabaseHandler handler = (DatabaseHandler) config.get(DatabaseHandler.ID);
            config.remove(DatabaseHandler.ID);
            
            con = handler.getConnection();
            con.setAutoCommit(false);
            
            //「stored-config.xml」に記述したストアドを全て実行します
            Object[] key = config.keySet().toArray();
            StoredType[] type = new StoredType[key.length];
            for (int i = 0; i < key.length; i++) {
                type[i] = (StoredType) config.get(key[i]);
                Parameters parameters = ParameterFactory.create(type[i].getId(), handler);
                
                StoredRunnable runner = new StoredProcess(handler);
                runner.execute(type[i], parameters);
            }
            
            DbUtils.commitAndCloseQuietly(con);
        }
        catch (Exception e) {
        	_log.error("ストアド処理【異常終了】");
    		DbUtils.rollbackAndCloseQuietly(con);
        	e.printStackTrace();
        	System.exit(-1);
        }
        finally {
       		DbUtils.closeQuietly(con);
           	con = null;
        }
        
        _log.info("ストアド処理【終了】");
        System.exit(0);
	}
}
