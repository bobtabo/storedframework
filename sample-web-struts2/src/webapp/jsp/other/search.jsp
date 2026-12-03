<%--------------------------------------------------------------------------------------------
-- Stored Framework
-- 
-- Copyright (C) 2006 Satoshi Nagashiba, All Rights Reserved.
----------------------------------------------------------------------------------------------
-- 検索画面
-- 
-- author Satoshi Nagashiba
-- 
-- $Id: search.jsp 385 2009-01-21 08:00:36Z nagashiba $
--------------------------------------------------------------------------------------------%>
<%@ page pageEncoding="UTF-8" language="java" contentType="text/html;charset=UTF-8" %>
<%@ taglib uri="/struts-tags" prefix="s" %>
<%@ taglib uri="http://tiles.apache.org/tags-tiles" prefix="tiles" %>

<tiles:insertDefinition name="layout.default">
 <tiles:putAttribute name="content">

<%
	if (session.getAttribute("otherBean") == null) {
		String dataType = session.getAttribute("datatype").toString();
		if ("bfile".equals(dataType)) {
			session.setAttribute("otherBean", new org.stored.sample.entity.TestBfile());
		} else if ("bdouble".equals(dataType)) {
			session.setAttribute("otherBean", new org.stored.sample.entity.TestBinaryDouble());
		} else if ("bfloat".equals(dataType)) {
			session.setAttribute("otherBean", new org.stored.sample.entity.TestBinaryFloat());
		} else if ("datetime".equals(dataType)) {
	    	session.setAttribute("otherBean", new org.stored.sample.entity.TestDatetime());
		} else if ("orafloat".equals(dataType)) {
	    	session.setAttribute("otherBean", new org.stored.sample.entity.TestFloat());
		} else if ("oralong".equals(dataType)) {
	    	session.setAttribute("otherBean", new org.stored.sample.entity.TestLong());
		} else if ("mlslabel".equals(dataType)) {
	    	session.setAttribute("otherBean", new org.stored.sample.entity.TestMlslabel());
		} else if ("nchar".equals(dataType)) {
	    	session.setAttribute("otherBean", new org.stored.sample.entity.TestNchar());
		} else if ("nvchar".equals(dataType)) {
	    	session.setAttribute("otherBean", new org.stored.sample.entity.TestNvarchar2());
		} else if ("raw".equals(dataType)) {
	    	session.setAttribute("otherBean", new org.stored.sample.entity.TestRaw());
		} else if ("rowid".equals(dataType)) {
	    	session.setAttribute("otherBean", new org.stored.sample.entity.TestRowid());
		} else if ("xml".equals(dataType)) {
	    	session.setAttribute("otherBean", new org.stored.sample.entity.TestXmltype());
		}
	}
%>

	<%-- contentsArea --%>
	<s:form action="other/search" >
		
		<p>検索･･･(AND条件で部分一致検索します)</p>
		<p>登録･･･(登録ボタン押下→登録画面へ遷移)</p>

		<table class="condition">
			<tr>
				<td class="label">ファイル名</td>
				<td><s:textfield name="otherBean.hoge" size="50" maxlength="100"/></td>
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
        <s:include value="/jsp/other/search_list.jsp" />

	</s:form>

 </tiles:putAttribute>
</tiles:insertDefinition>
