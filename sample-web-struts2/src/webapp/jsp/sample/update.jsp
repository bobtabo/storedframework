<%--------------------------------------------------------------------------------------------
-- Stored Framework
-- 
-- Copyright (C) 2006 Satoshi Nagashiba, All Rights Reserved.
----------------------------------------------------------------------------------------------
-- 更新画面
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
	<s:form action="sample/update" >

		<table class="update">
			<tr>
				<td class="label">ID</td>
				<td><s:property value="testTable.id" /></td>
			</tr>
			<tr>
				<td class="label">ほげ１</td>
				<td><s:textfield name="testTable.hoge1" size="50" /></td>
			</tr>
			<tr>
				<td class="label">ほげ２</td>
				<td><s:textfield name="testTable.hoge2" size="50" /></td>
			</tr>
			<tr>
				<td class="label">ほげ３</td>
				<td><s:textfield name="testTable.hoge3" size="50" /></td>
			</tr>
			<tr>
				<td class="label">作成日</td>
				<td><s:date name="createDate" format="yyyy/MM/dd HH:mm:ss" /></td>
			</tr>
			<tr>
				<td class="label">更新日</td>
				<td><s:date name="updateDate" format="yyyy/MM/dd HH:mm:ss" /></td>
			</tr>
		</table>

		<hr>

		<table>
			<tr>
				<td>
					<s:submit type="button" action="sample!cancel" cssStyle="width:100px" value="戻る" />
				</td>
				<td>
					<s:hidden name="testTable.id" />
					<s:submit type="button" action="sample" cssStyle="width:100px" value="更新" />
				</td>
			</tr>
		</table>

	</s:form>

 </tiles:putAttribute>
</tiles:insertDefinition>
