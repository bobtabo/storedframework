<%--------------------------------------------------------------------------------------------
-- Stored Framework
-- 
-- Copyright (C) 2006 Satoshi Nagashiba, All Rights Reserved.
----------------------------------------------------------------------------------------------
-- 共通ヘッダ
-- 
-- author Satoshi Nagashiba
--------------------------------------------------------------------------------------------%>
<%@ page pageEncoding="UTF-8" language="java" contentType="text/html;charset=UTF-8" %>
<%@ taglib uri="/struts-tags" prefix="s" %>

<table border="0" cellspacing="0" cellpadding="1" width="100%">
	<tr>
		<td>
		  <u><h3>Stored Framework - Web Sample</h3></u>
		</td>
		<td align="right">
		  <a href="http://maven.apache.org/maven-1.x/start/download.html" target="_blank">
		    <img src="<%= request.getContextPath() %>/image/maven.png" style="border: 1px solid black" alt="Maven">
		  </a>
		</td>
	</tr>
	<tr>
	    <td>
	      <font color="red">
		    <s:actionerror />
	      </font>
	    </td>
	</tr>
</table>
