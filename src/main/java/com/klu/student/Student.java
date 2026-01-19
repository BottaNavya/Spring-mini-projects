package com.klu.student;

public class Student
{
    private int studentid;
    private String name;
    private Address address;

    public void setId(int studentid)
    {
        this.studentid = studentid;
    }

    public void setName(String name)
    {
        this.name = name;
    }

    // 🔥 FIX IS HERE
    public void setAddress(Address address)
    {
        this.address = address;
    }

    @Override
    public String toString()
    {
        return "Student{id=" + studentid +
               ", name='" + name + "'" +
               ", address=" + address + "}";
    }
}