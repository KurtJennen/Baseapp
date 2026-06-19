package be.luxuryoverdosis.framework.data.dto;

import be.luxuryoverdosis.framework.business.enumeration.SftpTypeEnum;

public class SftpDTO extends BaseDTO {
	private SftpTypeEnum type;
	private String hostName;
	private String userName;
	private String encryptedPassword;
	
	public SftpTypeEnum getType() {
		return type;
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

	public String getUserName() {
		return userName;
	}

	public void setUserName(String userName) {
		this.userName = userName;
	}

	public String getEncryptedPassword() {
		return encryptedPassword;
	}

	public void setEncryptedPassword(String encryptedPassword) {
		this.encryptedPassword = encryptedPassword;
	}

	public SftpDTO() {
		super();
	}
	
	public SftpDTO(int id, 
			SftpTypeEnum type,
			String hostName, 
			String userName,
			String encryptedPassword) {
		super();
		setId(id);
		this.type = type;
		this.hostName = hostName;
		this.userName = userName;
		this.encryptedPassword = encryptedPassword;
	}
	
}