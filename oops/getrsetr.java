package oops;

public class getrsetr {
 
    
    public static void main (String args[]){
        Pen p1 = new Pen();
        p1.setColor("Blue");
        System.out.println(p1.getColor());
        p1.setTip(5);
        System.out.println(p1.getTip());
        p1.setColor("Yellow");
        System.out.println(p1.getColor());

            }
        }   

        
        class Pen {
            private String color;
            private int tip;

            String getColor(){
                return this.color; //this means current object
            }
            
            int getTip(){
                return this.tip; //  new tip pass ki hai
            }
            void setColor(String newColor){
                this.color = newColor;
            }

            void setTip(int Tip){  //int Tip ye external variable hai 
               this.tip = Tip;
            }
        }
    

