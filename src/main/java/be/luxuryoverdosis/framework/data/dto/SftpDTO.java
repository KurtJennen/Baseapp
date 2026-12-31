package be.luxuryoverdosis.framework.data.dto;

import be.luxuryoverdosis.framework.business.enumeration.SftpTypeEnum;

public class SftpDTO extends BaseDTO {
	private SftpTypeEnum type;
	private String hostName;
	private String hostNameExtention;
	private String userName;
	private String password;
	private String encryptedPassword;
	private String inFolder;
	private String outFolder;
	
	public SftpTypeEnum getType() {
		return type;
	}
	public String getTypeAsKey() {
		return type.getCodeAsKey();
	}
	public void setType(SftpTypeEnum type) {
		this.type = type;
	}
	public String getHostName() {
		return hostName;
	}
	public void setHostName(String hostName) {
		this.hostName = hostName;
	}
	public String getHostNameExtention() {
		return hostNameExtention;
	}
	public void setHostNameExtention(String hostNameExtention) {
		this.hostNameExtention = hostNameExtention;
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
	public String getEncryptedPassword() {
		return encryptedPassword;
	}
	public void setEncryptedPassword(String encryptedPassword) {
		this.encryptedPassword = encryptedPassword;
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
	public SftpDTO() {
		super();
	}
	
	public SftpDTO(int id, 
			SftpTypeEnum type,
			String hostName, 
			String userName,
			String encryptedPassword,
			String inFolder,
			String outFolder) {
		super();
		setId(id);
		this.type = type;
		this.hostName = hostName;
		this.userName = userName;
		this.encryptedPassword = encryptedPassword;
		this.inFolder = inFolder;
		this.outFolder = outFolder;
	}
	
}