package BASIC;

import java.awt.desktop.SystemEventListener;
import java.util.ArrayList;

public class Student {
    private String name;
    private ArrayList<Double> grades;
    public Student(String name )
    {
        this.name = name;
        this.grades = new ArrayList<> ();
    }
    // Add grade
    public void add_Grade(double grade)
    {
        if(grade < 0.0 || grade >10.0)
        {
            System.out.println("grade must be between 0.0 to 10.0");
            return;
        }
        if(grades.size() > 50)
        {
            System.out.print("maximum grade size is 50!");
            return;
        }
        grades.add(grade);

    }
    public void remove_Grade(double grade )
    {
        if(grades.remove(Double.valueOf(grade)))
        {
            System.out.println("Grade removed!");
        }
        else {
            System.out.println("Grade not found!");
        }

    }
    public double calculate_cgpa()
    {

        if(grades.isEmpty())
        {
            throw  new IllegalStateException("At least one grade is required to compute  CGPA");

        }
        double sum = 0 ;
        for(double grade : grades)
        {
            sum+=grade;
        }
        return  Math.round((sum / grades.size()) * 100.0) /100.0;

    }
    public void display()
    {
        System.out.println("CGPA:"+grades);
    }
    // get name
    public String getName() {
        return name;
    }

}
