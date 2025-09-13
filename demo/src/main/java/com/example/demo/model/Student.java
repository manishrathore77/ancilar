package com.example.demo.model;
class Student
{
public String id;
public String name;
public String email;
Student()
{
id="";
name="";
email="";

}
public void setId(String id)
{
this.id=id;
}
public String getId()
{
return this.id;
}
public void setName(String name)
{
this.name=name;
}
public String getName()
{
return this.name;
}
public String setEmail(String email)
{
this.email=email;
}
public String getEmail()
{
return this.email;
}
}
}