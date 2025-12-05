package com.xaria.lionerp.model;

import java.io.Serializable;
/**
 * 
 * @author Ranjith
 *
 */
public class StockInwardDtl implements Serializable {
	
	private static final long serialVersionUID = 1L;
	private Long stInDtlId;
	private Long stInHdrId;
	private Long stInItemId;
	private Double stInItemQty;
	private Integer stInItemUom;
	
	public Long getStInDtlId() {
		return stInDtlId;
	}
	public void setStInDtlId(Long stInDtlId) {
		this.stInDtlId = stInDtlId;
	}
	public Long getStInHdrId() {
		return stInHdrId;
	}
	public void setStInHdrId(Long stInHdrId) {
		this.stInHdrId = stInHdrId;
	}
	public Long getStInItemId() {
		return stInItemId;
	}
	public void setStInItemId(Long stInItemId) {
		this.stInItemId = stInItemId;
	}
	public Double getStInItemQty() {
		return stInItemQty;
	}
	public void setStInItemQty(Double stInItemQty) {
		this.stInItemQty = stInItemQty;
	}
	public Integer getStInItemUom() {
		return stInItemUom;
	}
	public void setStInItemUom(Integer stInItemUom) {
		this.stInItemUom = stInItemUom;
	}
}