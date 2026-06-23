package simulator;

public class TeamMember {
    private String name;
    protected String role;

    public TeamMember(String name, String role) {
        this.name = name;
        this.role = role;
    }

    public String getName() {
        return name;
    }

    public int doTask() {
        System.out.println(name + "님이 평범하게 과제를 수행합니다.");
        return 10;
    }
}