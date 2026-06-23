package simulator;

public class GhostMember extends TeamMember {

    public GhostMember(String name) {
        super(name, "읽씹러");
    }

    @Override
    public int doTask() {
        // 50% 확률로 -10, 50% 확률로 -20 (진행도 하락 표시 추가)
        int chance = (int)(Math.random() * 2);

        if (chance == 0) {
            System.out.println("[" + getName() + " / " + role + "] : (여전히 1이 사라지지 않습니다. 조장이 대신 수습하느라 시간이 날아갑니다.) (진행도 -10)");
            return -10;
        } else {
            System.out.println("[" + getName() + " / " + role + "] : (단톡방을 나갔습니다! 자료가 다 날아갔습니다!) (진행도 -20)");
            return -20;
        }
    }
}