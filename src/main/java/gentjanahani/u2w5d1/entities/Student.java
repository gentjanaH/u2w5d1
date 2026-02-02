package gentjanahani.u2w5d1.entities;

public abstract class Student {
    private String name;
    private String surname;

    public Student(String name, String surname) {
        this.name = name;
        this.surname = surname;
    }

    public abstract void answerQuestions();

    public String getName() {
        return name;
    }



    public String getSurname() {
        return surname;
    }

}
