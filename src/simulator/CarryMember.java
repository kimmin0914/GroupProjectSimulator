package simulator;

public class CarryMember extends TeamMember {

    public CarryMember(String name) {
        super(name, "버스기사");
    }

    @Override
    public int doTask() {
        // 15 ~ 35 사이의 랜덤 진행도
        int progress = (int)(Math.random() * 21) + 15;

        if (progress >= 25) {
            System.out.println("[" + getName() + " / " + role + "] : \"제가 밤새서 PPT 템플릿 다 깎아왔습니다!\" (+진행도 " + progress + ")");
        } else {
            System.out.println("[" + getName() + " / " + role + "] : \"앗... 제가 오늘 컨디션이 좀 안 좋아서 많이 못 했네요...\" (+진행도 " + progress + ")");
        }
        return progress;
    }
}