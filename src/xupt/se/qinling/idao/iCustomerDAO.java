package xupt.se.qinling.idao;

import java.util.List;

import xupt.se.qinling.model.Customer;

public interface iCustomerDAO {
	public int insert(Customer cus);

    public int update(Customer cus);

    public int delete(int ID);

    public List<Customer> select(int id);

}
