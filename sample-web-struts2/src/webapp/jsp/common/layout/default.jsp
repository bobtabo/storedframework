<%--------------------------------------------------------------------------------------------
-- Stored Framework
-- 
-- Copyright (C) 2006 Satoshi Nagashiba, All Rights Reserved.
----------------------------------------------------------------------------------------------
-- レイアウト画面
-- 
-- author Satoshi Nagashiba
--------------------------------------------------------------------------------------------%>
<%@ page pageEncoding="UTF-8" language="java" contentType="text/html;charset=UTF-8" %>
<%@ taglib uri="/struts-tags" prefix="s" %>
<%@ taglib uri="http://tiles.apache.org/tags-tiles" prefix="tiles" %>

<html>
   <head>
      <meta http-equiv="Content-Type" content="text/html; charset=Shift_JIS" >
      <title><tiles:getAsString name="title" /></title>
      <link rel="stylesheet" type="text/css" href="<%= request.getContextPath() %>/css/default.css" />  
      <script src="<%= request.getContextPath() %>/js/script.js"></script>
      <script>
      <!--
        window.onload = function () {
          context = '<%= request.getContextPath() %>';
        }
      //-->
      </script>
   </head>
   <s:head/>
   <body>
      <table border="0" cellspacing="0" cellpadding="1" width="100%">
        <tr>
          <tiles:insertAttribute name="header" />
        </tr>
        <tr>
          <tiles:insertAttribute name="content" />
        </tr>
        <tr>
          <tiles:insertAttribute name="footer" />
        </tr>
      </table>
   </body>
</html>