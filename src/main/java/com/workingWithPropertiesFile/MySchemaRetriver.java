package com.workingWithPropertiesFile;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component("schemaConfig")
public class MySchemaRetriver {

		// Go to (src/main/resources) to see the value getting accessed here 
		//expression language -> ${...}
	
		@Value("${db.url}") 
		private String url;
		
		@Value("${db.user}") 
		private String user;
		
		@Value("${db.pass}") 
		private String password;

		@Override
		public String toString() {
			return "Data_Base_Config -> [url=" + url + "] [user=" + user + "] [password=" + password + "]";
		
	}
}
