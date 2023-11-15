package xupt.se.qinling.controller;



import xupt.se.qinling.dao.CustomerDAO;
import xupt.se.qinling.model.Customer;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;
import java.util.Objects;


@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        doPost(req,resp);
    }
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String uid = req.getParameter("uid");
        String pwd = req.getParameter("pwd");
        if(Objects.equals(uid, "root") & Objects.equals(pwd, "root")){
            resp.sendRedirect("app/user/index.html");
        }
        PrintWriter out = resp.getWriter();
        List<Customer> cus_List=new CustomerDAO().selectbyuid(uid);
        for(Customer cus : cus_List)
        {
             if(Objects.equals(cus.getCus_pwd(), pwd)){
                resp.sendRedirect("app/customer/html/index.html");
            }else
                out.write("登录失败~请重新输入");
        }
    }
}
