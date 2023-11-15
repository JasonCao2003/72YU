package xupt.se.qinling.controller;


import xupt.se.qinling.dao.CustomerDAO;
import xupt.se.qinling.model.Customer;
import xupt.se.qinling.service.CustomerSrv;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;
import java.util.Objects;

@WebServlet("/RegisterServlet")
public class RegisterServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        //得到登录注册界面用户输入
        Customer cc =null;
        String uId = req.getParameter("cus_uid");
        String password = req.getParameter("cus_pwd");
        String passwordConfirm = req.getParameter("cus_pwd_confirm");
        resp.setContentType("text/html;utf-8");
        PrintWriter out = resp.getWriter();
        List<Customer> cus_List=new CustomerDAO().selectbyuid(uId);
        for(Customer cus : cus_List)
        {
            if(Objects.equals(cus.getCus_uid(), uId)){
                out.write("此账号已存在");
                return;
            }
        }
        if(!password.equals(passwordConfirm)){
            out.write("两次输入的密码不一致");
        }else{
            cc = new Customer(0,uId,password);
            if((new CustomerSrv().add(cc)) !=0){
                out.write("注册成功");
                resp.sendRedirect("admin/login/index.html");
            }else{
                out.write("注册失败");
            }
        }
        out.close();
    }
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        doPost(req, resp);
    }
}
