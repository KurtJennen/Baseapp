package be.luxuryoverdosis.framework.data.factory;

import be.luxuryoverdosis.framework.business.encryption.Encryption;
import be.luxuryoverdosis.framework.data.dto.SftpDTO;
import be.luxuryoverdosis.framework.data.to.Sftp;

public class SftpFactory {
	private SftpFactory() {
	}
	
	public static SftpDTO produceSftpDTO(final Sftp sftp) {
		SftpDTO sftpDTO = new SftpDTO();
		sftpDTO.setId(sftp.getId());
		sftpDTO.setType(sftp.getType());
		sftpDTO.setHostName(sftp.getHostName());
		sftpDTO.setUserName(sftp.getUserName());
		sftpDTO.setPassword(Encryption.decode(sftp.getEncryptedPassword()));
		sftpDTO.setInFolder(sftp.getInFolder());
		sftpDTO.setOutFolder(sftp.getOutFolder());
		
		return sftpDTO;
	}
	
	public static Sftp produceSftp(Sftp sftp, final SftpDTO sftpDTO) {
		if(sftp == null) {
			sftp = new Sftp();
		}
		sftp.setId(sftpDTO.getId());
		sftp.setType(sftpDTO.getType());
		sftp.setHostName(sftpDTO.getHostName());
		sftp.setUserName(sftpDTO.getUserName());
		sftp.setEncryptedPassword(Encryption.encode(sftpDTO.getPassword()));
		sftp.setInFolder(sftpDTO.getInFolder());
		sftp.setOutFolder(sftpDTO.getOutFolder());
		
		return sftp;
	}
}
