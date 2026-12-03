/*
 * Stored Framework
 * 
 * Copyright (C) 2006 Satoshi Nagashiba, All Rights Reserved.
 */
package org.stored.sql.data;

/* $Id: OracleObjectTypeData.java 290 2008-06-16 16:07:35Z nagashiba $ */

import java.io.InputStream;
import java.io.Reader;
import java.math.BigDecimal;
import java.net.URL;
import java.sql.Array;
import java.sql.Blob;
import java.sql.Clob;
import java.sql.Date;
import java.sql.Ref;
import java.sql.SQLData;
import java.sql.SQLException;
import java.sql.SQLInput;
import java.sql.SQLOutput;
import java.sql.Struct;
import java.sql.Time;
import java.sql.Timestamp;

/**
 * オブジェクト型のデータ値を格納する汎用クラスです。
 * 
 * @author <a href="mailto:sato-vista@tbb.t-com.ne.jp">Satoshi Nagashiba</a>
 * @version $Revision: 290 $ $Date: 2008-06-17 01:07:35 +0900 (Tue, 17 Jun 2008) $
 * @since 1.0.0
 */
public class OracleObjectTypeData implements SQLData {

	/** データストリームの値の オブジェクト型の名前 */
	private String _type;

	/** データ */
	private Object[] _value;
	
	/**
	 * コンストラクタ
	 * @param type データストリームの値の オブジェクト型の名前
	 * @param value データ
	 */
	public OracleObjectTypeData(String type, Object[] value) {
		_type = type;
		_value = value;
	}
	
	/**
	 * このオブジェクトが表す SQL ユーザ定義型の完全指定名を返します。
	 */
	public String getSQLTypeName() throws SQLException {
		return _type;
	}

	/**
	 * データベースから読み出したデータをこのオブジェクトに設定します。
	 * @param stream 入力 SQL データストリーム
	 * @param typeName データストリームの値の SQL タイプ
	 */
	public void readSQL(SQLInput stream, String typeName) throws SQLException {
		_type = typeName;
		for (int i = 0; i < _value.length; i++) {
			if (_value[i] instanceof String) {
				_value[i] = stream.readString();
			} 
			else if (_value[i] instanceof Boolean) {
				_value[i] = Boolean.valueOf(stream.readBoolean());
			} 
			else if (_value[i] instanceof Byte) {
				_value[i] = new Byte(stream.readByte());
			} 
			else if (_value[i] instanceof Short) {
				_value[i] = new Short(stream.readShort());
			} 
			else if (_value[i] instanceof Integer) {
				_value[i] = new Integer(stream.readInt());
			} 
			else if (_value[i] instanceof Long) {
				_value[i] = new Long(stream.readLong());
			} 
			else if (_value[i] instanceof Float) {
				_value[i] = new Float(stream.readFloat());
			} 
			else if (_value[i] instanceof Double) {
				_value[i] = new Double(stream.readDouble());
			} 
			else if (_value[i] instanceof BigDecimal) {
				_value[i] = stream.readBigDecimal();
			} 
			else if (_value[i] instanceof Date) {
				_value[i] = stream.readDate();
			} 
			else if (_value[i] instanceof Time) {
				_value[i] = stream.readTime();
			} 
			else if (_value[i] instanceof Timestamp) {
				_value[i] = stream.readTimestamp();
			} 
			else if (_value[i] instanceof Reader) {
				_value[i] = stream.readCharacterStream();
			} 
			else if (_value[i] instanceof InputStream) {
				_value[i] = stream.readBinaryStream();
			} 
			else if (_value[i] instanceof SQLData) {
				_value[i] = stream.readObject();
			} 
			else if (_value[i] instanceof Ref) {
				_value[i] = stream.readRef();
			} 
			else if (_value[i] instanceof Blob) {
				_value[i] = stream.readBlob();
			} 
			else if (_value[i] instanceof Clob) {
				_value[i] = stream.readClob();
			} 
			else if (_value[i] instanceof Struct) {
				_value[i] = stream.readObject();
			} 
			else if (_value[i] instanceof Array) {
				_value[i] = stream.readArray();
			} 
			else if (_value[i] instanceof URL) {
				_value[i] = stream.readURL();
	        }
		}
	}

	/**
	 * このオブジェクトを指定された SQL データストリームに書き込みます。
	 * @param stream 出力 SQL データストリーム
	 */
	public void writeSQL(SQLOutput stream) throws SQLException {
		for (int i = 0; i < _value.length; i++) {
			if (_value[i] instanceof String) {
				stream.writeString((String) _value[i]);
			} 
			else if (_value[i] instanceof Boolean) {
				stream.writeBoolean(((Boolean) _value[i]).booleanValue());
			} 
			else if (_value[i] instanceof Byte) {
				stream.writeByte(((Byte) _value[i]).byteValue());
			} 
			else if (_value[i] instanceof Short) {
				stream.writeShort(((Short) _value[i]).shortValue());
			} 
			else if (_value[i] instanceof Integer) {
				stream.writeInt(((Integer) _value[i]).intValue());
			} 
			else if (_value[i] instanceof Long) {
				stream.writeLong(((Long) _value[i]).longValue());
			} 
			else if (_value[i] instanceof Float) {
				stream.writeFloat(((Float) _value[i]).floatValue());
			} 
			else if (_value[i] instanceof Double) {
				stream.writeDouble(((Double) _value[i]).doubleValue());
			} 
			else if (_value[i] instanceof BigDecimal) {
				stream.writeBigDecimal((BigDecimal) _value[i]);
			} 
			else if (_value[i] instanceof Date) {
				stream.writeDate((Date) _value[i]);
			} 
			else if (_value[i] instanceof Time) {
				stream.writeTime((Time) _value[i]);
			} 
			else if (_value[i] instanceof Timestamp) {
				stream.writeTimestamp((Timestamp) _value[i]);
			} 
			else if (_value[i] instanceof Reader) {
				stream.writeCharacterStream((Reader) _value[i]);
			} 
			else if (_value[i] instanceof InputStream) {
				stream.writeBinaryStream((InputStream) _value[i]);
			} 
			else if (_value[i] instanceof SQLData) {
				stream.writeObject((SQLData) _value[i]);
			} 
			else if (_value[i] instanceof Ref) {
				stream.writeRef((Ref) _value[i]);
			} 
			else if (_value[i] instanceof Blob) {
				stream.writeBlob((Blob) _value[i]);
			} 
			else if (_value[i] instanceof Clob) {
				stream.writeClob((Clob) _value[i]);
			} 
			else if (_value[i] instanceof Struct) {
				stream.writeStruct((Struct) _value[i]);
			} 
			else if (_value[i] instanceof Array) {
				stream.writeArray((Array) _value[i]);
			} 
			else if (_value[i] instanceof URL) {
				stream.writeURL((URL) _value[i]);
	        }
		}
	}
}
