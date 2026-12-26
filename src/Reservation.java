import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Reservation {
    private String ticketNumber;
    private String movieTitle;
    private String seatName;
    private int originalPrice;
    private int finalPrice;
    private String discountInfo;
    private String date;

    // 생성자
    public Reservation(String movieTitle, String seatName, int originalPrice, int finalPrice, String discountInfo) {
        this.movieTitle = movieTitle;
        this.seatName = seatName;
        this.originalPrice = originalPrice;
        this.finalPrice = finalPrice;
        this.discountInfo = discountInfo;

        this.date = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm"));
        this.ticketNumber = "T-" + System.currentTimeMillis();
    }

    // 영수증 출력용 문자열 반환하기
    @Override
    public String toString() {
        return "=================================\n" +
                "🎟️  [예매 영수증] \n" +
                "=================================\n" +
                "티켓번호 : " + ticketNumber + "\n" +
                "영 화 명 : " + movieTitle + "\n" +
                "좌    석 : " + seatName + "\n" +
                "정    가 : " + originalPrice + "원\n" +
                "할    인 : " + discountInfo + "\n" +
                "결제금액 : " + finalPrice + "원\n" +
                "일    시 : " + date + "\n" +
                "=================================";
    }

    // 파일 저장할 때 티켓 번호가 필요해서 추가한 메서드
    public String getTicketNumber() {
        return ticketNumber;
    }
}