package be.luxuryoverdosis.framework.business.service.interfaces;

import java.util.ArrayList;

import com.jcraft.jsch.JSchException;
import com.jcraft.jsch.SftpException;

import be.luxuryoverdosis.framework.business.enumeration.SftpTypeEnum;
import be.luxuryoverdosis.framework.data.to.Job;
import be.luxuryoverdosis.framework.data.wrapperdto.DetailJobWrapperDTO;

public interface JobService {
	public Job createOrUpdate(Job job);
	public Job read(int id);
	public void delete(int jobId);
	public void delete(int[] jobInstanceId);
	public Job downloadFile(int jobInstanceId);
    public void sftpUpload(int jobInstanceId, SftpTypeEnum type) throws JSchException, SftpException;
	
	public ArrayList<Job> list(String name);
	public ArrayList<Job> list(String name, boolean started);
	
	public DetailJobWrapperDTO getDetailJobWrapperDTO(int jobInstanceId);
	
	public void startJobs(ArrayList<Job> jobs);
	public void endJobs(ArrayList<Job> jobs);
}
