package be.luxuryoverdosis.framework.web.action.security;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.action.ActionMessage;
import org.apache.struts.action.ActionMessages;
import org.apache.struts.action.ActionRedirect;

import be.luxuryoverdosis.framework.business.service.BaseSpringServiceLocator;
import be.luxuryoverdosis.framework.business.service.interfaces.SftpService;
import be.luxuryoverdosis.framework.data.dto.SftpDTO;
import be.luxuryoverdosis.framework.logging.Logging;
import be.luxuryoverdosis.framework.web.BaseWebConstants;
import be.luxuryoverdosis.framework.web.form.DetailSftpForm;
import be.luxuryoverdosis.framework.web.message.MessageLocator;

public class DetailSftpAction extends NavigationAction {
	public String getNameIds() {
		return BaseWebConstants.SFTP_IDS;
	}
	
	public ActionForward list(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
		Logging.info(this, "Begin List");
		Logging.info(this, "End List Success");
		
		return (mapping.findForward(BaseWebConstants.LIST));
	}
	
	public ActionForward read(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
		Logging.info(this, "Begin Read");
		ActionMessages actionMessages = new ActionMessages();
		
		int id = Integer.parseInt(request.getParameter(BaseWebConstants.ID));
		String previous = request.getParameter(BaseWebConstants.PREVIOUS);
		
		SftpDTO sftpDTO = getSftpService().readDTO(id);
		DetailSftpForm sftpForm = (DetailSftpForm) form;
		sftpForm.setId(sftpDTO.getId());
		sftpForm.setType(sftpDTO.getType().getCode());
		sftpForm.setHostName(sftpDTO.getHostName());
		sftpForm.setUserName(sftpDTO.getUserName());
		sftpForm.setPassword(sftpDTO.getPassword());
		sftpForm.setInFolder(sftpDTO.getInFolder());
		sftpForm.setOutFolder(sftpDTO.getOutFolder());
		
		super.setNavigationButtons(form, request);
		
		if(BaseWebConstants.SAVE.equals(previous)) {
			actionMessages.add(ActionMessages.GLOBAL_MESSAGE, new ActionMessage("save.success", MessageLocator.getMessage(request, "table.sftp")));
		}
		if(BaseWebConstants.UPDATE.equals(previous)) {
			actionMessages.add(ActionMessages.GLOBAL_MESSAGE, new ActionMessage("update.success", MessageLocator.getMessage(request, "table.sftp")));
		}
		actionMessages.add(ActionMessages.GLOBAL_MESSAGE, new ActionMessage("read.success", MessageLocator.getMessage(request, "table.sftp")));
		saveMessages(request, actionMessages);
		
		Logging.info(this, "End Read Success");
		
		return mapping.getInputForward();
	}
	
	public ActionForward create(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
		Logging.info(this, "Begin Create");
		ActionMessages actionMessages = new ActionMessages();
		
		DetailSftpForm sftpForm = (DetailSftpForm) form;
		sftpForm.reset(mapping, request);
		
		actionMessages.add(ActionMessages.GLOBAL_MESSAGE, new ActionMessage("create.success", MessageLocator.getMessage(request, "table.sftp")));
		saveMessages(request, actionMessages);
		
		Logging.info(this, "End Create Success");
		
		return mapping.getInputForward();
	}
	
	public ActionForward update(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
		Logging.info(this, "Begin Update");
		
		ActionRedirect actionRedirect = new ActionRedirect(mapping.findForward(BaseWebConstants.READ));
		
		DetailSftpForm sftpForm = (DetailSftpForm) form;
		
		SftpDTO sftpDTO = new SftpDTO();
		sftpDTO.setId(sftpForm.getId());
		sftpDTO.setType(sftpForm.getTypeAsEnum());
		sftpDTO.setHostName(sftpForm.getHostName());
		sftpDTO.setUserName(sftpForm.getUserName());
		sftpDTO.setPassword(sftpForm.getPassword());
		sftpDTO.setInFolder(sftpForm.getInFolder());
		sftpDTO.setOutFolder(sftpForm.getOutFolder());
		
		sftpDTO = getSftpService().createOrUpdateDTO(sftpDTO);
		if(sftpForm.getId() < 0) {
			actionRedirect.addParameter(BaseWebConstants.PREVIOUS, BaseWebConstants.SAVE);
		} else {
			actionRedirect.addParameter(BaseWebConstants.PREVIOUS, BaseWebConstants.UPDATE);
		}
		
		actionRedirect.addParameter(BaseWebConstants.ID, sftpDTO.getId());
		
		Logging.info(this, "End Update Success");
		
		return actionRedirect;
	}
	
	public ActionForward delete(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
		Logging.info(this, "Begin Delete");
		
		int id = Integer.parseInt(request.getParameter(BaseWebConstants.ID));
		
		getSftpService().delete(id);
		
		ActionRedirect actionRedirect = new ActionRedirect(mapping.findForward(BaseWebConstants.LIST));
		actionRedirect.addParameter(BaseWebConstants.PREVIOUS, BaseWebConstants.DELETE);
		
		Logging.info(this, "End Delete Success");
		
		return actionRedirect;
	}
	
	private SftpService getSftpService() {
		return BaseSpringServiceLocator.getBean(SftpService.class);
	}
}
