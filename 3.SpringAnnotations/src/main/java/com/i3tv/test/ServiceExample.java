package com.i3tv.test;

import org.springframework.stereotype.Service;

@Service
public class ServiceExample {
	
	private BeanExample beanExample;
	
	public String print() {
		return beanExample.getProperty();
	}
}
