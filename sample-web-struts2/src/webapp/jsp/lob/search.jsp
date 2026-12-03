<%--------------------------------------------------------------------------------------------
-- Stored Framework
-- 
-- Copyright (C) 2006 Satoshi Nagashiba, All Rights Reserved.
----------------------------------------------------------------------------------------------
-- 検索画面
-- 
-- author Satoshi Nagashiba
-- 
-- $Id: search.jsp 382 2009-01-21 07:43:15Z nagashiba $
--------------------------------------------------------------------------------------------%>
<%@ page pageEncoding="UTF-8" language="java" contentType="text/html;charset=UTF-8" %>
<%@ taglib uri="/struts-tags" prefix="s" %>
<%@ taglib uri="http://tiles.apache.org/tags-tiles" prefix="tiles" %>

<tiles:insertDefinition name="layout.default">
 <tiles:putAttribute name="content">

	<%-- contentsArea --%>
	<s:form action="search" >
		
		<p>検索･･･(AND条件で部分一致検索します)</p>
		<p>登録･･･(登録ボタン押下→登録画面へ遷移)</p>

		<table class="condition">
			<tr>
				<td class="label">ファイル名</td>
				<td><s:textfield name="lobBean.hogeFileName" size="50" maxlength="100"/></td>
			</tr>
		</table>

		<table>
			<tr>
				<td>
					<s:submit type="button" action="search!cancel" cssStyle="width:100px" value="戻る" />
				</td>
				<td>
					<s:submit type="button" action="search!search" cssStyle="width:100px" value="検索" />
				</td>
				<td>
					<s:submit type="button" action="search!save" cssStyle="width:100px" value="登録" />
				</td>
			</tr>
		</table>

		<hr>

        <%-- 検索一覧 --%>
        <s:include value="/jsp/lob/search_list.jsp" />

	</s:form>

 </tiles:putAttribute>
</tiles:insertDefinition>
