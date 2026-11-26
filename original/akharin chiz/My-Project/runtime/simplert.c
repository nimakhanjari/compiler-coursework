// simplert.c - SimpleLang Runtime Library
#include <stdio.h>
#include <stdlib.h>
#include <string.h>
#include <stdarg.h>

// Standard I/O functions
void print_int(int value) {
    printf("%d", value);
}

void print_float(float value) {
    printf("%f", value);
}

void print_char(char value) {
    printf("%c", value);
}

void print_string(const char* str) {
    printf("%s", str);
}

void println() {
    printf("\n");
}

int read_int() {
    int value;
    scanf("%d", &value);
    return value;
}

float read_float() {
    float value;
    scanf("%f", &value);
    return value;
}

char read_char() {
    char value;
    scanf(" %c", &value);  // Space before %c to skip whitespace
    return value;
}

// Memory management
void* allocate(size_t size) {
    void* ptr = malloc(size);
    if (ptr == NULL) {
        fprintf(stderr, "Memory allocation failed\n");
        exit(1);
    }
    return ptr;
}

void deallocate(void* ptr) {
    free(ptr);
}

// String functions
char* string_concat(const char* str1, const char* str2) {
    size_t len1 = strlen(str1);
    size_t len2 = strlen(str2);
    char* result = (char*)allocate(len1 + len2 + 1);
    strcpy(result, str1);
    strcat(result, str2);
    return result;
}

int string_length(const char* str) {
    return strlen(str);
}

int string_compare(const char* str1, const char* str2) {
    return strcmp(str1, str2);
}

char* string_copy(const char* str) {
    size_t len = strlen(str);
    char* copy = (char*)allocate(len + 1);
    strcpy(copy, str);
    return copy;
}

// Math functions
int abs_int(int value) {
    return value < 0 ? -value : value;
}

float abs_float(float value) {
    return value < 0 ? -value : value;
}

int min_int(int a, int b) {
    return a < b ? a : b;
}

int max_int(int a, int b) {
    return a > b ? a : b;
}

float min_float(float a, float b) {
    return a < b ? a : b;
}

float max_float(float a, float b) {
    return a > b ? a : b;
}

// Array functions
void* create_array(size_t element_size, size_t count) {
    return allocate(element_size * count);
}

void delete_array(void* array) {
    deallocate(array);
}

// Error handling
void runtime_error(const char* message) {
    fprintf(stderr, "Runtime error: %s\n", message);
    exit(1);
}

// Type conversion
int float_to_int(float value) {
    return (int)value;
}

float int_to_float(int value) {
    return (float)value;
}

// SimpleLang printf implementation
void simple_printf(const char* format, ...) {
    va_list args;
    va_start(args, format);
    vprintf(format, args);
    va_end(args);
}
