package com.example.finalmobileas;

import java.util.ArrayList;

public class Film {

    public String name;

    public String movieDescription;
    public String description;
    public int imageId;



    public Film(String name, String description, String movieDescription, int imageId) {
        this.name = name;
        this.description = description;
        this.movieDescription = movieDescription;
        this.imageId = imageId;

    }

    public static ArrayList<Film> getFilms() {

        ArrayList<Film> films = new ArrayList<>();

        films.add(new Film("Project Hail Mary", "2h 15m • 12A","Science teacher Ryland Grace wakes up alone on a spaceship with no memory of how he got there. He discovers he must solve the mystery of a substance causing the sun to die and find a way to save Earth.",R.drawable.poster1));
        films.add(new Film("Spider Man Now Way Home", "1h 45m • 12A","After Spider-Man's identity is revealed to the world, Peter Parker asks Doctor Strange for help. However, a spell goes wrong and brings dangerous villains from other universes into his world", R.drawable.poster2));
        films.add(new Film("The Odyssey", "2h 05m • 15","After the Trojan War, Odysseus, King of Ithaca, begins a dangerous journey home. Along the way, he faces mythical creatures, gods and numerous challenges.", R.drawable.poster3));
        films.add(new Film("ICE AGE Boiling Point", "1h 50m • PG","Manny, Sid, Diego and the rest of the herd return for a new adventure in the Lost World. They face dinosaurs, lava and dangerous obstacles while trying to protect a rare dinosaur egg", R.drawable.poster4));
        films.add(new Film("Thomas Crown Affair", "1h 50m • 15","Michael B. Jordan stars as a mysterious and wealthy man involved in a dangerous heist thriller, where the most dangerous person in the room may be the one nobody is watching.", R.drawable.poster5));
        films.add(new Film("Not Alone", "1h 30m • PG","Joe, an introverted rocket mechanic, meets Fran, an astro-botanist developing a plant-powered rocket. Their lives become complicated when three small aliens take refuge in Joe's home and need their help getting back home", R.drawable.poster6));
        films.add(new Film("Fight Club", "1h 50m • 18","An unhappy office worker meets the charismatic Tyler Durden. Together, they create an underground fight club where men take part in brutal bare-knuckle fights.", R.drawable.poster7));
        films.add(new Film("The Wolf of wall street", "2h • 18","Based on a true story, Jordan Belfort rises from a young stockbroker to a wealthy Wall Street businessman. His success brings money, power and a lifestyle filled with excess and corruption.", R.drawable.poster8));
        films.add(new Film("Project X", "2h • 18","Three high school friends decide to throw a party to make themselves famous. What starts as a small gathering quickly spirals out of control as the party becomes increasingly chaotic.", R.drawable.poster9));


        return films;
    }

}

