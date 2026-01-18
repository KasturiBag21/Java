class Students {
    interface nestedInterface {
        void show();
    }
}
class ImplementNested implements Students.nestedInterface{
    public void show(){
        System.out.println("Nested interface Implemented.");
    }
    public static void main(String[]args){
        Students.nestedInterface obj=new ImplementNested();
        obj.show();

    }
}
