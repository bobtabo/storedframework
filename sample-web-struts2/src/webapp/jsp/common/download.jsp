<%--------------------------------------------------------------------------------------------
-- Stored Framework
-- 
-- Copyright (C) 2006 Satoshi Nagashiba, All Rights Reserved.
----------------------------------------------------------------------------------------------
-- ファイルリンク
-- 
-- author Satoshi Nagashiba
--------------------------------------------------------------------------------------------%>
<%@ page pageEncoding="UTF-8" language="java" contentType="text/html;charset=UTF-8" %>
<%@ taglib uri="/struts-tags" prefix="s" %>

<%
	String action = request.getContextPath() + "/" + request.getParameter("action") + ".do";
%>

<script language="javascript">
<!--

    /**
     * ダウンロードを実行します
     */
    function download() {
        var param = '?event=download&index=' + <%= request.getParameter("index") %>;
        document.forms[0].action = "<%= action %>" + param;
        document.forms[0].submit();
        return;
    }
-->
</script>

<s:a href="javascript:download()">
	<%= request.getParameter("label") %>
</s:a>