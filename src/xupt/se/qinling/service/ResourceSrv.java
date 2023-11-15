package xupt.se.qinling.service;

import java.util.List;

import xupt.se.qinling.idao.DAOFactory;
import xupt.se.qinling.idao.IResourceDAO;
import xupt.se.qinling.model.Resource;

public class ResourceSrv{
    private IResourceDAO resDAO=DAOFactory.creatResourceDAO();

    public int add(Resource res){
        return resDAO.insert(res);
    }

    public int modify(Resource res){
        return resDAO.update(res);
    }

    public int delete(int ID){
        return resDAO.delete(ID);
    }

    public List<Resource> Fetch(String name){
        return resDAO.select(name);
    }

    public List<Resource> FetchAll(){
        return resDAO.select("");
    }

}

