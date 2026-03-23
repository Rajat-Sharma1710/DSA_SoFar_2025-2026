package com.allTypes;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class ImplementationComparable {
    public static void main(String[] args) {
        List<Movie> list = new ArrayList<>();

//        System.out.println("Before Sorting the list -> ");
        list.add(new Movie(8, "Narnia", 2005));
        list.add(new Movie(9, "Stranger Things", 2015));
        list.add(new Movie(8.5d, "Harry Potter", 2007));

//        System.out.println(list);
//        Collections.sort(list);
//        System.out.println("After Sorting the list -> ");
//        System.out.println(list);

        // To Use Comparator
        Collections.sort(list, new Rating());
    }
}

class Movie implements Comparable<Movie> {
    double rating;

    String name;

    int releaseYear;

    public Movie(double rating, String name, int releaseYear) {
        this.rating = rating;
        this.name = name;
        this.releaseYear = releaseYear;
    }

    public double getRating() {
        return rating;
    }

    public void setRating(int rating) {
        this.rating = rating;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getReleaseYear() {
        return releaseYear;
    }

    public void setReleaseYear(int releaseYear) {
        this.releaseYear = releaseYear;
    }

    @Override
    public int compareTo(Movie o) {
        return (int) (o.releaseYear - this.releaseYear);
    }

    @Override
    public String toString() {
        return this.rating + " - " + this.name + " - " + this.releaseYear;
    }
}

// To use comparator....
class Rating implements Comparator<Movie> {

    @Override
    public int compare(Movie o1, Movie o2) {
        return (int) (o1.rating - o2.rating);
    }
}
