/*
 * Stored Framework
 * 
 * Copyright (C) 2006 Satoshi Nagashiba, All Rights Reserved.
 */
package org.stored.xml.service;

import org.stored.jaxb.service.ConfigService;
import org.stored.jaxb.service.ServiceException;

/* $Id: ServiceLocator.java 306 2008-06-18 13:45:56Z nagashiba $ */

/** 
 * サービスクラスを提供するクラスです。
 * 
 * @author <a href="mailto:sato-vista@tbb.t-com.ne.jp">Satoshi Nagashiba</a>
 * @version $Revision: 306 $ $Date: 2008-06-18 22:45:56 +0900 (Wed, 18 Jun 2008) $
 * @since 1.0.0
 */
public final class ServiceLocator {

	/** JAXBで自動生成されたクラスが格納されているパッケージ名 */
	private static final String JAXB_PACKAGE = "org.stored.jaxb";

	/**
	 * ストアド設定サービスを取得します
	 * @return ストアド設定サービス
	 * @throws ServiceException サービスアクセス例外
	 */
    public static ConfigService getStoredConfig() throws ServiceException {
    	return new StoredConfigService(new ConfigXao(JAXB_PACKAGE));
    }
    
	/**
	 * マッピング設定サービスを取得します
	 * @return マッピング設定サービス
	 * @throws ServiceException サービスアクセス例外
	 */
    public static ConfigService getMappingConfig() throws ServiceException {
    	return new MappingConfigService(new ConfigXao(JAXB_PACKAGE));
    }
}
