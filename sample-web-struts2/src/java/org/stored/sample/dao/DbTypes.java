/*
 * Stored Framework
 * 
 * Copyright (C) 2006 Satoshi Nagashiba, All Rights Reserved.
 */
package org.stored.sample.dao;

/* $Id: DbTypes.java 406 2009-01-23 06:51:07Z nagashiba $ */

import java.sql.Types;

import oracle.jdbc.OracleTypes;

/**
 * データベース種別によって SQL 型を変換するクラスです。
 * 
 * @author <a href="mailto:sato-vista@tbb.t-com.ne.jp">Satoshi Nagashiba</a>
 * @version $Revision: 406 $ $Date: 2009-01-23 15:51:07 +0900 $
 */
public class DbTypes {
	
	/** ORACLE であることを意味します */
	private static final String ORACLE = "oracle";
	
	/** PostgreSQL であることを意味します */
	private static final String POSTGRESQL = "postgresql";
	
	/** MySQL であることを意味します */
	private static final String MYSQL = "mysql";
	
    
	/** データベース種別 */
	private String _detabeseType;
	
	/**
	 * コンストラクタ
	 * @param detabeseType データベース種別
	 */
	protected DbTypes(String detabeseType) {
		_detabeseType = detabeseType;
	}
	
	/**
	 * データベースが ORACLE であるか確認します。
	 * @return true、false
	 */
    public boolean isOracle() {
    	return ORACLE.equals(_detabeseType);
    }
	
	/**
	 * データベースが PostgreSQL であるか確認します。
	 * @return true、false
	 */
    public boolean isPostgreSQL() {
    	return POSTGRESQL.equals(_detabeseType);
    }
	
	/**
	 * データベースが MySQL であるか確認します。
	 * @return true、false
	 */
    public boolean isMySQL() {
    	return MYSQL.equals(_detabeseType);
    }
    
    /**
     * SQL 型変換例外をスローします。
     * @return 戻り値は返されない
     * @throws RuntimeException SQL 型を変換できない場合
     */
    protected int typesError() throws RuntimeException {
    	throw new RuntimeException("このデータ型はサポートしていません。");
    }

//  ---------------------------------------------------------------------- 各データベース共通

    public int getBIT() {
		return isOracle() ? OracleTypes.BIT : Types.BIT;
	};

	public int getTINYINT() {
		return isOracle() ? OracleTypes.TINYINT : Types.TINYINT;
	};

	public int getSMALLINT() {
		return isOracle() ? OracleTypes.SMALLINT : Types.SMALLINT;
	};

	public int getINTEGER() {
		return isOracle() ? OracleTypes.INTEGER : Types.INTEGER;
	};

	public int getBIGINT() {
		return isOracle() ? OracleTypes.BIGINT : Types.BIGINT;
	};

	public int getFLOAT() {
		return isOracle() ? OracleTypes.FLOAT : Types.FLOAT;
	};

	public int getREAL() {
		return isOracle() ? OracleTypes.REAL : Types.REAL;
	};

	public int getDOUBLE() {
		return isOracle() ? OracleTypes.DOUBLE : Types.DOUBLE;
	};

	public int getNUMERIC() {
		return isOracle() ? OracleTypes.NUMERIC : Types.NUMERIC;
	};

	public int getDECIMAL() {
		return isOracle() ? OracleTypes.DECIMAL : Types.DECIMAL;
	};

	public int getCHAR() {
		return isOracle() ? OracleTypes.CHAR : Types.CHAR;
	};

	public int getVARCHAR() {
		return isOracle() ? OracleTypes.VARCHAR : Types.VARCHAR;
	};

	public int getLONGVARCHAR() {
		return isOracle() ? OracleTypes.LONGVARCHAR : Types.LONGVARCHAR;
	};

	public int getDATE() {
		return isOracle() ? OracleTypes.DATE : Types.DATE;
	};

	public int getTIME() {
		return isOracle() ? OracleTypes.TIME : Types.TIME;
	};

	public int getTIMESTAMP() {
		return isOracle() ? OracleTypes.TIMESTAMP : Types.TIMESTAMP;
	};

	public int getBINARY() {
		return isOracle() ? OracleTypes.BINARY : Types.BINARY;
	};

	public int getVARBINARY() {
		return isOracle() ? OracleTypes.VARBINARY : Types.VARBINARY;
	};

	public int getLONGVARBINARY() {
		return isOracle() ? OracleTypes.LONGVARBINARY : Types.LONGVARBINARY;
	};

	public int getBLOB() {
		return isOracle() ? OracleTypes.BLOB : Types.BLOB;
	};

	public int getCLOB() {
		return isOracle() ? OracleTypes.CLOB : Types.CLOB;
	};

	public int getSTRUCT() {
		return isOracle() ? OracleTypes.STRUCT : Types.STRUCT;
	};

	public int getARRAY() {
		return isOracle() ? OracleTypes.ARRAY : Types.ARRAY;
	};

	public int getREF() {
		return isOracle() ? OracleTypes.REF : Types.REF;
	};

	public int getJAVA_OBJECT() {
		return isOracle() ? OracleTypes.JAVA_OBJECT : Types.JAVA_OBJECT;
	};

	public int getNULL() {
		return isOracle() ? OracleTypes.NULL : Types.NULL;
	};

	public int getOTHER() {
		return isOracle() ? OracleTypes.OTHER : Types.OTHER;
	};

	public int getDATALINK() {
		return isOracle() ? OracleTypes.DATALINK : Types.DATALINK;
	};

	public int getBOOLEAN() {
		return isOracle() ? OracleTypes.BOOLEAN : Types.BOOLEAN;
	};


	public int getDISTINCT() {
		return isOracle() ? typesError() : Types.DISTINCT;
	};

//---------------------------------------------------------------------- ORACLE 固有
	
	@SuppressWarnings("deprecation")
    public int getTIMESTAMPNS() {
		return isOracle() ? OracleTypes.TIMESTAMPNS : typesError();
	};

	public int getTIMESTAMPTZ() {
		return isOracle() ? OracleTypes.TIMESTAMPTZ : typesError();
	};

	public int getTIMESTAMPLTZ() {
		return isOracle() ? OracleTypes.TIMESTAMPLTZ : typesError();
	};

	public int getINTERVALYM() {
		return isOracle() ? OracleTypes.INTERVALYM : typesError();
	};

	public int getINTERVALDS() {
		return isOracle() ? OracleTypes.INTERVALDS : typesError();
	};

	public int getROWID() {
		return isOracle() ? OracleTypes.ROWID : typesError();
	};

	public int getCURSOR() {
		return isOracle() ? OracleTypes.CURSOR : getOTHER();
	};

	public int getBFILE() {
		return isOracle() ? OracleTypes.BFILE : typesError();
	};

	public int getOPAQUE() {
		return isOracle() ? OracleTypes.OPAQUE : typesError();
	};

	public int getJAVA_STRUCT() {
		return isOracle() ? OracleTypes.JAVA_STRUCT : typesError();
	};

	public int getPLSQL_INDEX_TABLE() {
		return isOracle() ? OracleTypes.PLSQL_INDEX_TABLE : typesError();
	};

	public int getBINARY_FLOAT() {
		return isOracle() ? OracleTypes.BINARY_FLOAT : typesError();
	};

	public int getBINARY_DOUBLE() {
		return isOracle() ? OracleTypes.BINARY_DOUBLE : typesError();
	};

	public int getNUMBER() {
		return isOracle() ? OracleTypes.NUMBER : getINTEGER();
	};

	public int getRAW() {
		return isOracle() ? OracleTypes.RAW : typesError();
	};

	public int getFIXED_CHAR() {
		return isOracle() ? OracleTypes.FIXED_CHAR : typesError();
	};
}
