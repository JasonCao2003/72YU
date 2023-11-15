package xupt.se.qinling.model;

public class Resource {
    private int res_id =0;
    private String res_name="";
    private String res_intro="";
    private String res_image="";

    public Resource() {
    }

    public Resource(int res_id, String res_name, String res_intro, String res_image) {
        this.res_id = res_id;
        this.res_name = res_name;
        this.res_intro = res_intro;
        this.res_image = res_image;
    }

    public int getRes_id() {
        return res_id;
    }

    public void setRes_id(int res_id) {
        this.res_id = res_id;
    }

    public String getRes_name() {
        return res_name;
    }

    public void setRes_name(String res_name) {
        this.res_name = res_name;
    }

    public String getRes_intro() {
        return res_intro;
    }

    public void setRes_intro(String res_intro) {
        this.res_intro = res_intro;
    }

    public String getRes_image() {
        return res_image;
    }

    public void setRes_image(String res_image) {
        this.res_image = res_image;
    }

    @Override
    public String toString() {
        return "Resource{" +
                "res_id=" + res_id +
                ", res_name='" + res_name + '\'' +
                ", res_intro='" + res_intro + '\'' +
                ", res_image='" + res_image + '\'' +
                '}';
    }
}
