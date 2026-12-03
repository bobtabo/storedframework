<%--------------------------------------------------------------------------------------------
-- Stored Framework
-- 
-- Copyright (C) 2006 Satoshi Nagashiba, All Rights Reserved.
----------------------------------------------------------------------------------------------
-- メニュー画面
-- 
-- author Satoshi Nagashiba
-- 
-- $Id: menu.jsp 394 2009-01-23 06:36:31Z nagashiba $
--------------------------------------------------------------------------------------------%>
<%@ page pageEncoding="UTF-8" language="java" contentType="text/html;charset=UTF-8" %>
<%@ taglib uri="/struts-tags" prefix="s" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<html>
  <head>
    <meta http-equiv="Content-Type" content="text/html; charset=Shift_JIS" >
    <title>Stored Framework</title>
    <script src="<%= request.getContextPath() %>/js/script.js"></script>
    <s:head/>
  </head>

  <body>
  
	<table id="menuTable" width="50%">
		<tr>
			<td width="10%">

    		<%-- データベース種別によってイメージを切り替える --%>
			<c:if test="${dbType == 'mysql'}">
				<a href="http://www-jp.mysql.com/" target="_blank">
    				<img src="<%= request.getContextPath() %>/image/mysql.png" style="border: 1px solid black" alt="MySQL">
  				</a>
    		</c:if>
			<c:if test="${dbType == 'oracle'}">
				<a href="http://www.oracle.co.jp/" target="_blank">
    				<img src="<%= request.getContextPath() %>/image/oracle.png" style="border: 1px solid black" alt="Oracle">
  				</a>
    		</c:if>
			<c:if test="${dbType == 'postgresql'}">
				<a href="http://www.postgresql.org/" target="_blank">
    				<img src="<%= request.getContextPath() %>/image/postgresql.png" style="border: 1px solid black" alt="PostgreSQL">
  				</a>
    		</c:if>

			</td>
			<td width="10%">
				<a href="http://tomcat.apache.org/" target="_blank">
    				<img src="<%= request.getContextPath() %>/image/tomcat.png" style="border: 1px solid black" alt="Tomcat">
  				</a>
    		</td>
			<td width="10%">
				<a href="http://struts.apache.org/" target="_blank">
    				<img src="<%= request.getContextPath() %>/image/struts.png" style="border: 1px solid black" alt="Struts">
  				</a>
    		</td>
			<td width="10%">
				<a href="http://www.springframework.org/" target="_blank">
    				<img src="<%= request.getContextPath() %>/image/spring.png" style="border: 1px solid black" alt="SpringFramework">
  				</a>
    		</td>
    	</tr>
    </table>
    
	<table id="menuTable" width="50%">
		<tr>
			<td>
				<h3>サンプルメニュー</h3>
				<ul>
					<li>
						<s:url id="success" action="initialize" namespace="/sample" />
						<s:a href="%{success}">検索／登録／更新／削除</s:a>
					</li>
				</ul>
				<ul>
					<li>
						<s:url id="lob" action="initialize" namespace="/lob" />
						<s:a href="%{lob}">CLOB／BLOB</s:a>
					</li>
				</ul>
				<ul>
					<li>
						<s:url id="other" action="initialize" namespace="/other" />
						<s:a href="%{other}">その他データ型</s:a>
					</li>
				</ul>
			</td>
		</tr>
	</table>

	<br>
	<br>
	<br>
	<br>
	
	<a href="http://sourceforge.jp/" target="_blank">
    	<img src="<%= request.getContextPath() %>/image/sourceforge.png" style="border: 0px solid black" alt="SourceForge.JP">
  	</a>

  </body>
</html>
