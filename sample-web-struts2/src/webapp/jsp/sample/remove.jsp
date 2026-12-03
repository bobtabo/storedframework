<%--------------------------------------------------------------------------------------------
-- Stored Framework
-- 
-- Copyright (C) 2006 Satoshi Nagashiba, All Rights Reserved.
----------------------------------------------------------------------------------------------
-- 削除画面
-- 
-- author Satoshi Nagashiba
--------------------------------------------------------------------------------------------%>
<%@ page pageEncoding="UTF-8" language="java" contentType="text/html;charset=UTF-8" %>
<%@ taglib uri="/struts-tags" prefix="s" %>
<%@ taglib uri="http://tiles.apache.org/tags-tiles" prefix="tiles" %>
<%@ page import="org.stored.sample.web.struts2.WebConstants" %>

<tiles:insertDefinition name="layout.default">
 <tiles:putAttribute name="content">

	<%-- contentsArea --%>
	<s:form action="remove" >

		<table class="update">
			<tr>
				<td class="label">ID</td>
				<td><s:property value="testTable".id" /></td>
			</tr>
			<tr>
				<td class="label">ほげ１</td>
				<td><s:property value="testTable.hoge1" /></td>
			</tr>
			<tr>
				<td class="label">ほげ２</td>
				<td><s:property value="testTable.hoge2" /></td>
			</tr>
			<tr>
				<td class="label">ほげ３</td>
				<td><s:property value="testTable2hoge3" /></td>
			</tr>
			<tr>
				<td class="label">作成日</td>
				<td><s:date name="testTable.createDate" format="yyyy/MM/dd HH:mm:ss" /></td>
			</tr>
			<tr>
				<td class="label">更新日</td>
				<td><s:date name="testTable.updateDate" format="yyyy/MM/dd HH:mm:ss" /></td>
			</tr>
		</table>

		<hr>
		
		<table>
			<tr>
				<td>
					<s:submit type="button" action="remove!cancel" cssStyle="width:100px" value="戻る" />
				</td>
				<td>
					<s:hidden name="testTable.id" />
					<s:submit type="button" action="remove" cssStyle="width:100px" value="削除" />
				</td>
			</tr>
		</table>

	</s:form>

 </tiles:putAttribute>
</tiles:insertDefinition>
