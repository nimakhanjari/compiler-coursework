package main.symbolTable;

import java.util.*;

/**
 * Symbol table for the compiler
 */
public class SymbolTable {
    private Scope globalScope;
    private Scope currentScope;
    private Map<String, List<Symbol>> allSymbols;

    public SymbolTable() {
        this.globalScope = new Scope(null);
        this.currentScope = globalScope;
        this.allSymbols = new HashMap<>();
    }

    public void enterScope() {
        currentScope = new Scope(currentScope);
    }

    public void exitScope() {
        if (currentScope.getParent() != null) {
            currentScope = currentScope.getParent();
        }
    }

    public void addSymbol(Symbol symbol) {
        currentScope.addSymbol(symbol);

        // Track all symbols by name
        allSymbols.computeIfAbsent(symbol.getName(), k -> new ArrayList<>()).add(symbol);
    }

    public Symbol lookupSymbol(String name) {
        return currentScope.lookupSymbol(name);
    }

    public Symbol lookupSymbolInCurrentScope(String name) {
        return currentScope.lookupSymbolInCurrentScope(name);
    }

    public Scope getCurrentScope() {
        return currentScope;
    }

    public Scope getGlobalScope() {
        return globalScope;
    }

    public void print() {
        System.out.println("=== Global Scope ===");
        globalScope.print(0);
    }
}
