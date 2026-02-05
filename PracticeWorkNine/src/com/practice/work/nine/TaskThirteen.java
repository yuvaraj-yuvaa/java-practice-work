package com.practice.work.nine;
//13.	Animal with sound, create multiple animal

class Animal {
	String name;
	String sound;
	
	void animalSound() {
		System.out.println(name +" : " + sound);
	}
}
public class TaskThirteen {
	public static void main(String[] args) {

		Animal animal1 = new Animal();
		animal1.name = "Dog";
		animal1.sound = "wow wow";
		animal1.animalSound();
		
		Animal animal2 = new Animal();
		animal2.name = "Cat";
		animal2.sound = "meow meow";
		animal2.animalSound();
		
		Animal animal3 = new Animal();
		animal3.name = "Goat";
		animal3.sound = "meha meha";
		animal3.animalSound();

	}

}
