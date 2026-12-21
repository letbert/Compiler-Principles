package parser;

import java.util.ArrayList;
import java.util.List;

public class ProgramNode {
    public List<StatementNode> statements = new ArrayList<>();

    public void addStatement(StatementNode statement) {
        statements.add(statement);
    }
}
