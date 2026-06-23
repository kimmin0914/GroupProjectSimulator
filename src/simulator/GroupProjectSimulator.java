package simulator;

import java.util.Scanner;

public class GroupProjectSimulator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("=======================================");
        System.out.println(" ☠️ 절망의 K-조별과제 생존 시뮬레이터 ☠️");
        System.out.println("=======================================");

        TeamMember[] team = new TeamMember[3];
        team[0] = new CarryMember("김조장");
        team[1] = new FreeRider("이핑계");
        team[2] = new GhostMember("박잠수");

        int totalProgress = 0;
        int turn = 1;
        int maxTurn = 6; // 총 5일 진행
        int leaderHp = 100; // 조장의 체력 (멘탈)

        while (totalProgress < 100 && turn < maxTurn) {
            System.out.println("\n[ 마감 D-" + (maxTurn - turn) + "일 ] 현재 조장 체력: " + leaderHp + " / 진행도: " + totalProgress + "%");
            System.out.println("1. 팀원 믿고 과제 맡기기 (다형성)");
            System.out.println("2. 혼자 밤새서 멱살 캐리 (체력 -30, 진행도 25~40 상승)");
            System.out.println("3. 교수님께 무임승차자 찌르기 (도박 - 하이리스크 하이리턴)");
            System.out.print(">> 선택(1~3): ");
            int choice = sc.nextInt();

            if (choice == 1) {
                System.out.println("\n--- 팀원들의 반응 ---");
                for (int i = 0; i < team.length; i++) {
                    int taskResult = team[i].doTask();
                    totalProgress += taskResult;

                    // 팀원이 트롤링(진행도 0 이하)을 하면 조장 체력 감소
                    if (taskResult <= 0 && i != 0) {
                        int damage = (taskResult == 0) ? 10 : Math.abs(taskResult);
                        leaderHp -= damage;
                        System.out.println("   -> [!] 홧병이 납니다... (조장 체력 -" + damage + ")");
                    }
                }
            } else if (choice == 2) {
                System.out.println("\n[김조장 / 버스기사] : \"너희들 다 이름 뺀다. 내가 밤새서 다 한다!\"");
                leaderHp -= 30;
                int burst = (int)(Math.random() * 16) + 25;
                totalProgress += burst;
                System.out.println("=> 코피를 흘리며 진행도를 " + burst + "% 올렸습니다.");

            } else if (choice == 3) {
                System.out.println("\n[ 교수님 연구실 문을 두드립니다... ]");
                int gamble = (int)(Math.random() * 2);

                if (gamble == 0) {
                    System.out.println("👨‍🏫 교수님 : \"허허, 그런 사정이 있었군. 고생이 많아. 제출 기한을 이틀(2일) 더 연장해주지!\"");
                    maxTurn += 2; // 오늘 턴 소모분 포함 실질적 1일 이득
                    leaderHp += 30; // 멘탈 회복
                    System.out.println("=> [✨잭팟!] 실질적 기한이 하루 늘어나고, 위로를 받아 체력이 30 회복되었습니다!");
                } else {
                    System.out.println("👨‍🏫 교수님 : \"팀원을 이끄는 것도 조장의 역량입니다. 알아서 해결하세요.\"");
                    System.out.println("=> 조장의 멘탈이 바사삭 부서졌습니다. (체력 -20)");
                    leaderHp -= 20;
                }
            } else {
                System.out.println("잘못된 번호입니다. 멍때리다가 하루가 지났습니다.");
            }

            // 체력 상한선 100 고정
            if (leaderHp > 100) leaderHp = 100;

            // 조장 과로사 체크
            if (leaderHp <= 0) {
                System.out.println("\n🚨 [응급실] 조장님이 과로와 홧병으로 쓰러졌습니다!");
                break;
            }

            if (totalProgress < 0) totalProgress = 0;
            turn++;
        }

        System.out.println("\n=======================================");
        System.out.println("📊 [최종 결과] 과제 완성도: " + totalProgress + "% / 조장 남은 체력: " + Math.max(leaderHp, 0));
        System.out.println("---------------------------------------");

        if (totalProgress >= 100 && leaderHp > 0) {
            System.out.println("🎉 기적적으로 마감 전에 과제를 제출했습니다! (A+ 획득)");
        } else if (leaderHp <= 0) {
            System.out.println("💀 조장의 응급실 입원으로 과제를 미제출했습니다... (F학점)");
        } else {
            System.out.println("💀 기한 내에 100%를 완성하지 못했습니다... 조원 전체 (F학점)");
        }
        System.out.println("=======================================");

        sc.close();
    }
}