package be.luxuryoverdosis.framework.business.service.implementations;

import java.io.InputStream;
import java.util.ArrayList;

import javax.annotation.Resource;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.jcraft.jsch.ChannelSftp;
import com.jcraft.jsch.JSch;
import com.jcraft.jsch.JSchException;
import com.jcraft.jsch.Session;
import com.jcraft.jsch.SftpException;

import be.luxuryoverdosis.framework.business.enumeration.SftpTypeEnum;
import be.luxuryoverdosis.framework.business.service.interfaces.SftpService;
import be.luxuryoverdosis.framework.data.dao.interfaces.SftpHibernateDAO;
import be.luxuryoverdosis.framework.data.dto.SftpDTO;
import be.luxuryoverdosis.framework.data.to.Sftp;
import be.luxuryoverdosis.framework.logging.Logging;
import be.luxuryoverdosis.framework.web.exception.ServiceException;

@Service
public class SftpServiceSpringImpl implements SftpService {
	@Resource
	private SftpHibernateDAO sftpHibernateDAO;
	
	@Transactional
	public Sftp createOrUpdate(final Sftp sftp) {
		Logging.info(this, "Begin createSftp");
		if(sftpHibernateDAO.count(sftp.getType(), sftp.getId()) > 0) {
			throw new ServiceException("exists", new String[] {"table.sftp"});
		}
		if(sftp.getType() == null) {
			throw new ServiceException("errors.required", new String[] {"sftp.type"});
		}
		if(sftp.getHostName() == null) {
			throw new ServiceException("errors.required", new String[] {"sftp.hostname"});
		}
		if(sftp.getUserName() == null) {
			throw new ServiceException("errors.required", new String[] {"sftp.username"});
		}
		if(sftp.getEncryptedPassword() == null) {
			throw new ServiceException("errors.required", new String[] {"sftp.username"});
		}
		Sftp result = null;
		result = sftpHibernateDAO.createOrUpdate(sftp);
		Logging.info(this, "End createSftp");
		return result;
	}
	
	@Transactional(readOnly=true)
	public Sftp read(final int id) {
		Logging.info(this, "Begin readSftp");
		Sftp result = null;
		result = sftpHibernateDAO.read(id);
		Logging.info(this, "End readSftp");
		return result;
	}
	
	@Transactional(readOnly=true)
	public Sftp readType(final SftpTypeEnum type) {
		Logging.info(this, "Begin readNameRole");
		Sftp result = null;
		result = sftpHibernateDAO.readType(type);
		Logging.info(this, "End readNameRole");
		return result;
	}

	@Transactional
	public void delete(final int id) {
		Logging.info(this, "Begin deleteSftp");
		sftpHibernateDAO.delete(id);
		Logging.info(this, "End deleteSftp");
	}
	
	@Transactional(readOnly=true)
	public ArrayList<Sftp> list() {
		Logging.info(this, "Begin listRole");
		ArrayList<Sftp> arrayList = null;
		arrayList = sftpHibernateDAO.list();
		Logging.info(this, "End listRole");
		return arrayList;
	}
	
	@Transactional(readOnly=true)
	public ArrayList<SftpDTO> listDTO() {
		Logging.info(this, "Begin listRole");
		ArrayList<SftpDTO> arrayList = null;
		arrayList = sftpHibernateDAO.listDTO();
		Logging.info(this, "End listRole");
		return arrayList;
	}

	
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
