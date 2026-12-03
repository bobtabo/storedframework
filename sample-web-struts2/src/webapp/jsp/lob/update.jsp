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
	<s:form action="lob/update" enctype="multipart/form-data">

		<table class="update">
			<tr>
				<td class="label">ID</td>
				<td><s:label name="testLob" key="id" /></td>
			</tr>
			<tr>
				<td class="label">ファイル</td>
				<td>
					<s:if test="empty #testLob.hogeBlob">
						<s:file name="lobBean" key="upload" label="ファイル" size="100" />
					</s:if>
					<s:if test="not empty #testLob.hogeBlob">
    					<jsp:include page="/jsp/common/download.jsp">
    					    <jsp:param name="action" value="lob/update" />
    						<jsp:param name="index" value='<%= request.getAttribute("index") %>' />
    						<jsp:param name="label" value='<s:property value="testLob.hogeFileName"/>' />
						</jsp:include>
					</s:if>
				</td>
			</tr>
			<tr>
				<td class="label">コメント</td>
				<td><s:textarea name="testLob.hogeClob" rows="10" cols="80" cssClass="activeIme" /></td>
			</tr>
			<tr>
				<td class="label">作成日</td>
				<td><s:label name="testLob" key="createDate" /></td>
			</tr>
			<tr>
				<td class="label">更新日</td>
				<td><s:label name="testLob" key="updateDate" /></td>
			</tr>
		</table>

		<hr>

		<table>
			<tr>
				<td>
					<s:submit type="button" action="update!cancel" cssStyle="width:100px" label="戻る" />
				</td>
				<td>
					<s:hidden name="testLob.id" />
					<s:submit type="button" action="update" cssStyle="width:100px" label="更新" />
				</td>
			</tr>
		</table>

	</s:form>

 </tiles:putAttribute>
</tiles:insertDefinition>
	