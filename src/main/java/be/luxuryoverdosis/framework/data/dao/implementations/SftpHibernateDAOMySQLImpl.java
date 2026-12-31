package be.luxuryoverdosis.framework.data.dao.implementations;

import java.util.ArrayList;

import org.hibernate.query.Query;
import org.springframework.stereotype.Repository;

import be.luxuryoverdosis.framework.business.enumeration.SftpTypeEnum;
import be.luxuryoverdosis.framework.data.dao.AbstractHibernateDaoSupport;
import be.luxuryoverdosis.framework.data.dao.BaseQueryParameters;
import be.luxuryoverdosis.framework.data.dao.interfaces.SftpHibernateDAO;
import be.luxuryoverdosis.framework.data.dto.SftpDTO;
import be.luxuryoverdosis.framework.data.to.Sftp;
import be.luxuryoverdosis.framework.logging.Logging;

@Repository
public class SftpHibernateDAOMySQLImpl extends AbstractHibernateDaoSupport implements SftpHibernateDAO {
	public Sftp createOrUpdate(final Sftp sftp) {
		Logging.info(this, "Begin createSftp");
		getCurrentSession().saveOrUpdate(sftp);
		Logging.info(this, "End createSftp");
		return sftp;
	}

	public Sftp read(final int id) {
		Logging.info(this, "Begin readSftp");
		Sftp sftp = (Sftp) getCurrentSession().load(Sftp.class, id);
		Logging.info(this, "End readSftp");
		return sftp;
	}
	
	@SuppressWarnings("unchecked")
	public Sftp readType(final SftpTypeEnum type) {
		Logging.info(this, "Begin readTypeSftp");
		
		Query<Sftp> query = getCurrentSession().getNamedQuery(Sftp.SELECT_SFTPS_BY_TYPE);
		query.setParameter(BaseQueryParameters.TYPE, type);
		ArrayList<Sftp> arrayList = (ArrayList<Sftp>) query.list();
		
		Sftp sftp = null;
		if(!arrayList.isEmpty()) {
			sftp = (Sftp)arrayList.iterator().next();
		}
		Logging.info(this, "End readTypeSftp");
		return sftp;
	}

	public void delete(final int id) {
		Logging.info(this, "Begin deleteSftp");
		getCurrentSession().delete(this.read(id));
		Logging.info(this, "End deleteSftp");		
	}

	@SuppressWarnings("unchecked")
	public ArrayList<Sftp> list() {
		Logging.info(this, "Begin listSftp");
		
		Query<Sftp> query = getCurrentSession().getNamedQuery(Sftp.SELECT_SFTPS);
		ArrayList<Sftp> arrayList = (ArrayList<Sftp>) query.list();
		
		Logging.info(this, "End listSftp");
		return arrayList;
	}
	
	@SuppressWarnings("unchecked")
	public ArrayList<SftpDTO> listDTO() {
		Logging.info(this, "Begin listSftp");
		
		Query<SftpDTO> query = getCurrentSession().getNamedQuery(Sftp.SELECT_SFTPS_DTO);
		ArrayList<SftpDTO> arrayList = (ArrayList<SftpDTO>) query.list();
		
		Logging.info(this, "End listSftp");
		return arrayList;
	}
	
	@SuppressWarnings("unchecked")
	public long count(final SftpTypeEnum type, final int id) {
		Logging.info(this, "Begin countSftp");
		
		Query<Long> query = getCurrentSession().getNamedQuery(Sftp.COUNT_SFTPS_BY_TYPE);
		query.setParameter(BaseQueryParameters.TYPE, type);
		query.setParameter(BaseQueryParameters.ID, id);
		ArrayList<Long> arrayList = (ArrayList<Long>) query.list();
		long count = arrayList.iterator().next().longValue();
		
		Logging.info(this, "End countSftp");
		return count;
	}
}
