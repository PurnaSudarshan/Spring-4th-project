package com.example.demo;

import org.springframework.stereotype.Component;

@Component("lap")
public class Laptop implements ElectronicDevice {
	@Override
	public void useDevice() {
			System.out.println("laptop is a electronic device");
		
	}
}
