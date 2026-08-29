package model;

public class employ {
    public static final int Max_Request = 1;
    public int Cur_Request = 0;

    public final String id ;
    public final String name ;
    public role role;
    public final boolean active ;

    public employ(String id, String name,role role, boolean active){
        this.id = id;
        this.name = name;
        this.role = role;
        this.active = active;
    }

    public String getid(){
        return id;
    }

    public String getname(){
        return name;
    }
    public role getrole(){
        return role;
    }
    public boolean getactive(){
        return active;
    }

    //เสนอตัวเองไม่ได้
    public boolean canRequest(String targetid){
        if (this.id.equals(targetid)){
            return false;
        }
        return true;
    }
    
    public boolean NumRequest(){
        return this.Cur_Request < Max_Request;
    }
    
    public void countRequest(){
        if(NumRequest()){
            this.Cur_Request++;
        }
    }

    public void decreaseRequest() {
        if (this.Cur_Request > 0) {
            this.Cur_Request--;
        }
    }
    
}
