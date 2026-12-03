package main.java.university;

public class Account {

    int accDt;
    int accKt;
    int flag;

    Account (int accDt){
        this.accDt = accDt;
    }

    void printAccounts () {
        System.out.println(accDt + " | " + accKt + " | " + flag);
    }
}
