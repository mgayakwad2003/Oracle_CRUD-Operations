import oracle.jdbc.proxy.annotation.Pre;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.util.Scanner;

public class Oracle_CRUD {
    public static void main(String[] args) {
        String oracleDriver="oracle.jdbc.driver.OracleDriver";
        String oracleUrl="jdbc:oracle:thin:@localhost:1521:xe";
        String userName="SYSTEM";
        String password="manu24";

        try{
            //1.Register Driver
            Class.forName(oracleDriver);
            //2.Connection Establish
            Connection con=DriverManager.getConnection(oracleUrl,userName,password);
            System.out.println("Connection Successfully....");

            System.out.println("Enter choices...");
            System.out.println("PRESS 1: To Insert Record in table");
            System.out.println("PRESS 2: To Update Record");
            System.out.println("PRESS 3: To Delete student Record");
            System.out.println("PRESS 4: To Select Students Record");
            Scanner sc=new Scanner(System.in);
            String Choices=sc.next();
            switch (Choices){
                case "1":
                    System.out.println("Enter id to store in database: ");
                    int id=sc.nextInt();
                    System.out.println("Enter Name to store in database: ");
                    String name=sc.next();
                    System.out.println("Enter Course Name to store in databse: ");
                    String Course=sc.next();
                    System.out.println("Enter Age to store in databse: ");
                    int age=sc.nextInt();
                    PreparedStatement insert=con.prepareStatement("insert into stud values(?,?,?,?)");{
                        insert.setInt(1,id);
                        insert.setString(2,name);
                        insert.setString(3,Course);
                        insert.setInt(4,age);
                       }
                    int count1=insert.executeUpdate();
                System.out.println(count1+": Student Record Inserted");
                break;
                case "2":
                    System.out.println("Enter Id to update Couse Name: ");
                    int update_id=sc.nextInt();
                    System.out.println("Enter New Course Name to update: ");
                    String course=sc.next();
                    PreparedStatement update=con.prepareStatement("update stud set course=? where stu_id=?");{
                        update.setString(1,course);
                        update.setInt(2,update_id);
                    }
                    int count2=update.executeUpdate();
                System.out.println(count2+": Couse Name Updated");
                break;
                case "3":
                    System.out.println("Enter Student Id to delete Record: ");
                    int del_id=sc.nextInt();
                    PreparedStatement delete=con.prepareStatement("delete from stud where stu_id=?");{
                        delete.setInt(1,del_id);
                }
                int count3=delete.executeUpdate();
                System.out.println(count3+": Record Deleted Successfully...");
                break;
                case "4":
                    PreparedStatement search=con.prepareStatement("select * from stud");
                    ResultSet rs=search.executeQuery();
                    while (rs.next()){
                        System.out.println(rs.getInt("stu_id")+" | "+rs.getString("name")+" | "+rs.getString("course")+" | "+rs.getString("age"));
                    }
            }
            sc.close();
            //5.Close Connection
            con.close();
        }catch (Exception e){
            e.printStackTrace();
        }
    }

}