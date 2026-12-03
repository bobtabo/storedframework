<%--------------------------------------------------------------------------------------------
-- Stored Framework
-- 
-- Copyright (C) 2006 Satoshi Nagashiba, All Rights Reserved.
----------------------------------------------------------------------------------------------
-- 共通エラー画面
-- 
-- author Satoshi Nagashiba
--------------------------------------------------------------------------------------------%>
<%@ page pageEncoding="UTF-8" language="java" contentType="text/html;charset=UTF-8" %>
<%@ taglib uri="/struts-tags" prefix="s" %>

<html>

<%-- ヘッダ --%>
<jsp:include page="header.jsp" />

<s:actionerror />

<P><s:property value="exception.message" /></P>
<P><s:property value="exceptionStack" /></P>

</html>