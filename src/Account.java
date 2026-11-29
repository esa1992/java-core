public class
Account {

    int accDt;
    int accKt;
    int flag;

    Account (int accDt, int accKt, int flag){
        this.accKt = accKt;
        this.accDt = accDt;
        this.flag = flag;
    }

    void printAccounts () {
        System.out.println(accDt + " | " + accKt + " | " + flag);
    }
}
