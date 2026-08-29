package com.ktdsuniversity.edu.tmdb.appr.vo;

public class ApprVO {
	
	private String apprId;
	private String inmvd;
	private String mvId;
	private String rlNm;
	public String getApprId() {
		return apprId;
	}
	public void setApprId(String apprId) {
		this.apprId = apprId;
	}
	public String getInmvd() {
		return inmvd;
	}
	public void setInmvd(String inmvd) {
		this.inmvd = inmvd;
	}
	public String getMvId() {
		return mvId;
	}
	public void setMvId(String mvId) {
		this.mvId = mvId;
	}
	public String getRlNm() {
		return rlNm;
	}
	public void setRlNm(String rlNm) {
		this.rlNm = rlNm;
	}
	@Override
	public String toString() {
		return "ApprVO [apprId=" + apprId + ", inmvd=" + inmvd + ", mvId=" + mvId + ", rlNm=" + rlNm + ", getApprId()="
				+ getApprId() + ", getInmvd()=" + getInmvd() + ", getMvId()=" + getMvId() + ", getRlNm()=" + getRlNm()
				+ ", getClass()=" + getClass() + ", hashCode()=" + hashCode() + ", toString()=" + super.toString()
				+ "]";
	}

}
