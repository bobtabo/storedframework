/*
 * Stored Framework
 * 
 * Copyright (C) 2006 Satoshi Nagashiba, All Rights Reserved.
 */
package org.stored.sample.web.report;

import java.io.BufferedWriter;
import java.io.IOException;
import java.util.Collection;
import java.util.Iterator;

import org.stored.sample.entity.TestTable;
import org.stored.sample.io.report.CsvReportGenerator;
import org.stored.sample.util.DateUtils;

/**
 * CSV帳票データを生成するクラスです。 
 *
 * @author <a href="mailto:sato-vista@tbb.t-com.ne.jp">Satoshi Nagashiba</a>
 * @version $Revision: 351 $ $Date: 2009-01-14 20:15:42 +0900 $
 */
public class SampleReportGenerator extends CsvReportGenerator {

    /**
     * {@inheritDoc}
     */
	@Override
	@SuppressWarnings("unchecked")
	protected void print(Collection collection) throws IOException {
		StringBuffer buffer = new StringBuffer();

		BufferedWriter writer = (BufferedWriter) getWriter();

		for (Iterator it = collection.iterator(); it.hasNext();) {
			TestTable testTable = (TestTable) it.next();
			buffer.append(testTable.getId());
			buffer.append(",");
			buffer.append(testTable.getHoge1());
			buffer.append(",");
			buffer.append(testTable.getHoge2());
			buffer.append(",");
			buffer.append(testTable.getHoge3());
			buffer.append(",");
			buffer.append(DateUtils.dateToString(testTable.getCreateDate()));
			buffer.append(",");
			buffer.append(DateUtils.dateToString(testTable.getUpdateDate()));
			buffer.append("\n");
			
			writer.write(buffer.toString());
			buffer.delete(0, buffer.toString().length());
		}
	}
}
