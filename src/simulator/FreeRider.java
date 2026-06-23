package simulator;

public class FreeRider extends TeamMember {

    public FreeRider(String name) {
        super(name, "핑계장인");
    }

    @Override
    public int doTask() {
        // 60% 확률로 핑계 (진행도 0), 40% 확률로 미세한 도움 (진행도 10)
        int chance = (int)(Math.random() * 10) + 1;

        if (chance <= 6) {
            System.out.println("[" + getName() + " / " + role + "] : \"조장님 ㅠㅠ 저희 강아지가 아파서 병원 가느라...\" (진행도 0)");
            return 0;
        } else {
            System.out.println("[" + getName() + " / " + role + "] : \"저 자료조사 해왔어요! (나무위키를 그대로 긁어오며)\" (+진행도 10)");
            return 10;
        }
    }
}