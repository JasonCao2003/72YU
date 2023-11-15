package xupt.se.qinling.idao;

import xupt.se.qinling.dao.CustomerDAO;
import xupt.se.qinling.dao.ResourceDAO;
public class DAOFactory
{

    private static iCustomerDAO cusDao;
    private static IResourceDAO resDao;

    public static synchronized iCustomerDAO creatCustomerDAO()
    {
        if(null == cusDao)
            cusDao=new CustomerDAO();
        return cusDao;
    }

    public static synchronized IResourceDAO creatResourceDAO()
    {
        if(null == resDao)
            resDao=new ResourceDAO();
        return resDao;
    }
}
