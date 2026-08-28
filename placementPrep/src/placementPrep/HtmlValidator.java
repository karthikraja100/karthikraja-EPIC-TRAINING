package placementPrep;
import java.util.Stack;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class HtmlValidator {

    public static boolean isValid(String html) {

        Stack<String> stack = new Stack<>();

        Pattern pattern = Pattern.compile("</?\\w+>");
        Matcher matcher = pattern.matcher(html);

        while (matcher.find()) {

            String tag = matcher.group();

            if (!tag.startsWith("</")) {

                String name = tag.substring(1, tag.length() - 1);
                stack.push(name);

            } else {

                String name = tag.substring(2, tag.length() - 1);

                if (stack.isEmpty()) {
                    return false;
                }

                String top = stack.pop();

                if (!top.equals(name)) {
                    return false;
                }
            }
        }

        return stack.isEmpty();
    }

    public static void main(String[] args) {

        String html = "<div><p></p></div>";

        System.out.println(isValid(html));
    }
}