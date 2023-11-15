package xupt.se.qinling.dao;

import xupt.se.qinling.idao.IResourceDAO;
import xupt.se.qinling.model.Resource;
import xupt.se.util.DBUtil;

import java.sql.ResultSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Objects;

public class ResourceDAO extends BasicDAO<Resource> implements IResourceDAO {


    @Override
    public int insert(Resource res)
    {
        int result=0;
        try
        {
            String sql="insert into resource(res_name,res_intro,res_image)" + " values('"+ res.getRes_name() + "', '" + res.getRes_intro() + "', '" + res.getRes_image() +  " ')";
            DBUtil db=new DBUtil();
            db.openConnection();
            ResultSet rst=db.getInsertObjectIDs(sql);
            if(rst != null && rst.first())
            {
                res.setRes_id(rst.getInt(1));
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

    @Override
    public int update(Resource res)
    {
        int result=0;
        try
        {
            String sql="update resource set " + " res_name = '" + res.getRes_name() + "' ," + " res_intro = '" + res.getRes_intro() + " res_image = '" + res.getRes_image()+ "'" ;
            sql+=" where res_id = " + res.getRes_id();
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
            String sql="delete from  resource where res_id = " + ID;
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
    public List<Resource> select(String name) {
        DBUtil db=null;
        List<Resource> resList=null;
        resList=new LinkedList<Resource>();
        try
        {
            String sql=null;
            if(Objects.equals(name, "")){
                sql="select * from resource";
            }else {
                sql="select * from resource where res_name  like '%" + name + "%'";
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
                    Resource res=new Resource();
                    res.setRes_id(rst.getInt("res_id"));
                    res.setRes_name(rst.getString("res_name"));
                    res.setRes_intro(rst.getString("res_intro"));
                    res.setRes_image(rst.getString("res_image"));
                    resList.add(res);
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
            return resList;
        }
    }
}



