package xupt.se.qinling.idao;

import java.util.List;
import xupt.se.qinling.model.Resource;

public interface IResourceDAO {
    public int insert(Resource cus);

    public int update(Resource cus);

    public int delete(int ID);

    public List<Resource> select(String name);

}
