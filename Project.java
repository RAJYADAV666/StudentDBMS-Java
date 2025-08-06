// Custmised Database Managment Systeam
class node
{
    private static int Counter = 1;
    public int Rno;
    public String Name;
    public String City;
    public int Marks;

    public  node next;

    public node( String B, String C ,int D)
    {
        Rno=Counter;
        Counter++;
        Name=B;
        City =C;
        Marks=D; 
        next = null;
    }
}

class DBMS
{
    private node first ;

    public DBMS()
    {
        first = null;
        System.out.println("DBMS initalised sucessfully...");
        System.out.println("Student Table get created Sucessfully..");
    }

    //InsertLast
    //Inser into table Student values(1,Amit,pune,89);
    public void InsertIntoTable(String Name ,String City , int Marks)
    {
        node newn = new node(Name,City,Marks);

        if(first ==null)
        {
            first = newn;
        }
        else
        {
          node temp = first;

          while(temp.next !=null)
          {
            temp = temp.next;
          }

           temp.next=newn;
        }
        System.out.println("One Record gets inserted Sucessfully...");
    }
    // select * From student;
    public void SelectStarFrom()
    {
        System.out.println("Data from the Student table is :");
        node temp = first;

        System.out.println("---------------------------------------------------------");

        while(temp !=null)
        {
            System.out.println(temp.Rno+"\t"+temp.Name+"\t"+temp.City+"\t"+temp.Marks);
            temp = temp.next;
        }
        System.out.println("---------------------------------------------------------");
    }

    // Select * from student where city = '';
    public void SelectStarFromWhereCity(String str)
    {
        System.out.println("Data from the Student table Where City is:"+str);
        node temp = first;

        System.out.println("---------------------------------------------------------");

        while(temp !=null)
        {
            if(str.equals(temp.City))
            {
               System.out.println(temp.Rno+"\t"+temp.Name+"\t"+temp.City+"\t"+temp.Marks);
            }
             temp = temp.next;
           
        }
        System.out.println("---------------------------------------------------------");
    }

   // select Count(Marks) from student;
    public void SelectCount()
    {
        node temp = first ;
        int iCnt =0;

        while(temp !=null)
        {
            temp = temp.next;
            iCnt++;
        }
        System.out.println("Number of records in the table "+iCnt);
    }

    // Select Sum(Marks ) from student 
    public void SelectSum()
    {
        node temp = first;
        int Sum =0;

        while(temp !=null)
        {
            Sum = Sum +temp.Marks;
            temp=temp.next;
        }

        System.out.println("Sumation of Marks column is :"+Sum);
    }

    // Select Avg(Marks) from student

    public void SelectAvg()
    {  node temp = first;
        int Sum =0;
        int iCnt =0;


        while(temp !=null)
        {
            Sum =( Sum +temp.Marks);
            temp=temp.next;
            iCnt++;
        }
        System.out.println("Average  of Marks column is :"+((float)(float)Sum/(float)iCnt));
    }

    // select Max(Marks) from Student;
    public void SelectMax()
    {
        node temp = first;
        int iMax=0;

        if(temp !=null)
        {
            iMax = temp.Marks;
        }
        while(temp !=null)
        {
            if(temp.Marks > iMax)
            {
                iMax = temp.Marks;
            }

            temp = temp.next;
        }
        System.out.println("Maximum of Mark Column is :"+iMax);

    }

    // Select Min(Marks)from student;
    public void SelectMin()
    {
        node temp = first;
        int iMin=0;

        if(temp !=null)
        {
            iMin = temp.Marks;
        }
        while(temp !=null)
        {
            if(temp.Marks < iMin)
            {
                iMin = temp.Marks;
            }

            temp = temp.next;
        }
        System.out.println("Minimum of Mark Column is :"+iMin);
    }  

    // select * frpm student where name=""''
    public void SelectStarFromName(String str)
    {
        node temp = first;

        System.out.println("Information of all student With the Name :"+str);
        while(temp!=null)
        {

            if(str.equals(temp.Name))
            {
                System.out.println(temp.Rno+"\t"+temp.Name+"\t"+temp.City+"\t"+temp.Marks);
            }

            temp =temp.next;
        }

    }

   // update student set City ="___" Where Rno =___;
   public void UpdateCity(int no , String str)
   {
        node temp = first;

        while(temp !=null)
        {
            if(no==(temp.Rno)) 
            {
                temp.City = str;
                break;
            }

            temp = temp.next;
        }
        System.out.println("Record gets Updated.... :"+str);
    }

    // delete from student where Rno =____;
    public void DeleteFrom(int no)
    {
        node temp = first ;
        // If Linklist is Empty
        if(temp == null)
        {
            return;
        }
        // if first node is the targated node

        if(temp.Rno == no)
        {
            first = first.next;
            return ;
        }

        while(temp.next!=null)
        {
           
            if(temp.next.Rno == no)
            {
                temp.next = temp.next.next;
                break;
            }

             temp = temp.next;
        }


    }
 
}
class Project
{
    public static void main(String arg[])
    {
         DBMS obj = new DBMS();

         obj.InsertIntoTable("Amit","Pune",89);
         obj.InsertIntoTable("Pooja","Mumabi",78);
         obj.InsertIntoTable("Gauri","Pune",79);
         obj.InsertIntoTable("Rahul","Satara",79);
         obj.InsertIntoTable("Neha","Pune",65);
         obj.InsertIntoTable("Amit","satara",63);

         obj.SelectStarFrom();

         obj.SelectStarFromWhereCity("Pune");

         obj.SelectCount();

         obj.SelectSum();

         obj.SelectAvg();

         obj.SelectMax();

         obj.SelectMin();

         obj.SelectStarFromName("Amit");

         obj.UpdateCity(1,"Satara");

         obj.DeleteFrom(4);

        obj.InsertIntoTable("pratik","Karad",63);

        obj.SelectStarFrom();

    }
}

/*
Supporated Queries

1]  insert into student values("Amit","pune",78);
2]  select * from student;
3]  select * from student where City ='pune';
4]  select Count(Marks) from student;
5]  select Avg(Marks) from student;
6]  select Max(Marks) from student;
7]  select Min (Marks) from Student;
8]  select * from student where name ="";
9]  update student set City ="___" Where Rno =___;
10] Delete from student where Rno =____;


*/ 