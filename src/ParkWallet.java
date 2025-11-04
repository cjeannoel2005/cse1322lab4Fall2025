public class ParkWallet {
    private int tickets;
    static private boolean holiday ;

    public ParkWallet(int tickets, boolean holiday){
        this.tickets = tickets;
        this.holiday = holiday;

    }
    public ParkWallet(){
        tickets = 0 ;
        holiday = false ;
    }
    public ParkWallet(int tickets){

    }
    public  ParkWallet(boolean holiday){
        holiday = false ;
    }
    // the getters for tickets

    public int getTickets(int tickets){
        return tickets;
    }
    public int getTickets(){
        return tickets;
    }

    // the getters for holiday
    public static boolean getHoliday(){
        return holiday;
    }

    // the setters for tickets and holiday
    public void setTickets(int newTickets){
        if(newTickets == tickets){
        this.tickets = newTickets;}
        else{
            System.out.println("the number cannot be negative");
        }
    }

    public void setHoliday(boolean newHoliday){
        boolean newHoliday = false ;
        if(newHoliday == 'true') {
           System.out.println(" ") ;
        }
    }
}
