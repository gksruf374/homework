package com.ktdsuniversity.edu.tmdb.mvkwrd.vo;

public class MvKwrdVO {

	private String mvKwrdId;
    private String mvId;
	@Override
	public String toString() {
		return "MvKwrdVO [mvKwrdId=" + mvKwrdId + ", mvId=" + mvId + ", getClass()=" + getClass() + ", hashCode()="
				+ hashCode() + ", toString()=" + super.toString() + "]";
	}
	public String getMvKwrdId() {
		return mvKwrdId;
	}
	public void setMvKwrdId(String mvKwrdId) {
		this.mvKwrdId = mvKwrdId;
	}
	public String getMvId() {
		return mvId;
	}
	public void setMvId(String mvId) {
		this.mvId = mvId;
	}
    
}
