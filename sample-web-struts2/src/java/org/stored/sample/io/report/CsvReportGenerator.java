/*
 * Stored Framework
 * 
 * Copyright (C) 2006 Satoshi Nagashiba, All Rights Reserved.
 */
package org.stored.sample.io.report;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.Writer;
import java.util.Collection;

import org.stored.sample.io.Encode;
import org.stored.sample.io.WriterFactory;

/**
 * CSV帳票データを生成する為の基本クラスです。 
 *
 * @author <a href="mailto:sato-vista@tbb.t-com.ne.jp">Satoshi Nagashiba</a>
 * @version $Revision: 404 $ $Date: 2009-01-23 15:50:54 +0900 $
 */
public abstract class CsvReportGenerator implements ReportGenerator, Encode {
	
	/** ライター */
	private Writer writer;

	/**
	 * ライターを取得します。
	 * @return ライター
	 */
	public Writer getWriter() {
		return writer;
	}

	/**
	 * ライターを設定します。
	 * @param writer ライター
	 */
	public void setWriter(Writer writer) {
		this.writer = writer;
	}

    /**
     * {@inheritDoc}
     */
	@SuppressWarnings("unchecked")
    public InputStream generate(String path, Collection collection) throws IOException {
		//文字コード（SHIFT_JIS）指定でファイル出力
		setWriter(WriterFactory.getWriter(path, SJIS));
		print(collection);
		WriterFactory.close(getWriter());
		return new FileInputStream(path);
	}

    /**
     * {@inheritDoc}
     */
	@SuppressWarnings("unchecked")
	public void generate(OutputStream os, Collection collection)
			throws IOException {
		//文字コード（SHIFT_JIS）指定でファイル出力
		setWriter(WriterFactory.getWriter(os, SJIS));
		print(collection);
		WriterFactory.close(getWriter());
	}
    
    /**
     * CSV帳票データを出力します。
     * @param collection 帳票データを保持したコレクション
     * @throws IOException I/O例外
     */
	@SuppressWarnings("unchecked")
    protected abstract void print(Collection collection) throws IOException;
}
