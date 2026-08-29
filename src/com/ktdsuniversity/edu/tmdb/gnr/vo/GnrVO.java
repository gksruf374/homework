package com.ktdsuniversity.edu.tmdb.gnr.vo;

public class GnrVO {

	private String gnrId;
	private String mvId;
	@Override
	public String toString() {
		return "GnrVO [gnrId=" + gnrId + ", mvId=" + mvId + ", getClass()=" + getClass() + ", hashCode()=" + hashCode()
				+ ", toString()=" + super.toString() + "]";
	}
	public String getGnrId() {
		return gnrId;
	}
	public void setGnrId(String gnrId) {
		this.gnrId = gnrId;
	}
	public String getMvId() {
		return mvId;
	}
	public void setMvId(String mvId) {
		this.mvId = mvId;
	}
	
}
