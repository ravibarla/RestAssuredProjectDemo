package testdata;

import pojo.LoginPayloadPojo;

public class LoginTestData {
public LoginPayloadPojo addLoginTestData(String username,String password) {
	LoginPayloadPojo loginPayload = new LoginPayloadPojo();
	loginPayload.setDeviceType("MOBILE");
	loginPayload.setDomainName("ice.igamew.com");
	loginPayload.setLoginDevice("ANDROID_APP_CASH");
	loginPayload.setLoginToken("12345");
	loginPayload.setPassword(password);
	loginPayload.setRequestIp("127.0.0.1");
	loginPayload.setTrackingCipher("");
	loginPayload.setUserAgent("Dalvik/2.1.0");
	loginPayload.setUserName(username);
	return loginPayload;
}
}
