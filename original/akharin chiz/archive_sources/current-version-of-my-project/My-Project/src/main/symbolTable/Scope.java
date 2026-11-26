package main.symbolTable;

import java.util.*;

/**
 * Lexical scope
 */
public class Scope {
    private Scope parent;
    private Map<String, Symbol> symbols;
    private List<Scope> children;

    public Scope(Scope parent) {
        this.parent = parent;
        this.symbols = new HashMap<>();
        this.children = new ArrayList<>();

        if (parent != null) {
            parent.children.add(this);
        }
    }

    public void addSymbol(Symbol symbol) {
        symbols.put(symbol.getName(), symbol);
    }

    public Symbol lookupSymbol(String name) {
        Symbol symbol = symbols.get(name);
        if (symbol != null) {
            return symbol;
        }

        if (parent != null) {
            return parent.lookupSymbol(name);
        }

        return null;
    }

    public Symbol lookupSymbolInCurrentScope(String name) {
        return symbols.get(name);
    }

    public Scope getParent() {
        return parent;
    }

    public Map<String, Symbol> getSymbols() {
        return symbols;
    }

    public List<Scope> getChildren() {
        return children;
    }

    public void print(int indent) {
        for (Symbol symbol : symbols.values()) {
            for (int i = 0; i < indent; i++) {
                System.out.print("  ");
            }
            System.out.println(symbol);
        }

        for (Scope child : children) {
            for (int i = 0; i < indent; i++) {
                System.out.print("  ");
            }
            System.out.println("--- New Scope ---");
            child.print(indent + 1);
        }
    }
}
