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
				<td><s:label name="testLob" key="id" /></td>
			</tr>
			<tr>
				<td class="label">ファイル名</td>
				<td>
					<s:if test="testLob.hogeBlob != null">
    					<jsp:include page="/jsp/common/download.jsp">
    					    <jsp:param name="action" value="lob/remove" />
    						<jsp:param name="index" value='<%= request.getAttribute("index") %>' />
    						<s:property id="hogeFileName" value="testLob.hogeFileName"/>
    						<jsp:param name="label" value="%{hogeFileName}" />
						</jsp:include>
					</s:if>
				</td>
			</tr>
			<tr>
				<td class="label">コメント</td>
				<td><s:label key="testLob.hogeClob" /></td>
			</tr>
			<tr>
				<td class="label">作成日</td>
				<td><s:label key="testLob.createDate" /></td>
			</tr>
			<tr>
				<td class="label">更新日</td>
				<td><s:label key="testLob.updateDate" /></td>
			</tr>
		</table>

		<hr>
		
		<table>
			<tr>
				<td>
					<s:submit type="button" action="remove!cancel" cssStyle="width:100px" label="戻る" />
				</td>
				<td>
					<s:hidden name="testLob.id" />
					<s:submit type="button" action="remove" cssStyle="width:100px" label="更新" />
				</td>
			</tr>
		</table>

	</s:form>

 </tiles:putAttribute>
</tiles:insertDefinition>
