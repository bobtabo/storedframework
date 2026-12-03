/*
 * Stored Framework
 * 
 * Copyright (C) 2006 Satoshi Nagashiba, All Rights Reserved.
 */
package org.stored.sample.io;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.io.UnsupportedEncodingException;
import java.io.Writer;


/**
 * 出力ストリームを生成するクラスです。
 * 
 * @author <a href="mailto:sato-vista@tbb.t-com.ne.jp">Satoshi Nagashiba</a>
 * @version $Revision: 403 $ $Date: 2009-01-23 15:50:48 +0900 $
 */
public final class WriterFactory implements Encode {

    /**
     * 出力ストリームを取得する
     * @param path ファイル出力先
     * @return 出力ストリーム
     * @throws UnsupportedEncodingException サポート外のエンコーディング例外
     * @throws FileNotFoundException ファイル作成例外
     */
    public static PrintWriter getWriter(String path)
    	throws UnsupportedEncodingException, FileNotFoundException {
        return getWriter(new File(path));
    }

    /**
     * 出力ストリームを取得する
     * @param path ファイル出力先
     * @param encode エンコード
     * @return 出力ストリーム
     * @throws UnsupportedEncodingException サポート外のエンコーディング例外
     * @throws FileNotFoundException ファイル作成例外
     */
    public static PrintWriter getWriter(String path, String encode)
            throws UnsupportedEncodingException, FileNotFoundException {
        return getWriter(new File(path), SJIS);
    }

    /**
     * 出力ストリームを取得する
     * @param file ファイルオブジェクト
     * @return 出力ストリーム
     * @throws UnsupportedEncodingException サポート外のエンコーディング例外
     * @throws FileNotFoundException ファイル作成例外
     */
    public static PrintWriter getWriter(File file)
    	throws UnsupportedEncodingException, FileNotFoundException {
        return getWriter(file, SJIS);
    }

    /**
     * 出力ストリームを取得する
     * @param file ファイルオブジェクト
     * @param encode エンコード
     * @return 出力ストリーム
     * @throws UnsupportedEncodingException サポート外のエンコーディング例外
     * @throws FileNotFoundException ファイル作成例外
     */
    public static PrintWriter getWriter(File file, String encode)
            throws UnsupportedEncodingException, FileNotFoundException {
        return new PrintWriter(new BufferedWriter(new OutputStreamWriter(
                new FileOutputStream(file), encode)));
    }

    /**
     * 出力ストリームを取得する
     * @param file ファイルオブジェクト
     * @param encode エンコード
     * @return 出力ストリーム
     * @throws UnsupportedEncodingException サポート外のエンコーディング例外
     * @throws FileNotFoundException ファイル作成例外
     */
    public static BufferedWriter getWriter(OutputStream os, String encode)
            throws UnsupportedEncodingException, FileNotFoundException {
        return new BufferedWriter(new OutputStreamWriter(os, encode));
    }

    /**
     * 出力ストリームを閉じる。
     * @param writer
     */
    public static void close(Writer writer){
        if(writer != null){
        	try {
        		writer.close();
        	}
        	catch (IOException e) {
        		
        	}
            writer = null;
        }
    }
}
