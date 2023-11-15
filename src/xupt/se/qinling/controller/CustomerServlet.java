package xupt.se.qinling.controller;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import xupt.se.qinling.model.Customer;
import xupt.se.qinling.service.CustomerSrv;
@WebServlet("/CustomerServlet")
public class CustomerServlet extends HttpServlet {
    private static final long serialVersionUID=1L;

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException
    {
        doPost(request, response);
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException
    {
        String type=request.getParameter("type");
        // 根据请求操作类型，执行相应的增、删、该、查
        if(type.equalsIgnoreCase("add"))
            add(request, response);
        else if(type.equalsIgnoreCase("delete"))
            delete(request, response);
        else if(type.equalsIgnoreCase("update"))
            update(request, response);
        else if(type.equalsIgnoreCase("search"))
            search(request, response);
    }


    private void search(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException
    {
        response.setCharacterEncoding("UTF-8");
        PrintWriter out=response.getWriter();
        int cus_id= Integer.parseInt(request.getParameter("cus_id"));
        List<Customer> result=null;
        if(cus_id!=-1) {result=new CustomerSrv().Fetch(cus_id);}
        else{result=new CustomerSrv().FetchAll();}
        String jsonStr="";
        try
        {
            JSONArray array=new JSONArray();
            JSONObject json;
            for(Customer c : result)
            {
                json=new JSONObject();
                json.put("cus_id",c.getCus_id());
                json.put("cus_uid",c.getCus_uid());
                json.put("cus_pwd",c.getCus_pwd());
                array.put(json);
            }
            jsonStr=array.toString();
        }
        catch(JSONException e)
        {
            e.printStackTrace();
        }
        finally
        {
            out.println(jsonStr);
            out.flush();
            out.close();
        }
    }

    private void add(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException
    {
        Customer cus=null;
        int id=0;
        try
        {
            String uid=request.getParameter("cus_uid");
            String pwd=request.getParameter("cus_pwd");
            cus=new Customer(id,uid,pwd);
            response.setContentType("text/html;charset=utf-8");
            PrintWriter out=response.getWriter();
            if(new CustomerSrv().add(cus) == 1) {
                out.write("添加成功");
            }
            else {
                out.write("添加失败");
            }
            out.close();
        }
        catch(Exception e)
        {
            e.printStackTrace();
            response.setContentType("text/html;charset=utf-8");
            response.getWriter().write("操作错误，请重试");
        }
    }
    private void delete(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException
    {
        try
        {
            int id=Integer.valueOf(request.getParameter("cus_id"));
            response.setContentType("text/html;charset=utf-8");
            PrintWriter out=response.getWriter();
            out.write("" + new CustomerSrv().delete(id));
            out.close();
        }
        catch(Exception e)
        {
            e.printStackTrace();
            response.setContentType("text/html;charset=utf-8");
            response.getWriter().write("操作错误，请重试");
        }
    }

    private void update(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException
    {
        Customer cus=null;
        int id=0;
        try
        {
            id=Integer.valueOf(request.getParameter("cus_id"));
            String uid=request.getParameter("cus_uid");
            String pwd=request.getParameter("cus_pwd");
            cus=new Customer(id,uid,pwd);
            response.setContentType("text/html;charset=utf-8");
            PrintWriter out=response.getWriter();
            if(new CustomerSrv().modify(cus) == 1)
                out.write("数据修改成功");
            else
                out.write("数据修改失败，请重试");
            out.close();
        }
        catch(Exception e)
        {
            e.printStackTrace();
            response.setContentType("text/html;charset=utf-8");
            response.getWriter().write("操作错误，请重试");
        }
    }
}
