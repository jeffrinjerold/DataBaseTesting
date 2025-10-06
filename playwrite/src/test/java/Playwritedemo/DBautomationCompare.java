package Playwritedemo;

import org.testng.Assert;
import org.testng.annotations.*;

import java.sql.*;
import java.util.Objects;

public class DBautomationCompare {

    Connection con=null;
    Statement st = null;
    ResultSet rs;
    CallableStatement cst;
    ResultSet rs1;
    ResultSet rs2;

    @BeforeClass
   public void setup() throws SQLException {

        con = DriverManager.getConnection("jdbc:mysql://localhost:3306/classicmodels","root","Jeffrinjeff#");
    }
    @AfterClass
    public void teardown() throws SQLException {

        con.close();
    }
    @Test(priority = 1)
    public void testautomation() throws SQLException {

        st= con.prepareCall("CALL customers()");
        rs = st.executeQuery("show procedure status where name = 'SedemolectAllCustomer'");
        rs.next();
        Assert.assertEquals(rs.getString("Name"),"SedemolectAllCustomer");
    }
//    @Test(priority = 2)
//    public void Equalstatements() throws SQLException {
//        cst = con.prepareCall("CALL SedemolectAllCustomer ()");
//        rs1 = cst.executeQuery();
//
//        Statement st = con.createStatement();
//        rs2 = st.executeQuery("Select * from customers");
//
//
//        Assert.assertEquals(compareResult(rs1,rs2),true);
//    }
//@Test(priority = 2)
//public void Equalstatements() throws SQLException {
//    cst = con.prepareCall("CALL SedemolectAllCustomerByCity(?)");
//    cst.setString(1,"Singapore");
//    rs1 = cst.executeQuery();
//
//    Statement st = con.createStatement();
//    rs2 = st.executeQuery("Select * from customers where city='Singapore'");
//
//
//    Assert.assertEquals(compareResult(rs1,rs2),true);
//}
    @Test(priority = 2)
    public void Equalstatements() throws SQLException {
        cst = con.prepareCall("CALL SedemolectAllCustomerByCityAndPcode(?,?)");
        cst.setString(1,"Singapore");
        cst.setString(2,"079903");
        rs1 = cst.executeQuery();

        Statement st = con.createStatement();
        rs2 = st.executeQuery("SELECT * FROM customers WHERE City = 'Singapore' AND postalCode = '079903'");


        Assert.assertEquals(compareResult(rs1,rs2),true);
    }
    public boolean compareResult(ResultSet resultSet1,ResultSet resultSet2) throws SQLException {
        while (resultSet1.next()){
            resultSet2.next();
            int count  = resultSet1.getMetaData().getColumnCount();
            for (int i = 1 ;i<=count;i++){
                if(!Objects.equals(resultSet1.getString(i),resultSet2.getString(i))){
                    return false;
                }
            }
        }
        return true;
    }
}
