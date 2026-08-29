package com.ktdsuniversity.edu.tmdb.invlvd.vo;

public class InvlvdVO {
	private String invlvd;
	private String invlvdPrfl;
	private String nm;
	public String getInvlvd() {
		return invlvd;
	}
	public void setInvlvd(String invlvd) {
		this.invlvd = invlvd;
	}
	public String getInvlvdPrfl() {
		return invlvdPrfl;
	}
	public void setInvlvdPrfl(String invlvdPrfl) {
		this.invlvdPrfl = invlvdPrfl;
	}
	public String getNm() {
		return nm;
	}
	public void setNm(String nm) {
		this.nm = nm;
	}
	@Override
	public String toString() {
		return "InvlvdVO [invlvd=" + invlvd + ", invlvdPrfl=" + invlvdPrfl + ", nm=" + nm + ", getClass()=" + getClass()
				+ ", hashCode()=" + hashCode() + ", toString()=" + super.toString() + "]";
	}
	
}
