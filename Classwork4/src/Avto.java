public class Avto {
    protected String marka;
    protected String number;
    protected String vin;
    protected int year;
    protected double vol;
    protected int price;
    protected int km;
    Avto(String marka, String number, String vin, int year, double vol, int price, int km)
    {
        this.marka=marka;
        this.number=number;
        this.vin=vin;
        this.year=year;
        this.vol=vol;
        this.price = price;
        this.km=km;
    }
    public String toString(){
        return "Марка:"+marka+"\n Номер"+number+"\n Вин"+vin+"\n Год"+year+"\n Объем"+vol+"\n Цена"+price+"\n Пробег"+km;
    }
    String getMarka(){return marka;}
}

