public class Movie {
    private String title;
    private int price;
    private Seat[][] seats; // 핵심: 2차원 배열로 좌석 관리

    // 생성자
    public Movie(String title, int price, int rows, int cols) {
        this.title = title;
        this.price = price;
        this.seats = new Seat[rows][cols]; // 2차원 배열 생성

        // 좌석 초기화
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                char rowChar = (char) ('A' + i); // 0->A, 1->B...
                seats[i][j] = new Seat(String.valueOf(rowChar), j + 1);
            }
        }
    }

    public String getTitle() {
        return title;
    }

    public int getPrice() {
        return price;
    }

    public Seat[][] getSeats() {
        return seats;
    }


    //현재 좌석 상태 출력하는 메서드
    public void printSeatMap() {
        System.out.println("\n------- [ SCREEN ] -------");
        System.out.print("   ");
        // 열 번호 출력 (1 2 3 4 5)
        for (int j = 0; j < seats[0].length; j++) {
            System.out.printf("[%d] ", j + 1);
        }
        System.out.println();

        // 좌석 출력
        for (int i = 0; i < seats.length; i++) {
            System.out.print(" " + (char)('A' + i) + " "); // 행 번호 (A, B...)
            for (int j = 0; j < seats[i].length; j++) {
                if (seats[i][j].isBooked()) {
                    System.out.print("[X] "); // 예약된 좌석
                } else {
                    System.out.print("[O] "); // 빈 좌석
                }
            }
            System.out.println(); // 줄바꿈
        }
        System.out.println("--------------------------");
        System.out.println(" [O]: 선택 가능  [X]: 예매 완료");
    }

    //특정 좌석을 예매 처리하는 메서드
    public boolean reserveSeat(int rowIdx, int colIdx) {
        if (rowIdx < 0 || rowIdx >= seats.length || colIdx < 0 || colIdx >= seats[0].length) {
            System.out.println(">> ❌ 존재하지 않는 좌석입니다.");
            return false;
        }

        // 이미 예약되었는지 체크
        if (seats[rowIdx][colIdx].isBooked()) {
            System.out.println(">> ❌ 이미 예매된 좌석입니다.");
            return false;
        }

        // 예약 성공
        seats[rowIdx][colIdx].reserve();
        return true;
    }
}

