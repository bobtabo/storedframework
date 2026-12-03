<%--------------------------------------------------------------------------------------------
-- Stored Framework
-- 
-- Copyright (C) 2006 Satoshi Nagashiba, All Rights Reserved.
----------------------------------------------------------------------------------------------
-- 登録画面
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
	<s:form action="lob" enctype="multipart/form-data">

		<table class="update">
			<tr>
				<td class="label">ファイル</td>
				<td><s:file name="lobBean" key="upload" label="ファイル" size="100" /></td>
				
			</tr>
			<tr>
				<td class="label">コメント</td>
				<td><s:textarea name="lobBean.hogeClob" rows="10" cols="80" cssClass="activeIme" /></td>
			</tr>
		</table>

		<hr>

		<table>
			<tr>
				<td>
					<s:submit type="button" action="lob!cancel" cssStyle="width:100px" value="戻る" />
				</td>
				<td>
					<s:submit type="button" action="lob!save" cssStyle="width:100px" value="登録" />
				</td>
			</tr>
		</table>

	</s:form>

 </tiles:putAttribute>
</tiles:insertDefinition>
