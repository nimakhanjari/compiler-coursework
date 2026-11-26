# Makefile for SimpleLang Compiler

# Directories
SRC_DIR = src
BUILD_DIR = build
LIB_DIR = lib

# Java settings
JAVAC = javac
JAVA = java
ANTLR_JAR = lib/antlr-4.13.1-complete.jar
CLASSPATH = $(BUILD_DIR):$(ANTLR_JAR)

# C settings
CC = gcc
AS = as
AR = ar
CFLAGS = -Wall -O2
LDFLAGS = -no-pie

# Runtime library
RUNTIME_LIB = libsimplert.a
RUNTIME_SRC = runtime/simplert.c
RUNTIME_OBJ = $(BUILD_DIR)/simplert.o

# Targets
.PHONY: all clean compiler runtime test

all: compiler runtime

# Build the compiler
compiler: grammar
	@echo "Building SimpleLang compiler..."
	@mkdir -p $(BUILD_DIR)
	$(JAVAC) -cp $(ANTLR_JAR) -d $(BUILD_DIR) $(SRC_DIR)/**/*.java

# Generate ANTLR files
grammar:
	@echo "Generating ANTLR parser..."
	@cd $(SRC_DIR)/main/grammar && \
	java -jar ../../../$(ANTLR_JAR) -visitor SimpleLang.g4

# Build runtime library
runtime: $(RUNTIME_LIB)

$(RUNTIME_LIB): $(RUNTIME_OBJ)
	@echo "Creating runtime library..."
	$(AR) rcs $@ $^

$(RUNTIME_OBJ): $(RUNTIME_SRC)
	@mkdir -p $(BUILD_DIR)
	$(CC) $(CFLAGS) -c $< -o $@

# Run the compiler
run: compiler runtime
	@if [ -z "$(FILE)" ]; then \
		echo "Usage: make run FILE=yourfile.cpy"; \
	else \
		java -cp $(CLASSPATH) main.SimpleLangCompiler $(FILE) $(ARGS); \
	fi

# Test with example files
test: compiler runtime
	@echo "Running tests..."
	@for file in tests/*.cpy; do \
		echo "Testing $$file..."; \ 		java -cp $(CLASSPATH) main.SimpleLangCompiler $$file; \
	done

# Clean build files
clean:
	@echo "Cleaning build files..."
	@rm -rf $(BUILD_DIR)
	@rm -f $(RUNTIME_LIB)
	@rm -f $(SRC_DIR)/main/grammar/*.java
	@rm -f $(SRC_DIR)/main/grammar/*.tokens
	@rm -f $(SRC_DIR)/main/grammar/*.interp
	@rm -f *.s *.o
	@find . -name "*_temp.c" -delete

# Install (copy runtime library to system location)
install: runtime
	@echo "Installing runtime library..."
	@mkdir -p /usr/local/lib
	@cp $(RUNTIME_LIB) /usr/local/lib/
	@echo "Installation complete"

# Create distribution package
dist: clean all
	@echo "Creating distribution package..."
	@mkdir -p dist/simplelang
	@cp -r src dist/simplelang/
	@cp -r lib dist/simplelang/
	@cp -r runtime dist/simplelang/
	@cp Makefile dist/simplelang/
	@cp README.md dist/simplelang/
	@tar -czf simplelang-compiler.tar.gz -C dist simplelang
	@rm -rf dist
	@echo "Distribution package created: simplelang-compiler.tar.gz"
