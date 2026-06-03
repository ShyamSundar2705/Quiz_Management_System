import java.sql.*;
import java.util.Scanner;

public class QuizSystem {

    static Connection con;

    public static void main(String[] args) {

        try {

            Class.forName("com.mysql.cj.jdbc.Driver");

            con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/quizdb",
                    "root",
                    "root");

            Scanner sc = new Scanner(System.in);

            System.out.print("Username: ");
            String username = sc.nextLine();

            System.out.print("Password: ");
            String password = sc.nextLine();

            String sql =
                    "select * from users where username=? and password=?";

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ps.setString(1, username);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();

            if(rs.next()) {

                int score = 0;

                Statement st = con.createStatement();

                ResultSet qrs =
                        st.executeQuery("select * from questions");

                while(qrs.next()) {

                    System.out.println(qrs.getString("question"));

                    System.out.println("1. " + qrs.getString("option1"));
                    System.out.println("2. " + qrs.getString("option2"));
                    System.out.println("3. " + qrs.getString("option3"));
                    System.out.println("4. " + qrs.getString("option4"));

                    String answer = sc.nextLine();

                    String correct =
                            qrs.getString("answer");

                    if(answer.equals(correct)) {

                        score++;
                    }
                }

                System.out.println("Score = " + score);

                PreparedStatement save =
                        con.prepareStatement(
                        "insert into results(username,score) values(?,?)");

                save.setString(1, username);
                save.setInt(2, score);

                save.executeUpdate();

                ResultSet history =
                        st.executeQuery(
                        "select * from results where username='" + username + "'");

                System.out.println("History");

                while(history.next()) {

                    System.out.println(
                            history.getInt("score") +
                            " " +
                            history.getTimestamp("quiz_date"));
                }

            } else {

                System.out.println("Invalid Login");
            }

        } catch(Exception e) {

            e.printStackTrace();
        }
    }
}