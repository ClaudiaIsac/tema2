package org.example.lumina;

public class Light {

    public String light;

    public Light (String light){
        this.light = light;
    }

    public void turnOn(){
        System.out.println(light + " este acum aprinsa.");
    }

    public void turnOff() {
        System.out.println(light + " este acum stinsa.");
    }

    public void dim(){
        System.out.println(light + " am redus luminiozitatea cu 20%.");
    }

    public void brighten(){
        System.out.println(light + " am crescut luminiozitatea cu 30%.");
    }

}
