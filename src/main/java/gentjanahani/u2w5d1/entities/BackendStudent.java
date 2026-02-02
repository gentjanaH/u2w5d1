package gentjanahani.u2w5d1.entities;

public class BackendStudent extends Student{
    public BackendStudent(String name, String surname){
        super(name, surname);

    }

    @Override
    public void answerQuestions() {
        System.out.println("Ciao sono un backender");
    }

    @Override
    public String toString() {
        return "BackendStudent{}";
    }
}
