package be.luxuryoverdosis.framework.business.service.interfaces;

import java.io.InputStream;
import java.util.ArrayList;

import com.jcraft.jsch.ChannelSftp;
import com.jcraft.jsch.JSchException;
import com.jcraft.jsch.SftpException;

import be.luxuryoverdosis.framework.business.enumeration.SftpTypeEnum;
import be.luxuryoverdosis.framework.data.dto.SftpDTO;
import be.luxuryoverdosis.framework.data.to.Sftp;

public interface SftpService {
	public Sftp createOrUpdate(Sftp sftp);
	public Sftp read(int id);
	public Sftp readType(SftpTypeEnum type);
	public void delete(int id);
	
	public ArrayList<Sftp> list();
	public ArrayList<SftpDTO> listDTO();
	
	public ChannelSftp connect(String hostname, String username, String password) throws JSchException;
	public void upload(ChannelSftp channelSftp, InputStream source, String destination) throws JSchException, SftpException;
	public void disconnect(final ChannelSftp channelSftp);
}
