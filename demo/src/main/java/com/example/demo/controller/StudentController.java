import com.example.demo.model;
@RestController
@RequestMapping("/api")
class StudentController
{
public int capacity=10;
public List<Student> students =new ArrayList<>();
public List<Course> courses =new ArrayList<>();
public List<Student,Course> enroll =new ArrayList<>();
@PostMapping("/student")
public String createStudent(@RequestBody Student s)
{
if(capacity==0)return "capacity not enough");
Student s1=new Student();
s1=s;
capacity--;
students.add(s1);
return "added successfully";
}
@PostMapping("/course")
public String createCourse(@RequestBody Course c)
{
course c1=new Course();
c1=c;
course.add(c1);
return "added successfully";
}
@PostMapping("/enroll")
public String createCourse(@RequestBody Student s,@RequestBody Course c)
{
for(auto & c1 :courses)
{
if(c.getId()==c1.getId())
{
if(c1.getCapacity()<=0)return "capacity is full for this course";
enroll.add(s,c);
capacity--;
int temp=c1.getCapacity();
c1.setCapacity(temp--);
break;
}
}
return "added successfully";
}
@GetMapping("/courses/id/Students")
public List<Student> getAllStudents(@PathVariable String id,@RequestBody Student s1,@RequestBody Course c1)
{
List<Student> ans=new ArrayList<>();
for(auto & e:enroll)
{
if(e.Course.getId()==Id)ans.add(e.front);
}
return ans;
}
@GetMapping("/students/id/courses")
public List<Course> getAllCourse(@PathVariable String id,@RequestBody Student s1,@RequestBody Course c1)
{
List<Course> ans=new ArrayList<>();
for(auto & c:Courses)
{
if(c.getId()==Id)ans.add(c);
}
return ans;
}
@DeleteMapping("/uneroll")
public String delete(@PathVariable String id,@RequestBody Student s1)
{
List<Course> ans=new ArrayList<>();
for(auto & s:students)
{
if(id==s)ans.delete(s);
}
return "delete succesful");
}

}