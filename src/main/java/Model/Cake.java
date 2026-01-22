package Model;

import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class Cake {
    private int id;
    private String name;
    private int qty;
    private String shop_name;
    private LocalDate date;
    private String stage;

    public Cake(String name, int qty, String shop_name, LocalDate date, String stage) {
        this.name = name;
        this.qty = qty;
        this.shop_name = shop_name;
        this.date = date;
        this.stage = stage;
    }
}
