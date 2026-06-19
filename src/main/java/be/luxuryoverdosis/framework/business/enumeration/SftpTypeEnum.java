package be.luxuryoverdosis.framework.business.enumeration;

import java.util.ArrayList;
import java.util.List;

import be.luxuryoverdosis.framework.business.service.BaseSpringServiceLocator;

public enum SftpTypeEnum {
	TEST("TEST");
	
	private static final List<String> SFTP_TYPE_CODES = new ArrayList<String>();
	
	static {
		for(SftpTypeEnum value : values()) {
			SFTP_TYPE_CODES.add(value.getCode());
		}
	}
	
	private String code;
	
	public String getCode() {
		return code;
	}
	
	public String getCodeAsKey() {
		return BaseSpringServiceLocator.getMessage(this.getClass().getSimpleName() + "." + code);
	}

	private SftpTypeEnum (String code) {
		this.code = code;
	}
	
	
	public static List<String> getAllCodes() {
		return SFTP_TYPE_CODES;
	}
	
	public static SftpTypeEnum convert(String code) {
		for (SftpTypeEnum sftpTypeEnum: values()) {
			if(sftpTypeEnum.getCode().equals(code)) {
				return sftpTypeEnum;
			}
		}
		
		return SftpTypeEnum.TEST;
	}
	
	public static SftpTypeEnum[] convert(String[] array) {
		SftpTypeEnum sftpTypeEnum[] = new SftpTypeEnum[array.length];
		
		for (int i = 0; i < array.length; i++) {
			sftpTypeEnum[i] = convert(array[i]);
		}
		
		return sftpTypeEnum;
	}
}
