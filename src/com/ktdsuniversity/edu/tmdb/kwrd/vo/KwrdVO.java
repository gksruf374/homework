package com.ktdsuniversity.edu.tmdb.kwrd.vo;

public class KwrdVO {

	private String kwrdId;
	private String mvKwrdId;
	private String kwrd;
	@Override
	public String toString() {
		return "KwrdVO [kwrdId=" + kwrdId + ", mvKwrdId=" + mvKwrdId + ", kwrd=" + kwrd + ", getClass()=" + getClass()
				+ ", hashCode()=" + hashCode() + ", toString()=" + super.toString() + "]";
	}
	public String getKwrdId() {
		return kwrdId;
	}
	public void setKwrdId(String kwrdId) {
		this.kwrdId = kwrdId;
	}
	public String getMvKwrdId() {
		return mvKwrdId;
	}
	public void setMvKwrdId(String mvKwrdId) {
		this.mvKwrdId = mvKwrdId;
	}
	public String getKwrd() {
		return kwrd;
	}
	public void setKwrd(String kwrd) {
		this.kwrd = kwrd;
	}
	
}
