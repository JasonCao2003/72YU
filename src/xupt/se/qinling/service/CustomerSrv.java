package xupt.se.qinling.service;

import java.util.List;

import xupt.se.qinling.idao.DAOFactory;
import xupt.se.qinling.idao.iCustomerDAO;
import xupt.se.qinling.model.Customer;

public class CustomerSrv {
	private iCustomerDAO cusDAO=DAOFactory.creatCustomerDAO();
	
	public int add(Customer cus){
		return cusDAO.insert(cus); 		
	}
	
	public int modify(Customer cus){
		return cusDAO.update(cus); 		
	}
	
	public int delete(int ID){
		return cusDAO.delete(ID); 		
	}
	
	public List<Customer> Fetch(int id){
		return cusDAO.select(id);
	}
	
	public List<Customer> FetchAll(){
		return cusDAO.select(-1);
	}

}
