package be.luxuryoverdosis.framework.web.form;

import javax.servlet.http.HttpServletRequest;

import org.apache.struts.action.ActionErrors;
import org.apache.struts.action.ActionMapping;

import be.luxuryoverdosis.framework.business.enumeration.SftpTypeEnum;
import be.luxuryoverdosis.framework.logging.Logging;
import be.luxuryoverdosis.framework.web.BaseWebConstants;

public class DetailSftpForm extends BaseForm {
	private static final long serialVersionUID = 1L;
	
	private String type;
	private String hostName;
	private String userName;
	private String password;
	private String inFolder;
	private String outFolder;
	
	public String getType() {
		return type;
	}
	public SftpTypeEnum getTypeAsEnum() {
		return SftpTypeEnum.convert(type);
	}
	public void setType(String type) {
		this.type = type;
	}
	public String getHostName() {
		return hostName;
	}
	public void setHostName(String hostName) {
		this.hostName = hostName;
	}
	public String getUserName() {
		return userName;
	}
	public void setUserName(String userName) {
		this.userName = userName;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	public String getInFolder() {
		return inFolder;
	}
	public void setInFolder(String inFolder) {
		this.inFolder = inFolder;
	}
	public String getOutFolder() {
		return outFolder;
	}
	public void setOutFolder(String outFolder) {
		this.outFolder = outFolder;
	}
	
	public void reset(ActionMapping mapping, HttpServletRequest request) {
		super.reset(mapping, request);
		this.setType("");
		this.setHostName("");
		this.setUserName("");
		this.setPassword("");
		this.setInFolder("");
		this.setOutFolder("");
	}
	
	public ActionErrors validate(ActionMapping mapping, HttpServletRequest request) {
		Logging.info(this, "Begin Validating");
		
		ActionErrors errors = new ActionErrors();
		
		if(this.getMethod().equals(BaseWebConstants.UPDATE)) {
			errors = super.validate(mapping, request);
		}
		
		if(errors.size() > 0) {
			request.setAttribute(BaseWebConstants.ERROR, 1);
		}
			
		Logging.info(this, "End Validating");
		
		return errors;
	}
}
