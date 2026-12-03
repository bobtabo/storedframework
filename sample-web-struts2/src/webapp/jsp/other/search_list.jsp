<%--------------------------------------------------------------------------------------------
-- Stored Framework
-- 
-- Copyright (C) 2006 Satoshi Nagashiba, All Rights Reserved.
----------------------------------------------------------------------------------------------
-- 検索一覧画面
-- 
-- author Satoshi Nagashiba
--------------------------------------------------------------------------------------------%>
<%@ page pageEncoding="UTF-8" language="java" contentType="text/html;charset=UTF-8" %>
<%@ taglib uri="/struts-tags" prefix="s" %>
<%@ taglib uri="http://storedframework.sourceforge.jp/tags-sample" prefix="sample" %>
<%@ page import="org.stored.sample.entity.Othertable" %>

<html>

    <%-- ページャー --%>
    <jsp:include page="/jsp/common/pager.jsp">
    	<jsp:param name="collection" value="list" />
    	<jsp:param name="action" value="lob/search" />
    	<jsp:param name="event" value="page" />
    	<jsp:param name="width" value="1000" />
	</jsp:include>

    <%-- 検索一覧 --%>
	<table class="list" width="1000">
		<thead>
			<tr>
				<th width="10%">ID</th>
				<th width="20%">ファイル名</th>
				<th width="15%">作成日</th>
				<th width="15%">更新日</th>
				<th width=" 5%">&nbsp;</th>
				<th width=" 5%">&nbsp;</th>
			</tr>
		</thead>
		
        <s:if test="%{not empty #session.LIST}">
            <s:iterator value="#session.LIST" status="rowstatus">

            <tr <s:if test="#rowstatus.odd == true">class="oddRow"</s:if><s:else>class="evenRow"</s:else>>
				<td class="right">&nbsp;<s:property value="id" /></td>
				<td class="left">&nbsp;<s:property value="hoge" /></td>
                <td class="datetime">&nbsp;<s:date name="createDate" format="yyyy/MM/dd HH:mm:ss" /></td>
                <td class="datetime">&nbsp;<s:date name="updateDate" format="yyyy/MM/dd HH:mm:ss" /></td>
                
                <td class="button">
                    <s:url id="modify" action="other!update">
                        <s:param name="index" value="#rs.index" />
                    </s:url>
                    <s:a href="%{modify}">編集</s:a>
                </td>
                <td class="button">
                    <s:url id="remove" action="other!remove">
                        <s:param name="index" value="#rs.index" />
                    </s:url>
                    <s:a href="%{remove}" onclick="return window.confirm('削除しますか？')">削除</s:a>
                </td>
			</tr>
            </s:iterator>
        </s:if>
	</table>

</html>
