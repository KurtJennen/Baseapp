package be.luxuryoverdosis.framework.data.dao.interfaces;

import java.util.ArrayList;

import be.luxuryoverdosis.framework.business.enumeration.SftpTypeEnum;
import be.luxuryoverdosis.framework.data.dto.SftpDTO;
import be.luxuryoverdosis.framework.data.to.Sftp;

public interface SftpHibernateDAO {
	public Sftp createOrUpdate(Sftp sftp);
	public Sftp read(int id);
	public Sftp readType(SftpTypeEnum type);
	public void delete(int id);
	
	public ArrayList<Sftp> list();
	public ArrayList<SftpDTO> listDTO();

	
	public long count(SftpTypeEnum type, int id);
}
