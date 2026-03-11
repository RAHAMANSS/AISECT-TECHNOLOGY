package miniprojects;

public class College {
    static void Name() {//static method
        System.out.println("welcome to Java college");
        System.out.println("Available Branches :");
        System.out.println("1.cse" + "/n" + "2.Ai" + "\n" + "3.B.tech");
    }

    void Student_details(String name, String branch, double reg_no, double mobile_number) {
        System.out.println("-----Student details-----");
        System.out.println("name:" + name + "\n" + "branch:" + "\n" + "reg_no:" + reg_no + "\n" + "mobile_number:" + mobile_number);
    }

    public void staff_details(String name, double mobile_number, String subject, String position) {
        System.out.println("-----Staff details-----");
        System.out.println("Name:" + name + "\n" + "mobile_number:" + mobile_number + "\n" + "subject:" + subject + "\n" + "positon:" + position);
    }
    public static void main(String[] args){
        College.Name();//call the static method without creating object
        College obj=new College();
        obj.Student_details("Rahamna","cse",040,38392);
        obj.Student_details("Dinesh","AI",041,38392);
        obj.Student_details("Deepak","B.tech",042,38395);
        obj.Student_details("Dhanush","cse",044,38396);

        obj.staff_details("pavithra",45688,"Ai","assistant professor");
        obj.staff_details("fouzia",45677,"cyber security","assistant professor");
        obj.staff_details("srinivasan",45666,"cse","Hod");
    }
}
