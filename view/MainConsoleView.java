package view;

import control.Requestcontrol;
import java.util.ArrayList;
import java.util.Scanner;
import model.employ;
import model.result;
import model.role;
import model.role_change_requests;
import model.status;

public class MainConsoleView {

    static ArrayList<employ> employList = new ArrayList<>();
    static ArrayList<role_change_requests> requestList = new ArrayList<>();
    static employ currentUser = null;
    static Requestcontrol controller = new Requestcontrol();
    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        Data();  
        while (true) {
            if (currentUser == null) {
                System.out.println("User: None");
            } else {
                System.out.println("User: " + currentUser.getname() + " (" + currentUser.getid() + ")");
            }
            System.out.println("1. Members");
            System.out.println("2. Requests");
            System.out.println("3. Create");
            System.out.println("4. Vote");
            System.out.println("5. Cancel");
            System.out.println("6. Exit");
            System.out.print("Select: ");
            String choice = scanner.nextLine();

            switch (choice) {
                case "1": showMembers(); break;
                case "2": showRequests(); break;
                case "3": createReq(); break;
                case "4": voteRequest(); break;
                case "5": cancelReq(); break;
                case "6": return;
            }
        }
    }

    private static void showMembers() {
        for (employ e : employList) {
            System.out.println(e.getid() + " | " + e.getname() + " | " + e.getrole() + " | " + e.getactive());
        }
    }

    private static void showRequests() {
        for (role_change_requests r : requestList) {
            System.out.println(r.getId() + " | " + r.getRequester_id() + " -> " + r.getTarget_id() + " | " + r.getNew_role() + " | " + r.getStatus() + " | Votes: " + r.getTotalVotes());
        }
    }

    private static void createReq() {
        if (currentUser == null) return;
        
        System.out.print("Target ID: ");
        String tId = scanner.nextLine();
        employ target = findEmploy(tId);
        if (target == null) return;

        System.out.print("New Role: ");
        String nRole = scanner.nextLine();

        String err = controller.Request(currentUser, target, nRole);
        if (err != null) {
            System.out.println("Fail: " + err);
        } else {
            String reqId = "C" + String.format("%02d", requestList.size() + 1);
            requestList.add(new role_change_requests(reqId, currentUser.getid(), target.getid(), nRole, status.PENDING));
        }
    }

    private static void voteRequest() {
        if (currentUser == null) return;

        System.out.print("Request ID: ");
        String rId = scanner.nextLine();
        role_change_requests req = findRequest(rId);
        if (req == null) return;

        System.out.print("1=APPROVE, 2=REJECT: ");
        String v = scanner.nextLine();
        result res = v.equals("1") ? result.APPROVE : (v.equals("2") ? result.REJECT : null);
        if (res == null) return;

        String err = controller.vote(currentUser, req, res);
        if (err != null && !err.equals("status_changed")) {
            System.out.println("Fail: " + err);
        } else {
            if (err != null && err.equals("status_changef")) {
                employ target = findEmploy(req.getTarget_id());
                if (target != null) target.decreaseRequest();
            }
            System.out.println("Success");
        }
    }

    private static void cancelReq() {
        if (currentUser == null) return;

        System.out.print("Requst ID: ");
        String rId = scanner.nextLine();
        role_change_requests req = findRequest(rId);
        if (req == null) return;
        String err = controller.cancel(currentUser, req);
        if (err != null) {
            System.out.println("Fail: " + err);
        } else {
            employ target = findEmploy(req.getTarget_id());
            if (target != null) target.decreaseRequest();
        }
    }
    private static role_change_requests findRequest(String id) {
        for (role_change_requests r : requestList) {
            if (r.getId().equals(id)) return r;
        }
        return null;}
    private static employ findEmploy(String id) {
        for (employ e : employList) {
            if (e.getid().equals(id)) return e;
        }
        return null;
    }


    private static void Data() {
        employ m1 = new employ("M01", "คุยกันได้", role.PRODUCER, true);
        employ m2 = new employ("M02", "ใบเสร็จอยู่ไหน", role.FINANCE, true);
        employ m3 = new employ("M03", "ตัดคลิปก่อน", role.EDITOR, true);
        employ m4 = new employ("M04", "เพื่อนกันตลอดไป", role.CREATOR, true);
        employ m5 = new employ("M05", "อ่านแชตย้อนหลัง", role.CREATOR, true);
        role_change_requests c1 = new role_change_requests("C01", "M01", "M02", "EDITOR", status.PENDING);
        role_change_requests c2 = new role_change_requests("C02", "M02", "M03", "CREATOR", status.PENDING);
        role_change_requests c3 = new role_change_requests("C03", "M03", "M04", "EDITOR", status.PENDING);
        role_change_requests c4 = new role_change_requests("C04", "M04", "M05", "PRODUCER", status.PENDING);
        
        employList.add(m1);
        employList.add(m2);
        employList.add(m3);
        employList.add(m4);
        employList.add(m5);

        
        requestList.add(c1);
        requestList.add(c2);
        requestList.add(c3);
        requestList.add(c4);

        m2.countRequest();
        m3.countRequest();
        m4.countRequest();
        m5.countRequest();
        c1.countVote("M03", result.APPROVE);
        c2.countVote("M04", result.REJECT);
        c4.countVote("M01", result.APPROVE);
    }
}