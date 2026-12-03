<%--------------------------------------------------------------------------------------------
-- Stored Framework
-- 
-- Copyright (C) 2006 Satoshi Nagashiba, All Rights Reserved.
----------------------------------------------------------------------------------------------
-- 検索画面
-- 
-- author Satoshi Nagashiba
--------------------------------------------------------------------------------------------%>
<%@ page pageEncoding="UTF-8" language="java" contentType="text/html;charset=UTF-8" %>
<%@ taglib uri="/struts-tags" prefix="s" %>
<%@ taglib uri="http://tiles.apache.org/tags-tiles" prefix="tiles" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<tiles:insertDefinition name="layout.default">
 <tiles:putAttribute name="content">

<head>
    <script language="javascript">
    <!--
        /**
         * 戻る処理を実行します
         */
        function cancel() {
        	doSubmit(document.forms[0], '<%= request.getContextPath() %>', '/sample', 'search', 'cancel');
		}

        /**
         * 検索処理を実行します
         */
        function search() {
        	doSubmit(document.forms[0], '<%= request.getContextPath() %>', '/sample', 'search', 'search');
		}

        /**
         * 登録処理を実行します
         */
        function save() {
        	doSubmit(document.forms[0], '<%= request.getContextPath() %>', '/sample', 'search', 'save');
		}

        /**
         * 登録処理を実行します
         */
        function download() {
        	doSubmit(document.forms[0], '<%= request.getContextPath() %>', '/sample', 'search', 'download');
		}
    -->
    </script>
</head>

<body>

	<%-- contentsArea --%>
	<s:form theme="simple" validate="true">
		
		<p>検索･･･(AND条件で部分一致検索します)</p>
		<p>登録･･･(ほげ１ or ほげ２ or ほげ３を入力して登録ボタン押下)</p>

		<table class="condition">
			<tr>
				<td class="label">ほげ１</td>
				<td><s:textfield id="sampleInputBean.hoge1" name="sampleInputBean.hoge1" size="50" /></td>
			</tr>

			<tr>
				<td class="label">ほげ２</td>
				<td><s:textfield id="sampleInputBean.hoge2" name="sampleInputBean.hoge2" size="50" /></td>
			</tr>

			<tr>
				<td class="label">ほげ３</td>
				<td><s:textfield id="sampleInputBean.hoge3" name="sampleInputBean.hoge3" size="50" /></td>
			</tr>
			<tr>
				<td class="label">検索方法</td>
				<td>
					<s:select name="sampleInputBean.process" list="#session.PROCESSES" listKey="value" listValue="label" />
				</td>
			</tr>
		</table>

		<table>
			<tr>
				<td>
					<s:submit type="button" cssStyle="width:100px" value="戻る" onclick="cancel(); return false;" />
				</td>
				<td>
					<s:submit type="button" cssStyle="width:100px" value="検索" onclick="search(); return false;" />
				</td>
				<td>
					<s:submit type="button" cssStyle="width:100px" value="登録" onclick="save(); return false;" />
				</td>
				<td>
				    <c:if test="${empty #session.LIST}">
				      <s:submit type="button" cssStyle="width:100px" value="ダウンロード" disabled="true" />
				    </c:if>
				    <c:if test="${not empty #session.LIST}">
					  <s:submit type="button" cssStyle="width:100px" value="ダウンロード" onclick="download(); return false;" />
				    </c:if>
				</td>
			</tr>
		</table>

		<hr>

        <%-- 検索一覧 --%>
        <s:include value="/jsp/sample/search_list.jsp" />

	</s:form>

</body>

 </tiles:putAttribute>
</tiles:insertDefinition>
