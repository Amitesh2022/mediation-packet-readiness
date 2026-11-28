package demo.desk;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import java.time.LocalDate;
@SpringBootApplication
public class DeskApplication {
 public static void main(String[] args) { SpringApplication.run(DeskApplication.class,args); }
 @Bean CommandLineRunner seed(DeskRepository repo) {
  return args -> { if (repo.all().isEmpty()) {
  repo.insert("1",new DeskRecord.Input("Missing parcel response","Intake team","Delivery","Preparing","PACKET-17",LocalDate.now().plusDays(2),"Check that the reply mentions both the original and replacement parcel.",3));
  repo.insert("2",new DeskRecord.Input("Repeated repair delay","Repair liaison","Repair","Reviewing","PACKET-18",LocalDate.now().plusDays(6),"Add a timeline of requests and repair dates without names.",5));
  repo.insert("3",new DeskRecord.Input("Overlapping subscription charge","Billing review","Billing","Ready","PACKET-19",LocalDate.now().plusDays(10),"Reviewed the invoice and the merchant’s response, then recorded the referral basis.",4));
  repo.insert("4",new DeskRecord.Input("Delivery address mismatch","Intake team","Delivery","Preparing","PACKET-21",LocalDate.now().plusDays(14),"Compare the requested redelivery date with the response.",5));
  repo.insert("5",new DeskRecord.Input("Replacement service follow-up","Repair liaison","Repair","Reviewing","PACKET-22",LocalDate.now().plusDays(18),"Obtain a copy of the earlier written resolution request.",2));
  repo.insert("6",new DeskRecord.Input("Duplicate invoice dispute","Billing review","Billing","Ready","PACKET-23",LocalDate.now().plusDays(22),"Recorded the two charges and the outcome of the earlier resolution request.",6));
  }};
 }
}
