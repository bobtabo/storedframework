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
	<s:form action="other/remove" >

		<table class="update">
			<tr>
				<td class="label">ID</td>
				<td><s:label name="otherBean" key="id" /></td>
			</tr>
			<tr>
				<td class="label">値</td>
				<td><s:label name="otherBean" key="hoge" /></td>
			</tr>
			<tr>
				<td class="label">コメント</td>
				<td><s:label name="otherBean" key="hogeClob" /></td>
			</tr>
			<tr>
				<td class="label">作成日</td>
				<td><s:label name="otherBean" key="createDate" /></td>
			</tr>
			<tr>
				<td class="label">更新日</td>
				<td><s:label name="otherBean" key="updateDate" /></td>
			</tr>
		</table>

		<hr>
		
		<table>
			<tr>
				<td>
                    <s:submit type="button" action="remove!cancel" cssStyle="width:100px" label="戻る" />
				</td>
				<td>
					<s:hidden name="otherBean.id" />
                    <s:submit type="button" action="remove" cssStyle="width:100px" label="更新" />
				</td>
			</tr>
		</table>

	</s:form>

 </tiles:putAttribute>
</tiles:insertDefinition>
