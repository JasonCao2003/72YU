package xupt.se.qinling.controller;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import xupt.se.qinling.dao.ResourceDAO;
import xupt.se.qinling.model.Resource;
import xupt.se.qinling.service.ResourceSrv;
import xupt.se.util.DBUtil;
@WebServlet("/ResourceServlet")
public class ResourceServlet extends HttpServlet {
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
        String res_name= request.getParameter("res_name");
        System.out.println(res_name);
        List<Resource> result=null;
        if(!res_name.equals("")) {
            result=new ResourceSrv().Fetch(res_name);
        }
        else{
            result=new ResourceSrv().FetchAll();
        }
        System.out.println(result);
        String jsonStr="";
        try
        {
            JSONArray array=new JSONArray();
            JSONObject json;
            for(Resource c : result)
            {
                json=new JSONObject();
                json.put("res_id",c.getRes_id());
                json.put("res_name",c.getRes_name());
                json.put("res_intro",c.getRes_intro());
                json.put("res_image",c.getRes_image());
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
        Resource res=null;
        int id=0;
        try
        {
            String res_name=request.getParameter("res_name");
            String res_intro=request.getParameter("res_intro");
            String res_image=request.getParameter("res_image");
            res=new Resource(id,res_name,res_intro,res_image);
            response.setContentType("text/html;charset=utf-8");
            PrintWriter out=response.getWriter();
            if(new ResourceSrv().add(res) == 1) {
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
            int id=Integer.valueOf(request.getParameter("res_id"));
            response.setContentType("text/html;charset=utf-8");
            PrintWriter out=response.getWriter();
            out.write(String.valueOf(new ResourceSrv().delete(id)));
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
        Resource res=null;
        int id=0;
        try
        {
            id=Integer.valueOf(request.getParameter("res_id"));
            String res_name=request.getParameter("res_name");
            String res_intro=request.getParameter("res_intro");
            String res_image=request.getParameter("res_image");
            res=new Resource(id,res_name,res_intro,res_image);
            response.setContentType("text/html;charset=utf-8");
            PrintWriter out=response.getWriter();
            if(new ResourceSrv().modify(res) == 1)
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
