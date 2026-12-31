<%@ taglib uri="http://java.sun.com/jstl/fmt" prefix="fmt" %>
<%@ taglib uri="http://java.sun.com/jstl/core_rt" prefix="c" %>
<%@ taglib uri="http://struts.apache.org/tags-html" prefix="html" %>
<%@ taglib uri="http://struts.apache.org/tags-tiles" prefix="tiles" %>
<%@ taglib uri="/luxuryOverdosis" prefix="lo" %>

<html:form action="/listSftp.do">
	<div class="center">
		<h2><i><fmt:message key="displayList.title" />&nbsp;<fmt:message key="displaySftp.title" /></i></h2>
	</div>
	<lo:button image="table_add.png" method="create" key="button.create"></lo:button>
	<lo:button image="table_edit.png" method="read" key="button.edit"></lo:button>
	<hr />
	<lo:pqGrid nameSelectedIds="selectedIds" url="/listSftp.do?method=ajaxList" titleKey="displaySftp.title" id="sftp" rPP="15">
		<lo:pqGridColumn width="150" dataIndx="typeAsKey" dataType="string" titleKey="sftp.type"></lo:pqGridColumn>
		<lo:pqGridColumn width="250" dataIndx="hostName" dataType="string" titleKey="sftp.hostname"></lo:pqGridColumn>
		<lo:pqGridColumn width="250" dataIndx="userName" dataType="string" titleKey="sftp.username"></lo:pqGridColumn>
		<lo:pqGridColumn width="250" dataIndx="encryptedPassword" dataType="string" titleKey="sftp.password"></lo:pqGridColumn>
		<lo:pqGridColumn width="250" dataIndx="inFolder" dataType="string" titleKey="sftp.in.folder"></lo:pqGridColumn>
		<lo:pqGridColumn width="250" dataIndx="outFolder" dataType="string" titleKey="sftp.out.folder"></lo:pqGridColumn>
	</lo:pqGrid>
</html:form>