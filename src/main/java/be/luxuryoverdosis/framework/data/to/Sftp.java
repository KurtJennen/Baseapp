package be.luxuryoverdosis.framework.data.to;

import javax.persistence.Access;
import javax.persistence.AccessType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;

import org.hibernate.annotations.Proxy;

import be.luxuryoverdosis.framework.business.enumeration.SftpTypeEnum;

@Entity
@Table(name="base_sftp")
@Access(AccessType.FIELD)
@NamedQueries({
	@NamedQuery(name=Sftp.SELECT_SFTPS, query=Sftp.Queries.SELECT_SFTPS),
	@NamedQuery(name=Sftp.SELECT_SFTPS_BY_TYPE, query=Sftp.Queries.SELECT_SFTPS_BY_TYPE),
	@NamedQuery(name=Sftp.SELECT_SFTPS_DTO, query=Sftp.Queries.SELECT_SFTPS_DTO),
	@NamedQuery(name=Sftp.COUNT_SFTPS_BY_TYPE, query=Sftp.Queries.COUNT_SFTPS_BY_TYPE)
})
@Proxy(lazy=false)
public class Sftp extends BaseTO {
	public static final String SELECT_SFTPS = "selectSftps";
	public static final String SELECT_SFTPS_BY_TYPE = "selectSftpsByType";
	public static final String SELECT_SFTPS_DTO = "selectSftpsDto";
	public static final String COUNT_SFTPS_BY_TYPE = "countSftpsByType";
	
	@Column(name="Type")
	private SftpTypeEnum type;

	@Column(name="HostName")
	private String hostName;
	
	@Column(name="UserName")
	private String userName;
	
	@Column(name="Password")
	private String encryptedPassword;
	
	@Column(name="InFolder")
	private String inFolder;
	
	@Column(name="OutFolder")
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

	public static final class Queries {
		public static final String SELECT_SFTPS = "from Sftp s "
				+ "order by s.type";
		
		public static final String SELECT_SFTPS_BY_TYPE = "from Sftp s "
				+ "where s.type = :type";
		
		public static final String SELECT_SFTPS_DTO = "select new be.luxuryoverdosis.framework.data.dto.SftpDTO( "
				+ "s.id, "
				+ "s.type, "
				+ "s.hostName, "
				+ "s.userName, "
				+ "s.encryptedPassword, "
				+ "s.inFolder, "
				+ "s.outFolder "
				+ ") "
				+ "from Sftp s ";
				
		public static final String COUNT_SFTPS_BY_TYPE = "select count(*) "
				+ "from Sftp s "
				+ "where s.type = :type "
				+ "and s.id != :id";
		
	}
}
