package com.ktdsuniversity.edu.tmdb.mv.vo;

public class MvVO {
	private String mvId;

	private String ttl;

	private String mvRtng;

	private String rnngTm;

	private String rlsDt;

	private String smmr;

	private String mainPstrUrl;

	@Override
	public String toString() {
		return "MvVO [mvId=" + mvId + ", ttl=" + ttl + ", mvRtng=" + mvRtng + ", rnngTm=" + rnngTm + ", rlsDt=" + rlsDt
				+ ", smmr=" + smmr + ", mainPstrUrl=" + mainPstrUrl + ", fbUrl=" + fbUrl + ", xUrl=" + xUrl
				+ ", ingrmUrl=" + ingrmUrl + ", tgln=" + tgln + ", orgnlTtl=" + orgnlTtl + ", plyng=" + plyng
				+ ", orgnlLngg=" + orgnlLngg + ", bdgt=" + bdgt + ", bxOffcRvn=" + bxOffcRvn + ", getTtl()=" + getTtl()
				+ ", getMvRtng()=" + getMvRtng() + ", getRnngTm()=" + getRnngTm() + ", getRlsDt()=" + getRlsDt()
				+ ", getSmmr()=" + getSmmr() + ", getMainPstrUrl()=" + getMainPstrUrl() + ", getFbUrl()=" + getFbUrl()
				+ ", getxUrl()=" + getxUrl() + ", getIngrmUrl()=" + getIngrmUrl() + ", getTgln()=" + getTgln()
				+ ", getOrgnlTtl()=" + getOrgnlTtl() + ", getPlyng()=" + getPlyng() + ", getOrgnlLngg()="
				+ getOrgnlLngg() + ", getBdgt()=" + getBdgt() + ", getBxOffcRvn()=" + getBxOffcRvn() + ", getMvId()="
				+ getMvId() + ", getClass()=" + getClass() + ", hashCode()=" + hashCode() + ", toString()="
				+ super.toString() + "]";
	}



	public String getTtl() {
		return ttl;
	}



	public void setTtl(String ttl) {
		this.ttl = ttl;
	}



	public String getMvRtng() {
		return mvRtng;
	}



	public void setMvRtng(String mvRtng) {
		this.mvRtng = mvRtng;
	}



	public String getRnngTm() {
		return rnngTm;
	}



	public void setRnngTm(String rnngTm) {
		this.rnngTm = rnngTm;
	}



	public String getRlsDt() {
		return rlsDt;
	}



	public void setRlsDt(String rlsDt) {
		this.rlsDt = rlsDt;
	}



	public String getSmmr() {
		return smmr;
	}



	public void setSmmr(String smmr) {
		this.smmr = smmr;
	}



	public String getMainPstrUrl() {
		return mainPstrUrl;
	}



	public void setMainPstrUrl(String mainPstrUrl) {
		this.mainPstrUrl = mainPstrUrl;
	}



	public String getFbUrl() {
		return fbUrl;
	}



	public void setFbUrl(String fbUrl) {
		this.fbUrl = fbUrl;
	}



	public String getxUrl() {
		return xUrl;
	}



	public void setxUrl(String xUrl) {
		this.xUrl = xUrl;
	}



	public String getIngrmUrl() {
		return ingrmUrl;
	}



	public void setIngrmUrl(String ingrmUrl) {
		this.ingrmUrl = ingrmUrl;
	}



	public String getTgln() {
		return tgln;
	}



	public void setTgln(String tgln) {
		this.tgln = tgln;
	}



	public String getOrgnlTtl() {
		return orgnlTtl;
	}



	public void setOrgnlTtl(String orgnlTtl) {
		this.orgnlTtl = orgnlTtl;
	}



	public String getPlyng() {
		return plyng;
	}



	public void setPlyng(String plyng) {
		this.plyng = plyng;
	}



	public String getOrgnlLngg() {
		return orgnlLngg;
	}



	public void setOrgnlLngg(String orgnlLngg) {
		this.orgnlLngg = orgnlLngg;
	}



	public String getBdgt() {
		return bdgt;
	}



	public void setBdgt(String bdgt) {
		this.bdgt = bdgt;
	}



	public long getBxOffcRvn() {
		return bxOffcRvn;
	}



	public void setBxOffcRvn(long bxOffcRvn) {
		this.bxOffcRvn = bxOffcRvn;
	}



	public void setMvId(String mvId) {
		this.mvId = mvId;
	}



	private String fbUrl;

	private String xUrl;

	private String ingrmUrl;

	private String tgln;

	private String orgnlTtl;

	private String plyng;

	private String orgnlLngg;

	private String bdgt;

	private long bxOffcRvn;

	

	public String getMvId() {

		return this.mvId;
	}
}
