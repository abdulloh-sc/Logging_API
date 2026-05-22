package uz.imaan.withLoggingAPI;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import uz.imaan.withLoggingAPI.entity.BankAccount;
import uz.imaan.withLoggingAPI.service.BankService;

public class a {
    private static final Logger log = LoggerFactory.getLogger(a.class);
    public static void main(String[] args) {

        log.info("=== Bank app started ===");

        BankService service = new BankService();

       BankAccount ali = new BankAccount("AKK-001","Ali Valiyev",500000);
       BankAccount toshmat = new BankAccount("AKK-002","Toshmat Eshmatov",200000);

       log.debug("hisobot ochildi : {}, {}",ali.getId(),toshmat.getId());

       service.deposit(ali,100000);

       service.withdraw(toshmat,50000);

       service.transfer(ali,toshmat,300000);

       service.transfer(toshmat,ali,999999);

       service.deposit(ali,-50000);

       log.info("=== dastur yakunlandi ===");

    }
}
