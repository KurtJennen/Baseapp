<%@ taglib uri="http://java.sun.com/jstl/fmt" prefix="fmt" %>
<%@ taglib uri="http://java.sun.com/jstl/core_rt" prefix="c" %>
<%@ taglib uri="http://struts.apache.org/tags-html" prefix="html" %>
<%@ taglib uri="http://struts.apache.org/tags-logic" prefix="logic" %>
<%@ taglib uri="/luxuryOverdosis" prefix="lo" %>
<html:form action="/detailSftp.do">
	<div align="center">
		<h2><i><fmt:message key="displayDetail.title" />&nbsp;<fmt:message key="table.sftp" /></i></h2>
	</div>
	<lo:button image="table.png" method="list" key="button.list"></lo:button>
	<lo:button image="table_add.png" method="create" key="button.create"></lo:button>
	<lo:button image="table_save.png" method="update" key="button.update"></lo:button>
	<logic:notEqual name="detailSftpForm" property="id" value="-1">
		<lo:button image="table_delete.png" method="delete" key="button.delete"></lo:button>
	</logic:notEqual>
	<lo:navigation nameIds="sftpIds" firstVisible="${detailSftpForm.firstVisible}" previousVisible="${detailSftpForm.previousVisible}" nextVisible="${detailSftpForm.nextVisible}" lastVisible="${detailSftpForm.lastVisible}"/>
	<hr />
	<html:hidden property="id" />
	<table>
		<tr>
			<td><fmt:message key="sftp.type" />*:</td>
			<td>
				<lo:enumSelect clazz="be.luxuryoverdosis.framework.business.enumeration.SftpTypeEnum" tabindex="1" property="type" value="${detailSftpForm.type}" method="getAllCodes" />
			</td>
		</tr>
		<tr>
			<td><fmt:message key="sftp.hostname" />*:</td>
			<td><html:text property="hostName" size="45" maxlength="45" tabindex="2"></html:text></td>
		</tr>
		<tr>
			<td><fmt:message key="sftp.username" />*:</td>
			<td><html:text property="userName" size="45" maxlength="45" tabindex="3"></html:text></td>
		</tr>
		<tr>
			<td><fmt:message key="sftp.password" />*:</td>
			<td><html:password property="password" size="45" maxlength="45" tabindex="4"></html:password></td>
		</tr>
		<tr>
			<td><fmt:message key="sftp.in.folder" />:</td>
			<td><html:text property="inFolder" size="45" maxlength="45" tabindex="5"></html:text></td>
		</tr>
		<tr>
			<td><fmt:message key="sftp.out.folder" />:</td>
			<td><html:text property="outFolder" size="45" maxlength="45" tabindex="6"></html:text></td>
		</tr>
	</table>
</html:form>