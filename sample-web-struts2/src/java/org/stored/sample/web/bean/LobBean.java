/*
 * Stored Framework
 * 
 * Copyright (C) 2006 Satoshi Nagashiba, All Rights Reserved.
 */
package org.stored.sample.web.bean;

/* $Id: LobBean.java 395 2009-01-23 06:36:39Z nagashiba $ */

import java.io.File;

import org.stored.sample.entity.TestLob;

/**
 * LOBビーンクラスです。
 * 
 * @author <a href="mailto:sato-vista@tbb.t-com.ne.jp">Satoshi Nagashiba</a>
 * @version $Revision: 395 $ $Date: 2009-01-23 15:36:39 +0900 $
 */
public class LobBean extends TestLob {

	/** シリアルバージョンID */
	private static final long serialVersionUID = 3933280693610562414L;

	/** アップロードファイル */
	private File upload;

	public File getUpload() {
		return upload;
	}

	public void setUpload(File upload) {
		this.upload = upload;
	}
}
