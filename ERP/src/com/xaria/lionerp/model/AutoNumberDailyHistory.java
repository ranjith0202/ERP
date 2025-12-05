package com.xaria.lionerp.model;

import java.io.Serializable;
import java.sql.Date;

/**
 * 
 * @author Beer 
 *
 */
public class AutoNumberDailyHistory implements Serializable{
	
	
	private static final long serialVersionUID = 1L;
	private Long id;
	private Long autoNumberId;
	private Long autoNumberStart;
	private Long autoNumberEnd;
	private Date updateDate;
	
	
	
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public Long getAutoNumberId() {
		return autoNumberId;
	}
	public void setAutoNumberId(Long autoNumberId) {
		this.autoNumberId = autoNumberId;
	}
	public Long getAutoNumberStart() {
		return autoNumberStart;
	}
	public void setAutoNumberStart(Long autoNumberStart) {
		this.autoNumberStart = autoNumberStart;
	}
	public Long getAutoNumberEnd() {
		return autoNumberEnd;
	}
	public void setAutoNumberEnd(Long autoNumberEnd) {
		this.autoNumberEnd = autoNumberEnd;
	}
	public Date getUpdateDate() {
		return updateDate;
	}
	public void setUpdateDate(Date updateDate) {
		this.updateDate = updateDate;
	}
	
	
	
	
}
