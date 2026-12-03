/*
 * Stored Framework
 * 
 * Copyright (C) 2006 Satoshi Nagashiba, All Rights Reserved.
 */
package org.stored.sample.parameter;

/* $Id: LobParameter.java 280 2008-06-16 15:44:38Z nagashiba $ */

import java.io.InputStream;


/**
 * LOBパラメータを生成するクラスです。 
 * @author <a href="mailto:sato-vista@tbb.t-com.ne.jp">Satoshi Nagashiba</a>
 * @version $Revision: 280 $ $Date: 2008-06-17 00:44:38 +0900 (Tue, 17 Jun 2008) $
 */
public abstract class LobParameter implements StoredParameter {
	
	/** ストアド設定ファイル */
    protected final static String CONFIG = "mapping-config.xml";

    /**
	 * BLOBパラメータ値を作成します
	 * @return パラメータ値
	 */
	protected InputStream createBlobValue() {
		return LobParameter.class.getClassLoader().getResourceAsStream(CONFIG);
	}
	
	/**
	 * CLOBパラメータ値を作成します
	 * @return パラメータ値
	 */
	protected String createClobValue() {
		StringBuffer result = new StringBuffer();
		for (int i = 0; i < 1; i++) {
			result.append("あいうえおかきくけこかきくけこさしすせそあいうえおさしすせそ\n");
		}
		return result.toString();
	}
}
