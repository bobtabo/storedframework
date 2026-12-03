/*
 * Stored Framework
 * 
 * Copyright (C) 2006 Satoshi Nagashiba, All Rights Reserved.
 */
package org.stored.sql.parameter;

/* $Id: Parameters.java 258 2008-06-16 14:38:29Z nagashiba $ */

import java.util.ArrayList;
import java.util.List;

/**
 * ストアド引数情報を管理するクラスです。
 * 
 * @author <a href="mailto:sato-vista@tbb.t-com.ne.jp">Satoshi Nagashiba</a>
 * @version $Revision: 258 $ $Date: 2008-06-16 23:38:29 +0900 (Mon, 16 Jun 2008) $
 * @since 1.0.0
 */
public class Parameters {

	/** パラメータのインデックス */
	private List<Parameter> _list;
	
	
	/**
	 * コンストラクタ
	 */
	public Parameters() {
		_list = new ArrayList<Parameter>();
	}

	/**
	 * ストアドIN引数を追加します。
	 * @param name ストアド引数名
	 * @param value ストアド引数
	 * @param type java.sql.Types によって定義される SQL の型コード
	 */
	public void in(String name, Object value, int type) {
		add(new InParameter(name, value, type));
	}
	
	/**
	 * ストアドOUT引数を追加します。
	 * @param name ストアド引数名
	 * @param value ストアド引数
	 * @param type java.sql.Types によって定義される SQL の型コード
	 */
	public void out(String name, int type) {
		add(new OutParameter(name, null, type));
	}
	
	/**
	 * ストアドINOUT引数を追加します。
	 * @param name ストアド引数名
	 * @param value ストアド引数
	 * @param type java.sql.Types によって定義される SQL の型コード
	 */
	public void inout(String name, Object value, int type) {
		add(new InOutParameter(name, value, type));
	}
	
	/**
	 * ストアド引数情報を追加します。
	 * @param prameter ストアド引数情報
	 */
	protected void add(Parameter prameter) {
		_list.add(prameter);
	}

	/**
	 * ストアド引数情報を追加します。
	 * @param prameter ストアド引数情報
	 */
	public void addAll(Parameters prameters) {
		for (int i = 0; i < prameters.size(); i++) {
			add(prameters.get(i));
		}
	}

	/**
	 * ストアド引数情報を追加します。
	 * @param prameter ストアド引数情報
	 */
	public void addAll(List<Parameter> prameters) {
		for (int i = 0; i < prameters.size(); i++) {
			add(prameters.get(i));
		}
	}
	
	/**
	 * ストアド引数情報を設定します。
	 * @param index インデックス
	 * @param prameter ストアド引数情報
	 */
	public void set(int index, Parameter prameter) {
		_list.set(index, prameter);
	}
	
	/**
	 * ストアド引数情報を取得します。
	 * @param index インデックス
	 * @return ストアド引数情報
	 */
	public Parameter get(int index) {
		return (Parameter) _list.get(index);
	}
	
	/**
	 * ストアド引数情報を削除します。
	 * @param index インデックス
	 */
	public void remove(int index) {
		_list.remove(index);
	}
	
	/**
	 * ストアド引数情報のサイズを取得します。
	 * @return ストアド引数情報のサイズ
	 */
	public int size() {
		return _list.size();
	}
	
	/**
	 * ストアド引数情報が設定されているか確認します。
	 * @return true[未設定]、false[設定]
	 */
	public boolean isEmpty() {
		return size() == 0;
	}
	
	/**
	 * ストアド引数配列を取得します。
	 * @return ストアド引数配列
	 */
	@SuppressWarnings("unchecked")
	public Object[] values() {
		List result = new ArrayList();
		for (int i = 0; i < size(); i++) {
			result.add(get(i).getValue());
		}
		return result.toArray();
	}
}
