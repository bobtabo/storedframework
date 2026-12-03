package org.stored.jaxb.service;


/* $Id: ConfigService.java 316 2008-08-12 03:19:21Z nagashiba $ */

import java.io.InputStream;
import java.util.Map;


/**
 * XMLファイル情報を提供するインターフェースです。
 * 
 * @author <a href="mailto:sato-vista@tbb.t-com.ne.jp">Satoshi Nagashiba</a>
 * @version $Revision: 316 $ $Date: 2008-08-12 12:19:21 +0900 (Tue, 12 Aug 2008) $
 * @since 1.0.0
 */
public interface ConfigService {

    /**
     * XMLファイルを解析しエレメント情報マップを返却する
     * @param stream XMLファイルの入力ストリーム
     * @return XMLのエレメントマップ
     * @throws ServiceException サービスアクセス例外
     */
	@SuppressWarnings("unchecked")
    public Map config(InputStream stream) throws ServiceException;
}
