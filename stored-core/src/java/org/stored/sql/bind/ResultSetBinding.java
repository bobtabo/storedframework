/*
 * Stored Framework
 * 
 * Copyright (C) 2006 Satoshi Nagashiba, All Rights Reserved.
 */
package org.stored.sql.bind;

/* $Id: ResultSetBinding.java 462 2009-04-01 14:33:56Z nagashiba $ */

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import org.stored.jaxb.StoredMapping;
import org.stored.sql.handler.DatabaseHandler;
import org.stored.sql.handler.MappingHandler;

/**
 * データベースの結果セットをオブジェクトにバインドするクラスです。
 * 
 * @author <a href="mailto:sato-vista@tbb.t-com.ne.jp">Satoshi Nagashiba</a>
 * @version $Revision: 462 $ $Date: 2009-04-01 23:33:56 +0900 (Wed, 01 Apr 2009) $
 * @since 1.0.0
 */
public class ResultSetBinding extends BaseResultSetBinding {

	/** マッピング設定 */
	private StoredMapping _mapping;
	
	/** バインドしたオブジェクトのリスト */
	@SuppressWarnings("unchecked")
	private List _result = new ArrayList();
	
    /** データベースを識別するためのハンドラ */
    private DatabaseHandler _handler;

	/**
	 * コンストラクタ
	 * @param rs データベースの結果セットを格納するオブジェクト
	 * @param mapping マッピング設定
	 * @param handler データベースを識別するためのハンドラ
	 */
	public ResultSetBinding(StoredMapping mapping, DatabaseHandler handler) {
		_mapping = mapping;
		_handler = handler;
	}

    /**
     * {@inheritDoc}
     */
	@Override
	public Object getBindObject() {
		return _result;
	}
	
    /**
     * {@inheritDoc}
     */
	@Override
	protected void setBindingProcess(ResultSet rs) throws BindingException {
       	setResult(rs, getHandlerInstance());
	}
	
	/**
	 * バインドしたオブジェクトのリストを設定します
	 * @param rs データベースの結果セット
	 * @param handler マッピングを識別するハンドラオブジェクト
	 * @throws BindingException データバインディング例外
	 */
	@SuppressWarnings("unchecked")
	private void setResult(ResultSet rs, MappingHandler handler) throws BindingException {
		try {
			try {
				while (rs.next()) {
					_result.add(handler.mapping(_mapping, rs, _handler.getConnection()));
				}
			}
			finally {
				if (rs != null) {
					rs.close();
				}
			}
		}
		catch (SQLException e) {
			throw new BindingException(e);
		}
	}

	/**
	 * マッピングを識別するハンドラオブジェクトを取得します
	 * @return マッピングを識別するハンドラオブジェクト
	 * @throws BindingException データバインディング例外
	 */
	private MappingHandler getHandlerInstance() throws BindingException {
		try {
			Class<?> _class = Class.forName(_mapping.getHandler());
			return (MappingHandler) _class.newInstance();
		}
		catch (ClassNotFoundException e) {
			throw new BindingException(e);
		}
		catch (InstantiationException e) {
			throw new BindingException(e);
		}
		catch (IllegalAccessException e) {
			throw new BindingException(e);
		}
	}
}
