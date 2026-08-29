package model;

import java.util.ArrayList;
import java.util.List;

public class role_change_requests {
    public final String id ;
    public final String requester_id ;
    public final String target_id;
    public final String new_role;
    public status curStatus ;
    public List<String> voteId =new ArrayList<>();
    public  List<result> result = new ArrayList<>();

    public role_change_requests(String id, String requester_id, String target_id, String new_role, status status){
        this.id = id;
        this.requester_id = requester_id;
        this.target_id = target_id;
        this.new_role = new_role;
        this.curStatus = status.PENDING;
    }

    public String getId() {
        return id;
    }

    public String getRequester_id() {
        return requester_id;
    }

    public String getTarget_id() {
        return target_id;
    }

    public String getNew_role() {
        return new_role;
    }

    public status getStatus() {
        return curStatus;
    }
    public void set_Status(status status){
        this.curStatus = status;
    }
    public int getTotalVotes() {
        return voteId.size();
    }
    
    public void countVote(String voteid, result voteresult){
        voteId.add(voteid);
        result.add(voteresult);
        int approve = 0;
        int reject = 0;
        for(int i =0; i<result.size();i++){
            if(result.get(i) == voteresult.APPROVE){
                approve++;
            } else if(result.get(i)== voteresult.REJECT){
                reject++;
            }
        }
        if (approve >=2){
            this.curStatus = status.APPROVED;
        } else if (reject >= 2){
            this.curStatus = status.REJECTED;
        }
    }
}
