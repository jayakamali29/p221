package com.wipro.bank.service;

public class BankService {



    public void calculate(float principal, int tenure, int age, String gender) {

        float rateOfInterest;



        // Gender-based and age-based simple example

        if (age > 60) {

            rateOfInterest = 8.0f;  // Senior citizen

        } else if (gender.equalsIgnoreCase("female")) {

            rateOfInterest = 7.5f;  // Special female rate

        } else {

            rateOfInterest = 7.0f;  // Normal rate

        }



        float simpleInterest = (principal * rateOfInterest * tenure) / 100;



        System.out.println("Principal: " + principal);

        System.out.println("Rate of Interest: " + rateOfInterest + "%");

        System.out.println("Tenure: " + tenure + " years");

        System.out.println("Simple Interest: " + simpleInterest);

    }

}