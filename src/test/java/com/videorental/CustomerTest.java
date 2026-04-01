package com.videorental;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class CustomerTest {
    private static final String NAME = "NAME_NOT_IMPORTANT";
    private static final String TITLE = "TITLE_NOT_IMPORTANT";

    Customer customer = new Customer(NAME);

    @Test
    public void returnNewCustomer() {
        assertNotEquals(null, customer);
    }

    @Test
    public void statementForNoRental(){
        // assert
        assertEquals("Rental Record for NAME_NOT_IMPORTANT\n" +
                "Amount owed is 0.0\n" +
                "You earned 0 frequent renter pointers", customer.statement());
    }

    @Test
    public void statementForRegularMovieRentalForLessThan3Days(){
        // arrange
        customer.addRental(createRentalFor(2, Movie.REGULAR));

        // assert
        assertEquals("Rental Record for NAME_NOT_IMPORTANT\n" +
                "\t2.0(TITLE_NOT_IMPORTANT)\n" +
                "Amount owed is 2.0\n" +
                "You earned 1 frequent renter pointers", customer.statement());
    }

    @Test
    public void statementForRegularMovieRentalForMoreThan2Days(){
        // arrange
        customer.addRental(createRentalFor(3, Movie.REGULAR));

        // assert
        assertEquals("Rental Record for NAME_NOT_IMPORTANT\n" +
                "\t3.5(TITLE_NOT_IMPORTANT)\n" +
                "Amount owed is 3.5\n" +
                "You earned 1 frequent renter pointers", customer.statement());
    }

    @Test
    public void statementForNewReleaseMovie(){
        // arrange
        customer.addRental(createRentalFor(1, Movie.NEW_RELEASE));

        // assert
        assertEquals("Rental Record for NAME_NOT_IMPORTANT\n" +
                "\t3.0(TITLE_NOT_IMPORTANT)\n" +
                "Amount owed is 3.0\n" +
                "You earned 1 frequent renter pointers", customer.statement());
    }

    @Test
    public void statementForChildrensMovieRentalMoreThan3Days(){
        // arrange
        customer.addRental(createRentalFor(4, Movie.CHILDRENS));

        // assert
        assertEquals("Rental Record for NAME_NOT_IMPORTANT\n" +
                "\t3.0(TITLE_NOT_IMPORTANT)\n" +
                "Amount owed is 3.0\n" +
                "You earned 1 frequent renter pointers", customer.statement());
    }

    @Test
    public void statementForChildrensMovieRentalLessThan4Days(){
        // arrange
        customer.addRental(createRentalFor(3, Movie.CHILDRENS));

        // assert
        assertEquals("Rental Record for NAME_NOT_IMPORTANT\n" +
                "\t1.5(TITLE_NOT_IMPORTANT)\n" +
                "Amount owed is 1.5\n" +
                "You earned 1 frequent renter pointers", customer.statement());
    }

    @Test
    public void statementForNewReleaseMovieRentalMoreThan1Day(){
        // arrange
        customer.addRental(createRentalFor(2, Movie.NEW_RELEASE));

        // assert
        assertEquals("Rental Record for NAME_NOT_IMPORTANT\n" +
                "\t6.0(TITLE_NOT_IMPORTANT)\n" +
                "Amount owed is 6.0\n" +
                "You earned 2 frequent renter pointers", customer.statement());
    }

    @Test
    public void statementForFewMovieRental(){
        customer.addRental(createRentalFor(1, Movie.REGULAR));
        customer.addRental(createRentalFor(4, Movie.NEW_RELEASE));
        customer.addRental(createRentalFor(4, Movie.CHILDRENS));

        assertEquals("Rental Record for NAME_NOT_IMPORTANT\n" +
                "\t2.0(TITLE_NOT_IMPORTANT)\n" +
                "\t12.0(TITLE_NOT_IMPORTANT)\n" +
                "\t3.0(TITLE_NOT_IMPORTANT)\n" +
                "Amount owed is 17.0\n" +
                "You earned 4 frequent renter pointers", customer.statement());
    }

    @Test
    public void setPriceCode(){ // coverage
        // arrange
        Movie movie = getMovie(Movie.NEW_RELEASE); // +2
        movie.setPriceCode(Movie.REGULAR); // 신간 끝났음 +1
        customer.addRental(createRentalFor(3, movie.getPriceCode()));

        // assert
        assertEquals("Rental Record for NAME_NOT_IMPORTANT\n" +
                "\t3.5(TITLE_NOT_IMPORTANT)\n" +
                "Amount owed is 3.5\n" +
                "You earned 1 frequent renter pointers", customer.statement());

    }

    private static Rental createRentalFor(int daysRented, int priceCode) {
        Movie movie = getMovie(priceCode);
        return new Rental(movie, daysRented);
    }

    private static Movie getMovie(int priceCode) {
        switch (priceCode) {
            case Movie.REGULAR:
                return new RegularMovie(TITLE);
            case Movie.NEW_RELEASE:
                return new NewReleaseMovie(TITLE);
            case Movie.CHILDRENS:
                return new ChildrenMovie(TITLE);
            default:
                return null;
        }
    }
}
