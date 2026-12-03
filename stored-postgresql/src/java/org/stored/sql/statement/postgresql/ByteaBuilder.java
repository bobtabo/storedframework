/*
 * Stored Framework
 * 
 * Copyright (C) 2006 Satoshi Nagashiba, All Rights Reserved.
 */
package org.stored.sql.statement.postgresql;

/* $Id: ByteaBuilder.java 465 2009-04-01 14:43:20Z nagashiba $ */

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.SQLException;

import org.postgresql.PGConnection;
import org.postgresql.jdbc3.Jdbc3Blob;
import org.postgresql.largeobject.LargeObjectManager;
import org.stored.sql.parameter.Parameter;
import org.stored.sql.statement.StatementBuilder;

/**
 * BLOB型パラメータのステートメント設定を行うクラスです。
 * 
 * @author <a href="mailto:sato-vista@tbb.t-com.ne.jp">Satoshi Nagashiba</a>
 * @version $Revision: 465 $ $Date: 2009-04-01 23:43:20 +0900 (Wed, 01 Apr 2009) $
 * @since 1.0.0.0
 */
public class ByteaBuilder implements StatementBuilder {
	
    /**
     * {@inheritDoc}
     */
	@Override
	public void build(Connection con, CallableStatement statement, 
			int index,	Parameter parameter) throws SQLException {
		PGConnection pgcon = (PGConnection) con;
		LargeObjectManager manager = pgcon.getLargeObjectAPI();
		long oid = manager.createLO(LargeObjectManager.WRITE);

		Jdbc3Blob blob = new Jdbc3Blob(pgcon, oid);

		InputStream stream = (InputStream) parameter.getValue();

		byte[] data = new byte[4096];

		try {
			OutputStream outstream = blob.setBinaryStream(1L);

			int leng = -1;
			while ((leng = stream.read(data)) != -1) {
				outstream.write(data, 0, leng);
			}
			stream.close();
			outstream.flush();
			outstream.close();
			
			statement.setBlob(index, blob);
		}
	    catch (IOException e) {
	    	throw new SQLException(e.getMessage());
	    }
	}
}
