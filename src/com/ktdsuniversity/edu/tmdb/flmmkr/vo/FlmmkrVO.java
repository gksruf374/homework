package com.ktdsuniversity.edu.tmdb.flmmkr.vo;

public class FlmmkrVO {
	
	private String flmmkrId;
	private String invlvd;
	@Override
	public String toString() {
		return "FlmmkrVO [flmmkrId=" + flmmkrId + ", invlvd=" + invlvd + ", mvId=" + mvId + ", rl=" + rl + ", prt="
				+ prt + ", getFlmmkrId()=" + getFlmmkrId() + ", getInvlvd()=" + getInvlvd() + ", getMvId()=" + getMvId()
				+ ", getRl()=" + getRl() + ", getPrt()=" + getPrt() + ", getClass()=" + getClass() + ", hashCode()="
				+ hashCode() + ", toString()=" + super.toString() + "]";
	}
	public String getFlmmkrId() {
		return flmmkrId;
	}
	public void setFlmmkrId(String flmmkrId) {
		this.flmmkrId = flmmkrId;
	}
	public String getInvlvd() {
		return invlvd;
	}
	public void setInvlvd(String invlvd) {
		this.invlvd = invlvd;
	}
	public String getMvId() {
		return mvId;
	}
	public void setMvId(String mvId) {
		this.mvId = mvId;
	}
	public String getRl() {
		return rl;
	}
	public void setRl(String rl) {
		this.rl = rl;
	}
	public String getPrt() {
		return prt;
	}
	public void setPrt(String prt) {
		this.prt = prt;
	}
	private String mvId;
	private String rl;
	private String prt;

}
