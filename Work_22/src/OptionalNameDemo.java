import java.util.Optional;

public class OptionalNameDemo {

    static Optional<String> requestUserName(String username) {
        //Здесь должен быть запрос к пользователю, но пока его не реализовали
        //Поместите в переменную username имя пользователя или оставьте ее пустой, если имя скрыто
        if (username.isBlank()) {
            //вставьте код здесь
            return Optional.empty();
        } else {
            //вставьте код здесь
            return Optional.of(username);
        }
    }

    public static void main(String[] args) {
        Optional<String> maybeName = requestUserName("");
        if (/*вставьте код здесь*/maybeName.isPresent()) {
            //вставьте код здесь
            String name = maybeName.get();
            System.out.println("Привет, " + name + "!");
        } else {
            System.out.println("Ваше право не называть имя!");
        }

        Optional<String> maybeName2 = requestUserName("f");
        if (/*вставьте код здесь*/maybeName2.isPresent()) {
            //вставьте код здесь
            String name = maybeName2.get();
            System.out.println("Привет, " + name + "!");
        } else {
            System.out.println("Ваше право не называть имя!");
        }
    }
}
