package com.sddirectory;

import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.sddirectory.controller.ShinseiController;

@SpringBootApplication
public class SeidoDirectoryApplication {

	public static void main(String[] args) throws ClassNotFoundException {
		//SpringApplication.run(SeidoDirectoryApplication.class, args);

		
        ShinseiController shinseiController = new ShinseiController();
        shinseiController.viewData();


	}

}
