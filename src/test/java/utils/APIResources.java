package utils;


public enum APIResources {
		LoginAPI("/preLogin/playerLogin");
	    private String resource;

	    // Constructor (REQUIRED)
	    APIResources(String resource) {
	        this.resource = resource;
	    }

	    public String getResource() {
	        return resource;
	    }
}
