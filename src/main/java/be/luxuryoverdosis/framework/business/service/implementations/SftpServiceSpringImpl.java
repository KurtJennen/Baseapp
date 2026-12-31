package be.luxuryoverdosis.framework.business.service.implementations;

import java.io.ByteArrayInputStream;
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

import be.luxuryoverdosis.framework.business.encryption.Encryption;
import be.luxuryoverdosis.framework.business.enumeration.SftpTypeEnum;
import be.luxuryoverdosis.framework.business.service.interfaces.SftpService;
import be.luxuryoverdosis.framework.data.dao.interfaces.SftpHibernateDAO;
import be.luxuryoverdosis.framework.data.dto.SftpDTO;
import be.luxuryoverdosis.framework.data.factory.SftpFactory;
import be.luxuryoverdosis.framework.data.to.Job;
import be.luxuryoverdosis.framework.data.to.Sftp;
import be.luxuryoverdosis.framework.logging.Logging;
import be.luxuryoverdosis.framework.web.exception.ServiceException;

@Service
public class SftpServiceSpringImpl implements SftpService {
	@Resource
	private SftpHibernateDAO sftpHibernateDAO;
	
	@Transactional
	public SftpDTO createOrUpdateDTO(final SftpDTO sftpDTO) {
		Logging.info(this, "Begin createSftpDTO");
		
		Sftp sftp = new Sftp();
		if(sftpDTO.getId() > 0) {
			sftp = this.read(sftpDTO.getId());
		}
		sftp = SftpFactory.produceSftp(sftp, sftpDTO);
		
		sftp = this.createOrUpdate(sftp);
		
		Logging.info(this, "End createSftpDTO");
		return this.readDTO(sftp.getId());
	}
	
	@Transactional(readOnly=true)
	public SftpDTO readDTO(final int id) {
		Logging.info(this, "Begin readSftpDTO");
		
		Sftp sftp = this.read(id);
		
		SftpDTO sftpDTO = SftpFactory.produceSftpDTO(sftp);
		
		Logging.info(this, "End readSftpDTO");
		return sftpDTO;
	}
	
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
		Logging.info(this, "Begin readNameSftp");
		Sftp result = null;
		result = sftpHibernateDAO.readType(type);
		Logging.info(this, "End readNameSftp");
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
		Logging.info(this, "Begin listSftp");
		ArrayList<Sftp> arrayList = null;
		arrayList = sftpHibernateDAO.list();
		Logging.info(this, "End listSftp");
		return arrayList;
	}
	
	@Transactional(readOnly=true)
	public ArrayList<SftpDTO> listDTO() {
		Logging.info(this, "Begin listSftp");
		ArrayList<SftpDTO> arrayList = null;
		arrayList = sftpHibernateDAO.listDTO();
		Logging.info(this, "End listSftp");
		return arrayList;
	}

	
	private ChannelSftp connect(final Sftp sftp) throws JSchException {
		Logging.info(this, "Begin connect");
		
//		String HOME = String.valueOf(System.getenv("HOME"));
//		String knownHostsFileName = Paths.get(HOME, ".ssh", "known_hosts").toString();
		
		JSch.setConfig("StrictHostKeyChecking", "no");
		JSch jSch = new JSch();
//		jSch.setKnownHosts(knownHostsFileName);
		
		Session jSchSession = jSch.getSession(sftp.getUserName(), sftp.getHostName());
		jSchSession.setPassword(Encryption.decode(sftp.getEncryptedPassword()));
		jSchSession.connect();
		
		Logging.info(this, "End connect");
		
		return (ChannelSftp) jSchSession.openChannel("sftp");
	}
	
	private void upload(final ChannelSftp channelSftp, final String destination, final InputStream source, final String fileName) throws JSchException, SftpException {
		Logging.info(this, "Begin upload");
		
		channelSftp.connect();
		channelSftp.put(source, destination + fileName);
		channelSftp.exit();
		
		Logging.info(this, "End upload");
	}
	
	public ChannelSftp upload(final SftpTypeEnum type, final Job job, final String subFolder) throws JSchException, SftpException {
		 Sftp sftp = sftpHibernateDAO.readType(type);
		 
		 InputStream inputStream = new ByteArrayInputStream(job.getFileData());
		 
		 ChannelSftp channelSftp = this.connect(sftp);
		 this.upload(channelSftp, sftp.getOutFolder() + subFolder, inputStream, job.getFileName());
		 
		 channelSftp.disconnect();
		 
		 return channelSftp;
	}
	
	public void disconnect(final ChannelSftp channelSftp) {
		channelSftp.disconnect();
	}
}
