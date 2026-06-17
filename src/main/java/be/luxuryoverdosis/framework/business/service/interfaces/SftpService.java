package be.luxuryoverdosis.framework.business.service.interfaces;

import java.io.InputStream;

import com.jcraft.jsch.ChannelSftp;
import com.jcraft.jsch.JSchException;
import com.jcraft.jsch.SftpException;

public interface SftpService {
	public ChannelSftp connect(String hostname, String username, String password) throws JSchException;
	public void upload(ChannelSftp channelSftp, InputStream source, String destination) throws JSchException, SftpException;
	public void disconnect(final ChannelSftp channelSftp);
}
