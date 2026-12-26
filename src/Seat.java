public class Seat {
    private String row; // 좌석 행 (A, B, C...)
    private int number; // 좌석 번호 (1, 2, 3...)
    private boolean isBooked; // 예약 여부 (true면 예약됨)

    // 생성자
    public Seat(String row, int number) {
        this.row = row;
        this.number = number;
        this.isBooked = false; // 기본값은 '빈 좌석'
    }

    // 예약 상태 확인
    public boolean isBooked() {
        return isBooked;
    }

    // 예약 처리
    public void reserve() {
        this.isBooked = true;
    }

    // 예약 취소
    public void cancel() {
        this.isBooked = false;
    }

    // 좌석 이름 반환
    public String getSeatName() {
        return row + "-" + number;
    }
}