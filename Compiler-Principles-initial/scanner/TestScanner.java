package scanner;

public class TestScanner {
    public static void main(String[] args){
        String source =
                "ORIGIN IS (100, 200);\n" +
                        "ROT IS PI/4;\n" +
                        "SCALE IS (2, 2);\n" +
                        "// 这是注释\n" +
                        "FOR T FROM 0 TO 2**PI STEP 0.1\n" +
                        "DRAW (T, SIN(T));";

        Scanner scanner = new Scanner(source);

        Token token;

        // 不断获取下一个 Token，直到文件结束
        do {
            token = scanner.nextToken();
            System.out.println(token);
        } while (token.getType() != TokenType.EOF);
    }
}
