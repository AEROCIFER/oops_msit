class test{
    public String names;
    public int roll, marks;
   
    public void get_data(int r, int m, String s) {

        roll = r;
        marks = m;
        names = s;

    }

    public void show_data(){
        System.out.println("Roll No: "+roll);
        System.out.println("Name: "+names);
        System.err.println("Marks" + marks);
    }

    public static void main(String[] args) {
        test ob1 = new test();
        test ob2 = new test();
        ob1.get_data(2, 89, "Rohan");
        ob1.show_data();
        ob2.get_data(8, 80, "archi");
        ob2.show_data();
    }

}