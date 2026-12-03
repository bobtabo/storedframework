<%--------------------------------------------------------------------------------------------
-- Stored Framework
-- 
-- Copyright (C) 2006 Satoshi Nagashiba, All Rights Reserved.
----------------------------------------------------------------------------------------------
-- ページャー
-- 
-- author Satoshi Nagashiba
--------------------------------------------------------------------------------------------%>
<%@ page pageEncoding="UTF-8" language="java" contentType="text/html;charset=UTF-8" %>
<%@ taglib uri="/struts-tags" prefix="s" %>
<%@ taglib uri="http://storedframework.sourceforge.jp/tags-sample" prefix="sample" %>

<%
	String collection = request.getParameter("collection");
	String action = request.getParameter("action");
	String event = request.getParameter("event");
	String width = request.getParameter("width");
%>

	<table width="<%= width %>" border="0">
		<tr>
			<td>
   				<%-- 頁番号出力（改ページ情報をリクエストに設定）--%>
				<sample:pageNumber collection="<%= collection %>" page='<%= (String) pageContext.findAttribute("pageNum") %>' />
			</td>
			<td align="right">
			   	<%-- 改頁ボタン出力（改ページ情報をリクエストに設定）--%>
				<sample:pageButton collection="<%= collection %>"
					page='<%= (String) pageContext.findAttribute("pageNum") %>' action="<%= action %>" event="<%= event %>" />
			</td>
		</tr>
	</table>
