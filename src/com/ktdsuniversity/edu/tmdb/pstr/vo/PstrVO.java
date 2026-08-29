package com.ktdsuniversity.edu.tmdb.pstr.vo;

public class PstrVO {
	
	private String pstrId;
	private String mvId;
	public String getPstrId() {
		return pstrId;
	}
	public void setPstrId(String pstrId) {
		this.pstrId = pstrId;
	}
	public String getMvId() {
		return mvId;
	}
	public void setMvId(String mvId) {
		this.mvId = mvId;
	}
	@Override
	public String toString() {
		return "PstrVO [pstrId=" + pstrId + ", mvId=" + mvId + ", getClass()=" + getClass() + ", hashCode()="
				+ hashCode() + ", toString()=" + super.toString() + "]";
	}


}
