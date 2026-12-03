/*
 * Stored Framework
 * 
 * Copyright (C) 2006 Satoshi Nagashiba, All Rights Reserved.
 */
package org.stored.sql.statement.oracle;

/* $Id: BlobBuilder.java 464 2009-04-01 14:38:08Z nagashiba $ */

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.SQLException;

import oracle.jdbc.driver.OracleCallableStatement;
import oracle.sql.BLOB;

import org.stored.sql.parameter.Parameter;
import org.stored.sql.statement.StatementBuilder;

/**
 * BLOB型パラメータのステートメント設定を行うクラスです。
 * 
 * @author <a href="mailto:sato-vista@tbb.t-com.ne.jp">Satoshi Nagashiba</a>
 * @version $Revision: 464 $ $Date: 2009-04-01 23:38:08 +0900 (Wed, 01 Apr 2009) $
 * @since 1.0.0
 */
public class BlobBuilder implements StatementBuilder {

    /**
     * {@inheritDoc}
     */
	@Override
	public void build(Connection con, CallableStatement statement, 
			int index,	Parameter parameter) throws SQLException {
		InputStream stream = (InputStream) parameter.getValue();
		byte[] data = new byte[8192];

		BLOB blob = BLOB.createTemporary(con, false, BLOB.DURATION_SESSION);
		
		try {
			OutputStream outstream = blob.setBinaryStream(0L);

			int leng = -1;
			while ((leng = stream.read(data)) != -1) {
				outstream.write(data, 0, leng);
			}
			stream.close();
			outstream.flush();
			outstream.close();
			
			((OracleCallableStatement) statement).setBLOB(index, blob);
		}
	    catch (IOException e) {
	    	throw new SQLException(e.getMessage());
	    }
	}
}
