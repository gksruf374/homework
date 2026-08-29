package com.ktdsuniversity.edu.tmdb.bckgrnd.vo;

public class BckgrndVO {
	
	private String bckgrndId;
	private String mvId;
	private String bckgrnd;
	public String getBckgrndId() {
		return bckgrndId;
	}
	public void setBckgrndId(String bckgrndId) {
		this.bckgrndId = bckgrndId;
	}
	public String getMvId() {
		return mvId;
	}
	public void setMvId(String mvId) {
		this.mvId = mvId;
	}
	public String getBckgrnd() {
		return bckgrnd;
	}
	public void setBckgrnd(String bckgrnd) {
		this.bckgrnd = bckgrnd;
	}
	@Override
	public String toString() {
		return "BckGrndVO [bckgrndId=" + bckgrndId + ", mvId=" + mvId + ", bckgrnd=" + bckgrnd + ", getClass()="
				+ getClass() + ", hashCode()=" + hashCode() + ", toString()=" + super.toString() + "]";
	}

}
