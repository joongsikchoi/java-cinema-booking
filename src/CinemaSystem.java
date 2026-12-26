import java.util.ArrayList;
import java.util.Scanner;
import java.io.FileWriter;   // 파일 저장을 위해 필요
import java.io.IOException;  // 예외 처리를 위해 필요

public class CinemaSystem {
    // 전역 변수로 데이터 관리
    private static ArrayList<Movie> movieList = new ArrayList<>();
    private static ArrayList<Reservation> reservationList = new ArrayList<>(); // 예매 내역 저장
    private static Scanner scanner = new Scanner(System.in);
    private static String lastDiscountName = ""; // 마지막 적용된 할인 이름

    public static void main(String[] args) {
        //데이터 세팅
        initializeData();

        System.out.println("=================================");
        System.out.println("   🎬 가천 영화관 예매 시스템   ");
        System.out.println("=================================");

        //무한 루프로 메뉴 반복
        boolean isRunning = true;
        while (isRunning) {
            System.out.println("\n[메인 메뉴]");
            System.out.println("1. 영화 목록 조회 (예매하기)");
            System.out.println("2. 예매 내역 확인");
            System.out.println("3. 프로그램 종료");
            System.out.print("메뉴를 선택하세요: ");

            try {
                String input = scanner.nextLine();
                if(input.isEmpty()) continue; // 엔터만 쳤을 때 방지

                int choice = Integer.parseInt(input);

                switch (choice) {
                    case 1:
                        showMovieList();
                        break;
                    case 2:
                        checkReservation();
                        break;
                    case 3:
                        System.out.println("프로그램을 종료합니다.");
                        isRunning = false;
                        break;
                    default:
                        System.out.println("⚠️ 잘못된 입력입니다.");
                }
            } catch (NumberFormatException e) {
                System.out.println("⚠️ 숫자를 입력해주세요.");
            }
        }
    } // main 끝

    // 초기 데이터 설정
    private static void initializeData() {
        movieList.add(new Movie("아바타: 불과 재", 15000, 6, 8));
        movieList.add(new Movie("좀비딸", 12000, 4, 5));
        movieList.add(new Movie("주토피아2", 14000, 4, 5));
        movieList.add(new Movie("윗집 사람들", 13000, 4, 5));
        movieList.add(new Movie("엘리멘탈", 11000, 4, 5));
        movieList.add(new Movie("룩백", 14000, 4, 5));
    }

    // 영화 목록 및 예매 기능
    private static void showMovieList() {
        System.out.println("\n--- [영화 예매 하기] ---");

        for (int i = 0; i < movieList.size(); i++) {
            System.out.printf("%d. %s (%d원)\n", (i + 1), movieList.get(i).getTitle(), movieList.get(i).getPrice());
        }
        System.out.println("0. 뒤로 가기");
        System.out.print(">> 예매할 영화 번호를 선택하세요: ");

        try {
            int movieIdx = Integer.parseInt(scanner.nextLine()) - 1;

            if (movieIdx == -1) return;

            if (movieIdx < 0 || movieIdx >= movieList.size()) {
                System.out.println(">> 잘못된 번호입니다.");
                return;
            }

            Movie selectedMovie = movieList.get(movieIdx);

            while (true) {
                System.out.println("\n>> [" + selectedMovie.getTitle() + "] 좌석을 선택해주세요.");
                selectedMovie.printSeatMap();

                System.out.print(">> 행 입력 (A, B, C, D): ");
                String rowInput = scanner.nextLine().toUpperCase();

                System.out.print(">> 열 입력 (1, 2, 3, 4, 5): ");
                String colStr = scanner.nextLine();
                int colInput = Integer.parseInt(colStr);

                int rowIdx = rowInput.charAt(0) - 'A';
                int colIdx = colInput - 1;

                if (selectedMovie.reserveSeat(rowIdx, colIdx)) {
                    // 할인 적용
                    int originalPrice = selectedMovie.getPrice();
                    int finalPrice = applyDiscount(originalPrice);

                    // 예매 객체 생성
                    String seatName = rowInput + "-" + colInput;
                    Reservation newTicket = new Reservation(
                            selectedMovie.getTitle(),
                            seatName,
                            originalPrice,
                            finalPrice,
                            lastDiscountName
                    );

                    // 리스트에 저장
                    reservationList.add(newTicket);

                    // 파일로 출력
                    saveTicketToFile(newTicket);

                    System.out.println("\n=========================");
                    System.out.println("🎉 예매가 완료되었습니다!");
                    System.out.printf("최종 결제 금액: %d원 (%s)\n", finalPrice, lastDiscountName);
                    System.out.println("   (티켓 파일이 생성되었습니다)");
                    System.out.println("=========================");

                    break;
                }
            }

        } catch (Exception e) {
            System.out.println(">> 입력 오류가 발생했습니다. 다시 시도해주세요.");
        }
    }

    // 예매 내역 확인
    private static void checkReservation() {
        System.out.println("\n--- [나의 예매 내역] ---");

        if (reservationList.isEmpty()) {
            System.out.println(">> 현재 예매된 내역이 없습니다.");
            return;
        }

        for (Reservation ticket : reservationList) {
            System.out.println(ticket.toString());
        }
    }

    // 통신사 할인 적용
    private static int applyDiscount(int originPrice) {
        System.out.println("\n--- [🕵️ 할인 혜택 선택] ---");
        System.out.println("1. SKT 멤버십 (10% 할인)");
        System.out.println("2. KT 멤버십 (10% 할인)");
        System.out.println("3. LG U+ 멤버십 (10% 할인)");
        System.out.println("4. 없음 (정가 결제)");
        System.out.print(">> 통신사를 선택해주세요: ");

        try {
            int type = Integer.parseInt(scanner.nextLine());
            int discountAmount = 0;

            switch (type) {
                case 1:
                    discountAmount = (int)(originPrice * 0.1);
                    System.out.println(">> SKT 멤버십 적용! (" + discountAmount + "원 할인)");
                    lastDiscountName = "SKT 10% 할인";
                    break;
                case 2:
                    discountAmount = (int)(originPrice * 0.1);
                    System.out.println(">> KT 멤버십 적용! (" + discountAmount + "원 할인)");
                    lastDiscountName = "KT 10% 할인";
                    break;
                case 3:
                    discountAmount = (int)(originPrice * 0.1);
                    System.out.println(">> LG U+ 멤버십 적용! (" + discountAmount + "원 할인)");
                    lastDiscountName = "LG U+ 10% 할인";
                    break;
                case 4:
                    System.out.println(">> 할인을 적용하지 않습니다.");
                    lastDiscountName = "없음";
                    break;
                default:
                    System.out.println(">> 잘못된 선택입니다. 할인 없이 진행합니다.");
                    lastDiscountName = "없음";
            }
            return originPrice - discountAmount;

        } catch (Exception e) {
            System.out.println(">> 입력 오류. 할인 없이 진행합니다.");
            lastDiscountName = "없음";
            return originPrice;
        }
    }

    // 지류 예매권 출력 .txt
    private static void saveTicketToFile(Reservation ticket) {
        String fileName = "Ticket_" + ticket.getTicketNumber() + ".txt";

        try {
            FileWriter writer = new FileWriter(fileName);
            writer.write(ticket.toString());
            writer.close();

            System.out.println("🖨️ [시스템] 티켓이 파일로 출력되었습니다: " + fileName);

        } catch (IOException e) {
            System.out.println("⚠️ 파일 저장 중 오류가 발생했습니다.");
        }
    }

}