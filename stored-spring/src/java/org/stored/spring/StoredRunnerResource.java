/*
 * Stored Framework
 * 
 * Copyright (C) 2006 Satoshi Nagashiba, All Rights Reserved.
 */
package org.stored.spring;

/* $Id: StoredRunnerResource.java 318 2008-08-12 03:19:50Z nagashiba $ */

import java.io.InputStream;
import java.util.Map;

import org.stored.jaxb.service.ServiceRuntimeException;
import org.stored.xml.service.ServiceLocator;

/**
 * ストアド実行リソースクラスです。
 * 
 * @author <a href="mailto:sato-vista@tbb.t-com.ne.jp">Satoshi Nagashiba</a>
 * @version $Revision: 318 $ $Date: 2008-08-12 12:19:50 +0900 (Tue, 12 Aug 2008) $
 * @since 1.0.0
 */
public class StoredRunnerResource {
	
	/** ストアド設定マップ */
    @SuppressWarnings("unchecked")
	private Map storedConfig;
	
	/** マッピング設定マップ */
    @SuppressWarnings("unchecked")
	private Map mappingConfig;

	/**
	 * コンストラクタ
	 * @param storedStream ストアド設定ファイルの入力ストリーム
	 * @param mappingStream マッピング設定ファイルの入力ストリーム
	 */
	public StoredRunnerResource(InputStream storedStream, InputStream mappingStream) {
		try {
			storedConfig = ServiceLocator.getStoredConfig().config(storedStream);
			mappingConfig = ServiceLocator.getMappingConfig().config(mappingStream);
		}
		catch (Exception e) {
			throw new ServiceRuntimeException(e);
		}
	}
	
	/**
	 * ストアド設定マップを取得します。
	 * @return ストアド設定マップ
	 */
    @SuppressWarnings("unchecked")
	public Map getStoredConfig() {
		return storedConfig;
	}

	/**
	 * マッピング設定マップを取得します。
	 * @return マッピング設定マップ
	 */
    @SuppressWarnings("unchecked")
	public Map getMappingConfig() {
		return mappingConfig;
	}
}
