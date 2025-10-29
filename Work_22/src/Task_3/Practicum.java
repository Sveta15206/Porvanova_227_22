package Task_3;

public class Practicum {
    public static void main(String[] args) {
        // Доработайте данный метод, чтобы на экран выводилось 
        // сообщение в соответствии с заданием

        SearchService searchService = new SearchService();

        System.out.println(searchService.search("Африка"));
        System.out.println(searchService.search("Мишка в лесу"));
        System.out.println(searchService.search("ШокоБомб"));
    }
}