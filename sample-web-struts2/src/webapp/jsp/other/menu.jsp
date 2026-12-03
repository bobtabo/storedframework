<%--------------------------------------------------------------------------------------------
-- Stored Framework
-- 
-- Copyright (C) 2006 Satoshi Nagashiba, All Rights Reserved.
----------------------------------------------------------------------------------------------
-- メニュー画面
-- 
-- author Satoshi Nagashiba
-- 
-- $Id: menu.jsp 385 2009-01-21 08:00:36Z nagashiba $
--------------------------------------------------------------------------------------------%>
<%@ page pageEncoding="UTF-8" language="java" contentType="text/html;charset=UTF-8" %>
<%@ taglib uri="/struts-tags" prefix="s" %>

<html>
  <head>
    <meta http-equiv="Content-Type" content="text/html; charset=Shift_JIS" >
    <title>Stored Framework</title>
    <script src="<%= request.getContextPath() %>/js/script.js"></script>
  </head>

  <body>
    
	<table id="menuTable" width="50%">
		<tr>
			<td>
				<h3>その他データ型メニュー</h3>
				<ul>
					<li><s:a href="other/menu.do?event=success&datatype=bfile">BFILE</s:a></li>
				</ul>
				<ul>
					<li><s:a href="other/menu.do?event=success&datatype=bdouble">BINARY_DOUBLE</s:a></li>
				</ul>
				<ul>
					<li><s:a href="other/menu.do?event=success&datatype=bfloat">BINARY_FLOAT</s:a></li>
				</ul>
				<ul>
					<li><s:a href="other/menu.do?event=success&datatype=datetime">日付</s:a></li>
				</ul>
				<ul>
					<li><s:a href="other/menu.do?event=success&datatype=orafloat">FLOAT</s:a></li>
				</ul>
				<ul>
					<li><s:a href="other/menu.do?event=success&datatype=oralong">LONG</s:a></li>
				</ul>
				<ul>
					<li><s:a href="other/menu.do?event=success&datatype=mlslabel">MLSLABEL</s:a></li>
				</ul>
				<ul>
					<li><s:a href="other/menu.do?event=success&datatype=nchar">NCHAR</s:a></li>
				</ul>
				<ul>
					<li><s:a href="other/menu.do?event=success&datatype=nvchar">NVARCHAR2</s:a></li>
				</ul>
				<ul>
					<li><s:a href="other/menu.do?event=success&datatype=raw">RAW</s:a></li>
				</ul>
				<ul>
					<li><s:a href="other/menu.do?event=success&datatype=rowid">ROWID</s:a></li>
				</ul>
				<ul>
					<li><s:a href="other/menu.do?event=success&datatype=xml">XMLTYPE</s:a></li>
				</ul>
			</td>
		</tr>
	</table>

	<br>
	<br>
	<br>
	<br>
	
	<a href="http://sourceforge.jp/" target="_blank">
    	<img src="<%= request.getContextPath() %>/image/sourceforge.png" style="border: 0px solid black" alt="SourceForge.JP">
  	</a>

  </body>
</html>
