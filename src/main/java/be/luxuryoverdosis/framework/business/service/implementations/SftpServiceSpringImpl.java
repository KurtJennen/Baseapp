package be.luxuryoverdosis.framework.business.service.implementations;

import java.io.InputStream;

import org.springframework.stereotype.Service;

import com.jcraft.jsch.ChannelSftp;
import com.jcraft.jsch.JSch;
import com.jcraft.jsch.JSchException;
import com.jcraft.jsch.Session;
import com.jcraft.jsch.SftpException;

import be.luxuryoverdosis.framework.business.service.interfaces.SftpService;
import be.luxuryoverdosis.framework.logging.Logging;

@Service
public class SftpServiceSpringImpl implements SftpService {
	public ChannelSftp connect(final String hostname, final String user, final String password) throws JSchException {
		Logging.info(this, "Begin connect");
		
		JSch jSch = new JSch();
		Session jSchSession = jSch.getSession(user, hostname);
		jSchSession.setPassword(password);
		jSchSession.connect();
		
		Logging.info(this, "End connect");
		
		return (ChannelSftp) jSchSession.openChannel("sftp");
	}
	
	public void upload(final ChannelSftp channelSftp, final InputStream source, final String destination) throws JSchException, SftpException {
		Logging.info(this, "Begin upload");
		
		channelSftp.connect();
		channelSftp.put(source, destination);
		channelSftp.exit();
		
		Logging.info(this, "End upload");
	}
	
	public void disconnect(final ChannelSftp channelSftp) {
		channelSftp.disconnect();
	}
}
