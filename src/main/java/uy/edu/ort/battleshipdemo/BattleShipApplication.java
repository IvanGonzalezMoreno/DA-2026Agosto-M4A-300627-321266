package uy.edu.ort.battleshipdemo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import uy.edu.ort.battleshipdemo.modelo.Precarga;

@SpringBootApplication
public class BattleShipApplication {

	public static void main(String[] args) {
		Precarga.cargar();
		SpringApplication.run(BattleShipApplication.class, args);
	}

}
