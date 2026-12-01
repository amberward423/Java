package controller;

import model.Pet;

public class PetController {
    private Pet pet;

    public PetController(Pet pet){
        this.pet = pet;
    }

    public void movePet(double targetX, double targetY) {

        double dx = targetX - pet.getX();
        double dy = targetY - pet.getY();
        double distance = Math.sqrt(Math.pow(dx, 2) + Math.pow(dy, 2));
        double speed = 3;

        if (distance == 0) {

        } else if (distance <= speed) {
            pet.setPosition(targetX, targetY);

        } else {
            double horizontal = dx/distance;
            double vertical = dy/distance;
            double hmove = horizontal * speed;
            double vmove = vertical * speed;

            pet.setPosition(pet.getX() + hmove, pet.getY()+ vmove);





        }
    }

}
