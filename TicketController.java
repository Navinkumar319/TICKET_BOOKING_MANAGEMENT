class TicketController{

    private Ticket[] tickets;
    private int count;

    TicketController(int size){
        tickets=new Ticket[size];
        count=0;
    }

    void addTicket(int id,String movieName){
        tickets[count++]=new Ticket(id,movieName);
    }

    Ticket[] getTickets(){return tickets;}
    int getCount(){return count;}

    Ticket findTicket(String movie){
        for(int i=0;i<count;i++){
            if(tickets[i].getMovieName().equalsIgnoreCase(movie)){
                return tickets[i];
            }
        }
        return null;
    }

    String bookTicket(String movie){
        Ticket t=findTicket(movie);
        if(t==null)return "Movie Not Found";
        if(!t.isBooked()){
            t.setBooked(true);
            return "Ticket Booked Successfully!";
        }
        return "Ticket Already Booked";
    }

    String cancelTicket(String movie){
        Ticket t=findTicket(movie);
        if(t==null)return "Movie Not Found";
        if(t.isBooked()){
            t.setBooked(false);
            return "Ticket Cancelled Successfully!";
        }
        return "Ticket Not Booked";
    }
}