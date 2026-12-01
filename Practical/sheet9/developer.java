/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package javaapplication8383;

/**
 *
 * @author STUDENT
 */
public class developer extends employee{
    private String programmingLanguage;

    public developer(String name, double baseSalary,
                     String programmingLanguage) {
        super(name, baseSalary);
        this.programmingLanguage = programmingLanguage;
    }

    @Override
    public double calculatePay() {
        return baseSalary * 1.10;
    }

    @Override
    public String getDetails() {
        return "Developer: " + name
                + " | Language: " + programmingLanguage
                + " | Total Pay: $" + calculatePay();
    }

    public String getProgrammingLanguage() {
        return programmingLanguage;
    }

    @Override
    public boolean equals(Object o) {
        if (o instanceof developer) {
            developer d = (developer) o;

            return programmingLanguage.equals(d.programmingLanguage)
                    && Double.compare(baseSalary, d.baseSalary) == 0;
        }
        return false;
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(
                programmingLanguage, baseSalary);
    }
}
    

