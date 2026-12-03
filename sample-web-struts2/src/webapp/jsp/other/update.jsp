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
	<s:form action="other/update">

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
				<td class="label">作成日</td>
				<td><s:date name="otherBean.createDate" format="yyyy/MM/dd HH:mm:ss" /></td>
			</tr>
			<tr>
				<td class="label">更新日</td>
				<td><s:date name="otherBean.updateDate" format="yyyy/MM/dd HH:mm:ss" /></td>
			</tr>
		</table>

		<hr>

		<table>
			<tr>
				<td>
                    <s:submit type="button" action="update!cancel" cssStyle="width:100px" label="戻る" />
				</td>
				<td>
					<s:hidden name="otherBean.id" />
                    <s:submit type="button" action="update" cssStyle="width:100px" label="更新" />
				</td>
			</tr>
		</table>

	</s:form>

 </tiles:putAttribute>
</tiles:insertDefinition>
