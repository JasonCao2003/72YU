package xupt.se.qinling.dao;

import java.sql.ResultSet;
import java.util.LinkedList;
import java.util.List;
import xupt.se.qinling.idao.iCustomerDAO;
import xupt.se.qinling.model.Customer;
import xupt.se.util.DBUtil;
public class CustomerDAO extends BasicDAO<Customer> implements iCustomerDAO {
    @SuppressWarnings("finally")
    @Override
    public int insert(Customer cus)
    {
        int result=0;
        try
        {
            String sql="insert into customer(cus_uid,cus_pwd)" + " values('"+ cus.getCus_uid() + "', '" + cus.getCus_pwd() +  " ')";
            DBUtil db=new DBUtil();
            db.openConnection();
            ResultSet rst=db.getInsertObjectIDs(sql);
            if(rst != null && rst.first())
            {
                cus.setCus_id(rst.getInt(1));
            }
            db.close(rst);
            db.close();
            result=1;
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }
        finally
        {
            return result;
        }
    }

    @SuppressWarnings("finally")
    @Override
    public int update(Customer cus)
    {
        int result=0;
        try
        {
            String sql="update customer set " + " cus_uid = '" + cus.getCus_uid() + "' ," + " cus_pwd = '" + cus.getCus_pwd()+ "'"  ;
            sql+=" where cus_id = " + cus.getCus_id();
            DBUtil db=new DBUtil();
            db.openConnection();
            result=db.execCommand(sql);
            db.close();
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }
        finally
        {
            return result;
        }
    }

    @Override
    public int delete(int ID)
    {
        int result=0;
        try
        {
            String sql="delete from  customer where cus_id = " + ID;
            DBUtil db=new DBUtil();
            db.openConnection();
            result=db.execCommand(sql);
            db.close();
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }
        return result;
    }




    @Override
    public List<Customer> select(int id)
    {
        DBUtil db=null;
        List<Customer> cusList=null;
        cusList=new LinkedList<Customer>();
        try
        {
            String sql=null;
            if(id==-1){
                sql="select * from customer";
            }else {
                sql="select * from customer where cus_id ="+id;
            }
            db=new DBUtil();
            if(!db.openConnection())
            {
                System.out.print("fail to connect database");
                return null;
            }
            ResultSet rst=db.execQuery(sql);
            if(rst != null)
            {
                while(rst.next())
                {
                    Customer cus=new Customer();
                    cus.setCus_id(rst.getInt("cus_id"));
                    cus.setCus_uid(rst.getString("cus_uid"));
                    cus.setCus_pwd(rst.getString("cus_pwd"));
                    cusList.add(cus);
                }
            }
            db.close(rst);
            db.close();
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }
        finally
        {
            return cusList;
        }
    }
    public List<Customer> selectbyuid(String uid)
    {
        DBUtil db=null;
        List<Customer> cusList=null;
        cusList=new LinkedList<Customer>();
        try
        {
            String sql="select * from customer where cus_uid ="+uid;
            db=new DBUtil();
            if(!db.openConnection()) {
                System.out.print("fail to connect database");
                return null;
            }
            ResultSet rst=db.execQuery(sql);
            if(rst != null)
            {
                while(rst.next())
                {
                    Customer cus=new Customer();
                    cus.setCus_id(rst.getInt("cus_id"));
                    cus.setCus_uid(rst.getString("cus_uid"));
                    cus.setCus_pwd(rst.getString("cus_pwd"));
                    cusList.add(cus);
                }
            }
            db.close(rst);
            db.close();
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }
        finally
        {
            return cusList;
        }
    }
}
    


