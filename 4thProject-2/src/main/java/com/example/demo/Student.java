package com.example.demo;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class Student {
		ElectronicDevice ed;
	
		void work() {
			System.out.println("Student is working");
		}
		
		void workDevice() {
			ed.useDevice();
		}

		public Student(@Qualifier("lap") ElectronicDevice ed) {
			super();
			this.ed = ed;
		}

		
		
		
}
