/*
 * Stored Framework
 * 
 * Copyright (C) 2006 Satoshi Nagashiba, All Rights Reserved.
 */
package org.stored.sql.statement.postgresql;

/* $Id: ArrayBuilder.java 465 2009-04-01 14:43:20Z nagashiba $ */

import java.sql.Array;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import java.util.Map;

import org.stored.sql.parameter.Parameter;
import org.stored.sql.statement.StatementBuilder;

/**
 * 配列型パラメータのステートメント設定を行うクラスです。
 * 
 * @author <a href="mailto:sato-vista@tbb.t-com.ne.jp">Satoshi Nagashiba</a>
 * @version $Revision: 465 $ $Date: 2009-04-01 23:43:20 +0900 (Wed, 01 Apr 2009) $
 * @since 1.0.0.0
 */
public class ArrayBuilder implements StatementBuilder {
	
    /**
     * {@inheritDoc}
     */
	@Override
	public void build(Connection con, CallableStatement statement, 
			int index,	Parameter parameter) throws SQLException {
		PGArray array = new PGArray(parameter.getValue());
		statement.setArray(index, array);
	}
	
	/**
	 * 配列型パラメータ値を格納するインナークラスです。
	 */
	private class PGArray implements Array {
		
		/** 配列型パラメータ値 */
		private Object[] _objects;
		
		/**
		 * コンストラクタ
		 * @param object
		 */
		public PGArray(Object... object) {
			_objects = object;
		}

		/**
		 * この Array オブジェクトによって指定された配列の要素の SQL の型名を取得します。
		 * @return 組み込み基底型の場合はデータベース特有の名前である String、UDT の基底型の場合は完全指定の SQL の型名
		 * @throws SQLException 型名へのアクセス中にエラーが発生した場合
		 */
		public String getBaseTypeName() throws SQLException {
			return "text";
		}

		/**
		 * この Array オブジェクトによって指定された配列の要素の JDBC の型を取得します。
		 * @return この Array オブジェクトによって指定された配列の要素の型コードである、Types クラスからの定数
		 * @throws SQLException 基底型へのアクセス中にエラーが発生した場合
		 */
		public int getBaseType() throws SQLException {
			return Types.VARCHAR;
		}
		
		/**
		 * この Array オブジェクトによって指定された SQL ARRAY 値の内容を、Java プログラミング言語の配列の形式で取り出します。
		 * @return この Array オブジェクトによって指定された SQL ARRAY 値の順序付き要素が格納されている、Java プログラミング言語の配列
		 * @throws SQLException 配列へのアクセス中にエラーが発生した場合
		 */
		public Object getArray() throws SQLException {
			return null;
		}

		/**
		 * この Array オブジェクトによって指定された SQL ARRAY 値の内容を取り出します。
		 * @param map SQL の型名の Java プログラミング言語のクラスへのマップが格納されている java.util.Map オブジェクト
		 * @return このオブジェクトによって指定された SQL 配列の順序付き要素が格納されている、Java プログラミング言語の配列
		 * @throws SQLException 配列へのアクセス中にエラーが発生した場合
		 */
		@SuppressWarnings("unchecked")
		public Object getArray(Map map) throws SQLException {
			return null;
		}

		/**
		 * この Array オブジェクトによって指定された SQL ARRAY 値の一部を取り出します。
		 * @param index 最初に取り出す要素の配列インデックス。最初の要素のインデックスは 1
		 * @param count 取り出す連続する SQL 配列要素の数
		 * @return 要素 index で始まり、最大で count の連続する SQL 配列要素が格納されている配列
		 * @throws SQLException 配列へのアクセス中にエラーが発生した場合
		 */
		public Object getArray(long index, int count) throws SQLException {
			return null;
		}

		/**
		 * この Array オブジェクトによって指定された SQL ARRAY 値の一部を取り出します。
		 * @param index 最初に取り出す要素の配列インデックス。最初の要素のインデックスは 1
		 * @param count 取り出す連続する SQL 配列要素の数
		 * @param map SQL の型名とそれらがマッピングされる Java プログラミング言語のクラスが格納されている java.util.Map オブジェクト
		 * @return この Array オブジェクトによって指定された SQL ARRAY 値の、要素 index で始まり、最大で count の連続する要素が格納されている配列
		 * @throws SQLException 配列へのアクセス中にエラーが発生した場合
		 */
		@SuppressWarnings("unchecked")
		public Object getArray(long index, int count, Map map) throws SQLException {
			return null;
		}

		/**
		 * この Array オブジェクトによって指定された SQL ARRAY 値の要素が格納されている結果セットを取得します。
		 * @return この Array オブジェクトによって指定された配列の要素ごとに 1 行が格納されている ResultSet オブジェクト。行はインデックスに基づく昇順で並べられている
		 * @throws SQLException 配列へのアクセス中にエラーが発生した場合
		 */
		public ResultSet getResultSet() throws SQLException {
			return null;
		}

		/**
		 * この Array オブジェクトによって指定された SQL ARRAY 値の要素を含む結果セットを取得します。
		 * @param map SQL ユーザ定義型の Java プログラミング言語のクラスへのマッピングを格納する 
		 * @return この Array オブジェクトによって指定された配列の要素ごとに 1 行が格納されている ResultSet オブジェクト
		 * @throws SQLException 配列へのアクセス中にエラーが発生した場合
		 */
		@SuppressWarnings("unchecked")
		public ResultSet getResultSet(Map map) throws SQLException {
			return null;
		}

		/**
		 * インデックス index で始まり、最大で count の連続した部分配列の要素が格納されている結果セットを取得します。
		 * @param index 最初に取り出す要素の配列インデックス。最初の要素のインデックスは 1
		 * @param count 取り出す連続する SQL 配列要素の数
		 * @return この Array オブジェクトによって指定された SQL 配列の、インデックス index で始まり、最大で count の連続した要素が格納されている ResultSet オブジェクト
		 * @throws SQLException 配列へのアクセス中にエラーが発生した場合
		 */
		public ResultSet getResultSet(long index, int count) throws SQLException {
			return null;
		}

		/**
		 * インデックス index で始まり、最大で count の連続した要素が格納されている部分配列の要素を保持する結果セットを取得します。
		 * @param index 最初に取り出す要素の配列インデックス。最初の要素のインデックスは 1
		 * @param count 取り出す連続する SQL 配列要素の数
		 * @param map SQL 型名の Java プログラミング言語のクラスへのマップが格納されている Map オブジェクト
		 * @return この Array オブジェクトによって指定された SQL 配列の、インデックス index で始まり、最大で count の連続した要素が格納されている ResultSet オブジェクト
		 * @throws SQLException 配列へのアクセス中にエラーが発生した場合
		 */
		@SuppressWarnings("unchecked")
		public ResultSet getResultSet(long index, int count, Map map) throws SQLException {
			return null;
		}

	    /**
	     * このメソッドは、Array オブジェクトを解放して、保持されているリソースを解放します。free メソッドが一度呼び出されたあとは、オブジェクトは無効になります。
	     *<p>
	     * free が呼び出されると、free 以外のメソッドを呼び出そうとしても、SQLException がスローされます。<br>
	     * free を複数回呼び出した場合、2 回目以降の free 呼び出しは何も行わないものとして扱われます。
	     * @throws SQLException Array のリソースの解放時にエラーが発生した場合
	     * @exception SQLFeatureNotSupportedException JDBC ドライバがこのメソッドをサポートしない場合
	     */
		public void free() throws SQLException { }

		/**
		 * オブジェクトの文字列表現を返します。
		 * @return このオブジェクトの文字列表現
		 */
		public String toString() {
			StringBuffer buffer = new StringBuffer("{");
			for (int i = 0; i < _objects.length; i++) {
				buffer.append((_objects[i] == null) ? null : _objects[i].toString());
				if (i < (_objects.length - 1)) {
					buffer.append(",");
				}
			}
			buffer.append("}");
			return buffer.toString();
		}
	}
}
