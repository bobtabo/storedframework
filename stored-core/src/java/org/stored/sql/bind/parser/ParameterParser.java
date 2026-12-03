/*
 * Stored Framework
 * 
 * Copyright (C) 2006 Satoshi Nagashiba, All Rights Reserved.
 */
package org.stored.sql.bind.parser;

/* $Id: ParameterParser.java 462 2009-04-01 14:33:56Z nagashiba $ */

import java.util.List;

import org.stored.jaxb.StoredType;
import org.stored.sql.Stored;
import org.stored.sql.bind.BindingException;
import org.stored.sql.parameter.Parameter;
import org.stored.sql.parameter.Parameters;

/**
 * ストアド引数の解析を行うクラスです。
 * 
 * @author <a href="mailto:sato-vista@tbb.t-com.ne.jp">Satoshi Nagashiba</a>
 * @version $Revision: 462 $ $Date: 2009-04-01 23:33:56 +0900 (Wed, 01 Apr 2009) $
 * @since 1.0.0
 */
public class ParameterParser implements Parser {

	/** ストアドを実行する為の定義情報 */
	private StoredType _type;

	/**
	 * コンストラクタ
	 * @param type ストアドを実行する為の定義情報
	 */
	public ParameterParser(StoredType type) {
		_type = type;
	}

    /**
     * {@inheritDoc}
     */
	@Override
	public void parse(Object value) throws BindingException {
		if (!isDataSize(((Parameters) value).values())) {
			throw new BindingException("引数とデータ数が違います。");
		}
		if (!isParameterType((Parameters) value)) {
			throw new BindingException("ストアド設定の引数種別とパラメータ種別が一致しません。");
		}
		if (!isCursorOutParameter((Parameters) value)) {
			throw new BindingException("カーソルはOUTパラメータでなければなりません。");
		}
		if (!isCursorMapping((Parameters) value)) {
			throw new BindingException("カーソルのマッピング設定IDが未設定です。");
		}
		//固有の解析
		prepareParameterParse((Parameters) value);
	}
	
	/**
	 * パラメータ数とバインドするデータ数を確認します。
	 * @param value バインドするデータ
	 * @return 数が一致しない場合 false を返します。
	 */
	protected boolean isDataSize(Object[] value) {
		if (value == null) {
			return false;
		}
		else {
			if (_type.getType().equals(Stored.FUNCTION)) {
				return (_type.getArgs().size() == value.length - 1);
			} else {
				return (_type.getArgs().size() == value.length);
			}
		}
	}
	
	/**
	 * ストアド設定の引数種別とパラメータ種別が一致するか確認します。
	 * @param params バインドするデータ
	 * @return 一致しない場合 false を返します。
	 */
	@SuppressWarnings("unchecked")
	protected boolean isParameterType(Parameters params) {
		boolean result = true;
		List args = _type.getArgs();
		
		for (int i = 0; i < params.size(); i++) {
			Parameter parameter = params.get(i);
			if (parameter.isIn()) {
				if (Parameter.IN.equals(args.get(i))) continue;
			}
			else if (parameter.isOut()) {
				if (Parameter.OUT.equals(args.get(i))) continue;
			}
			else if (parameter.isInOut()) {
				if (Parameter.INOUT.equals(args.get(i))) continue;
			}
			result = false;
			break;
		}
		
		return result;
	}
	
	/**
	 * カーソルがOUTパラメータであるか確認します。
	 * @param params  ストアド引数情報
	 * @return OUTパラメータでない場合 false を返します。
	 */
	protected boolean isCursorOutParameter(Parameters params) {
		boolean result = true;

		for (int i = 0; i < params.size(); i++) {
			Parameter prameter = params.get(i);
			if (!isCursor(prameter)) continue;
			if (!prameter.isIn()) continue;
			result = false;
			break;
		}
		
		return result;
	}
	
	/**
	 * カーソルのマッピング設定を確認します。
	 * @param params  ストアド引数情報
	 * @return カーソルのマッピング先が未設定の場合 false を返します。
	 */
	protected boolean isCursorMapping(Parameters params) {
		boolean result = true;

		StoredType type = getStoredType();
		
		for (int i = 0; i < params.size(); i++) {
			Parameter prameter = params.get(i);
			if (!isCursor(prameter)) continue;
			if ((type.getResult() == null) || ("".equals(type.getResult()))) {
				result = false;
				break;
			}
		}
		return result;
	}

	/**
	 * 固有の解析を行います。
	 * @param params  ストアド引数情報
	 * @throws BindingException データバインディング例外
	 */
	protected void prepareParameterParse(Parameters params) throws BindingException {
		
	}
	
	/**
	 * カーソルであるか確認します。
	 * @param prameter ストアド引数情報
	 * @return カーソルでない場合 false を返します。
	 */
	protected boolean isCursor(Parameter prameter) {
		return false;
	}
	
	/**
	 * ストアドを実行する為の定義情報を取得します
	 * @return ストアドを実行する為の定義情報
	 */
	protected StoredType getStoredType() {
		return _type;
	}
}
