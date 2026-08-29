package control;

import model.employ;
import model.result;
import model.role_change_requests;
import model.status;

public class Requestcontrol {
    public String Request(employ requester, employ target, String new_role) {
        if(!requester.canRequest(target.getid())){
            return "error";
        }

        target.countRequest();
        return null;
    }

    public String vote(employ voter, role_change_requests requests, result results){

        requests.countVote(voter.getid(), results);
        return null;
    }
    public String cancel(employ cancle, role_change_requests request) {
    if (!cancle.getid().equals(request.getRequester_id())) {
        return "error_not_owner";
    }
    if (request.getStatus() != status.PENDING) {
        return "error_status";
    }

    request.set_Status(status.CANCLE);
    return null;
} 
}

