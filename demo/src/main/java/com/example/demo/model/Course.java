package com.example.demo.model;
class Course
{
public string id;
public string title;
 public int capacity;
 public int enrolledCount; 
public Course()
{
id="";
title="";
capacity=0;
enrolledCount=0;
}
public void setId(String id)
{
this.id=id;
}
public String getId()
{
return this.id;
}
public void setTitle(String title)
{
 this.title=title;
}
public String getTitle()
{
return this.title;
}
public void setCapacity(int capacity)
{
this.capacity=capacity;
}
public int getCapacity()
{
return this.capacity;
}
public void setEnrolledCount(int enrolledCount)
{
this.enrolledCount=enrolledCount;
}
public void getEnrolledCount()
{
return this.enrolledCount;
}

}