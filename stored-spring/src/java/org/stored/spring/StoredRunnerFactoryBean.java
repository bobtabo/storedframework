/*
 * Stored Framework
 * 
 * Copyright (C) 2006 Satoshi Nagashiba, All Rights Reserved.
 */
package org.stored.spring;

/* $Id: StoredRunnerFactoryBean.java 318 2008-08-12 03:19:50Z nagashiba $ */

import java.text.MessageFormat;
import java.util.Map;

import org.springframework.beans.factory.FactoryBean;
import org.springframework.beans.factory.InitializingBean;
import org.springframework.core.io.Resource;
import org.stored.jaxb.StoredMapping;
import org.stored.jaxb.StoredType;
import org.stored.jaxb.service.ServiceException;
import org.stored.sql.handler.DatabaseHandler;

/**
 * ストアド実行リソースオブジェクトを生成するクラスです。
 * 
 * @author <a href="mailto:sato-vista@tbb.t-com.ne.jp">Satoshi Nagashiba</a>
 * @version $Revision: 318 $ $Date: 2008-08-12 12:19:50 +0900 (Tue, 12 Aug 2008) $
 * @since 1.0.0
 */
public class StoredRunnerFactoryBean implements FactoryBean, InitializingBean {

	/** ストアド実行リソース */
	private StoredRunnerResource storedRunnerResource;
	
	/** ストアド設定ファイル */
	private Resource configLcation;
	
	/** マッピング設定ファイル */
	private Resource mappingLcation;
	
	
	/**
	 * ストアド設定ファイルを設定します。
	 * @param configLcation ストアド設定ファイル
	 */
	public final void setConfigLcation(Resource configLcation) {
		this.configLcation = configLcation;
	}

	/**
	 * マッピング設定ファイルを設定します。
	 * @param mappingLcation マッピング設定ファイル
	 */
	public final void setMappingLcation(Resource mappingLcation) {
		this.mappingLcation = mappingLcation;
	}

	/**
	 * プロパティ値を設定後の初期化処理を実行します。
	 * @throws 例外
	 */
	@SuppressWarnings("unchecked")
	public void afterPropertiesSet() throws Exception {
        if (configLcation == null) {
			throw new IllegalArgumentException("ストアド設定ファイルは必須です。");
        }
        else if (mappingLcation == null) {
			throw new IllegalArgumentException("マッピング設定ファイルは必須です。");
		}
        else {
    		storedRunnerResource = new StoredRunnerResource(
    				configLcation.getInputStream(), mappingLcation.getInputStream());
    		
    		//ストアド設定情報とマッピング設定情報の関連付けを確認します
    		Map storedConfig = storedRunnerResource.getStoredConfig();
    		Map mappingConfig = storedRunnerResource.getMappingConfig();
    		
    		Object[] storeds = storedConfig.keySet().toArray();
    		for (int i = 0; i < storeds.length; i++) {
    			if (DatabaseHandler.ID.equals(storeds[i])) continue;
    			StoredType type = (StoredType) storedConfig.get(storeds[i]);
    			if ((type.getResult() == null) || "".equals(type.getResult())) continue;
    			StoredMapping mapping = (StoredMapping) mappingConfig.get(type.getResult());
    			if (mapping == null) {
    				throw new ServiceException(MessageFormat.format(
    						"ストアドID：[{0}] に設定された マッピングID：[{1}] がマッピング情報に存在しません。", 
    						new Object[] {type.getName(), type.getResult()}));
    			}
    		}
		}
    }

	/**
	 * 生成したオブジェクトのインスタンスを取得します。
	 * @return 生成したオブジェクト
	 * @throws 例外
	 */
	public Object getObject() throws Exception {
		return storedRunnerResource;
	}

	/**
	 * 生成したオブジェクトの型を取得します。
	 * @return 生成したオブジェクトの型
	 */
	public Class<?> getObjectType() {
		return  (storedRunnerResource == null) ? StoredRunnerResource.class : storedRunnerResource.getClass();
	}

	/**
	 * 生成したオブジェクトをシングルトンで取得するか確認します。
	 * @return true[シングルトン]、false[]
	 */
	public boolean isSingleton() {
		return true;
	}
}
