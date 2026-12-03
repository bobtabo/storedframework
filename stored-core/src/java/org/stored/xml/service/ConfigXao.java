/*
 * Stored Framework
 * 
 * Copyright (C) 2006 Satoshi Nagashiba, All Rights Reserved.
 */
package org.stored.xml.service;

/* $Id: ConfigXao.java 306 2008-06-18 13:45:56Z nagashiba $ */

import java.io.InputStream;

import javax.xml.bind.JAXBContext;
import javax.xml.bind.JAXBException;
import javax.xml.bind.Unmarshaller;

import org.stored.jaxb.service.ServiceException;


/**
 * XMLファイルの解析する為のクラスです。
 * 
 * @author <a href="mailto:sato-vista@tbb.t-com.ne.jp">Satoshi Nagashiba</a>
 * @version $Revision: 306 $ $Date: 2008-06-18 22:45:56 +0900 (Wed, 18 Jun 2008) $
 * @since 1.0.0
 */
public class ConfigXao {
	
	/** JAXBコンテキスト */
    private final JAXBContext _context;

    /**
     * コンストラクタ
     * @param contextPath JAXBコンテキスト
     * @throws ServiceException サービスアクセス例外
     */
    public ConfigXao(String contextPath) throws ServiceException {
        try {
            _context = JAXBContext.newInstance(contextPath);
        }
        catch (JAXBException e) {
            throw new ServiceException(e);
        }
    }

    /**
     * XMLファイルを解析します。
     * @param input 解析するXMLファイルの入力ストリーム
     * @return XMLオブジェクト
     * @throws ServiceException サービスアクセス例外
     */
    public Object read(InputStream input) throws ServiceException {
        try {
            Unmarshaller umarshaller = _context.createUnmarshaller();
            return umarshaller.unmarshal(input);
        }
        catch (JAXBException e) {
           throw new ServiceException(e);
        }
    }
}
