package pojo;

public class LoginPayloadPojo {
	  private String deviceType;
	    private String domainName;
	    private String loginDevice;
	    private String loginToken;
	    private String password;
	    private String requestIp;
	    private String trackingCipher;
	    private String userAgent;
	    private String userName;
		public String getDeviceType() {
			return deviceType;
		}
		public void setDeviceType(String deviceType) {
			this.deviceType = deviceType;
		}
		public String getDomainName() {
			return domainName;
		}
		public void setDomainName(String domainName) {
			this.domainName = domainName;
		}
		public String getLoginDevice() {
			return loginDevice;
		}
		public void setLoginDevice(String loginDevice) {
			this.loginDevice = loginDevice;
		}
		public String getLoginToken() {
			return loginToken;
		}
		public void setLoginToken(String loginToken) {
			this.loginToken = loginToken;
		}
		public String getPassword() {
			return password;
		}
		public void setPassword(String password) {
			this.password = password;
		}
		public String getRequestIp() {
			return requestIp;
		}
		public void setRequestIp(String requestIp) {
			this.requestIp = requestIp;
		}
		public String getTrackingCipher() {
			return trackingCipher;
		}
		public void setTrackingCipher(String trackingCipher) {
			this.trackingCipher = trackingCipher;
		}
		public String getUserAgent() {
			return userAgent;
		}
		public void setUserAgent(String userAgent) {
			this.userAgent = userAgent;
		}
		public String getUserName() {
			return userName;
		}
		public void setUserName(String userName) {
			this.userName = userName;
		}
}
