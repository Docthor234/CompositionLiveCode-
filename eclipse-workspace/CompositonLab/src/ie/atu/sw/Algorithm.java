package ie.atu.sw;
//enum with no dependencies

public enum Algorithm {
	GZIP	("GZ"),
	ZIP		("ZIP"),
	NONE 	("txt");
	
	private final String extention;
	
	Algorithm(String extention){
		this.extention = extention;
		
	}
	public String extension() {
		return extention;
	}

}
