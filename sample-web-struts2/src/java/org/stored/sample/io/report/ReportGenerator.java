/*
 * Stored Framework
 * 
 * Copyright (C) 2006 Satoshi Nagashiba, All Rights Reserved.
 */
package org.stored.sample.io.report;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Collection;

/**
 * 帳票データ生成を提供するインターフェースです。 
 *
 * @author <a href="mailto:sato-vista@tbb.t-com.ne.jp">Satoshi Nagashiba</a>
 * @version $Revision: 404 $ $Date: 2009-01-23 15:50:54 +0900 $
 */
public interface ReportGenerator {
	
	/**
     * 帳票データを作成します。
     * @param path ファイル出力先
     * @param collection 帳票データを保持したコレクション
     * @return 帳票データファイルの入力ストリーム
     * @throws IOException I/O例外
     */
	@SuppressWarnings("unchecked")
    public InputStream generate(String path, Collection collection) throws IOException;

	/**
     * 帳票データを作成します。
     * @param os 出力ストリーム
     * @param collection 帳票データを保持したコレクション
     * @throws IOException I/O例外
     */
	@SuppressWarnings("unchecked")
    public void generate(OutputStream os, Collection collection) throws IOException;
}
