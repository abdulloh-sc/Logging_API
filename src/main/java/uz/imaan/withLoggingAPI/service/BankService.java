package uz.imaan.withLoggingAPI.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import uz.imaan.withLoggingAPI.entity.BankAccount;

public class BankService {

    private static final Logger log = LoggerFactory.getLogger(BankService.class);

    public void deposit(BankAccount account, double amount){
        log.trace("deposit() chaqirildi : accountId={}, amount={}", account.getId(),amount);
        if (amount <= 0){
            log.warn("notogri miqdor kirtildi : amount={}, accountId={}",amount,account.getId());
            return;
        }
        double oldBalance = account.getBalance();
        account.setBalance(oldBalance + amount);

//        account.setBalance(account.getBalance() + amount);
//        System.out.println("depozit qoshildi yangi balns : " + account.getBalance());

        log.debug("Balans yangilandi : {} -> {}", oldBalance,account.getBalance());
        log.info("depozit muvaffaqiyatli : accountId={}, amount={}, yangi balans={}",
                account.getId(),amount,account.getBalance());
    }

    public void withdraw(BankAccount account, double amount){
        log.trace("withdraw() chaqirildi : accountId={}, amount={}", account.getId(),amount);

        if (amount <= 0){
            log.warn("notogri miqdor : amount={}",amount);
            return;
        }

        if (account.getBalance() < amount){
            log.warn("balans yetarli emas : balans={}, requested={}, account={}",account.getBalance(),amount,account.getId());
            return;
        }

        double oldBalance = account.getBalance();
        account.setBalance(oldBalance - amount);

        log.debug("balans yangilandi : {} -> {}",oldBalance,account.getBalance());
        log.info("yechib olish bajarildi : accountId={}, amount={}, qolgan balans={}",
                account.getId(),amount,account.getBalance());
    }

    public void transfer(BankAccount from, BankAccount to, double amount){
        log.info("otkazma boshlandi : from={}, to={}, amount={}",from.getId(), to.getId(),amount);

        try{
        if (from.getBalance() < amount){
            throw new IllegalStateException("balans yetarli emas: " + from.getBalance());
        }
            withdraw(from,amount);
            deposit(to,amount);
            log.info("O'tkazma yakunlandi: from={}, to={}, amount={}",from.getId(), to.getId(),amount);
        } catch (Exception e){
            log.error("o'tkazma xatosi : from={}, to={}, amount={}",from.getId(), to.getId(),amount,e);
        }
    }
}
