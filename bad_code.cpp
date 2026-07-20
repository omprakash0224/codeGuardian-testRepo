#include <iostream>
#include <string.h>

void buffer_overflow() {
    char buffer[10];
    strcpy(buffer, "This string is definitely too long for the buffer");
    std::cout << buffer << std::endl;
}

void use_after_free() {
    int* ptr = new int(10);
    delete ptr;
    std::cout << *ptr << std::endl;
}

void memory_leak() {
    int* ptr = new int[100];
    // never deleted
}

int main() {
    buffer_overflow();
    use_after_free();
    memory_leak();
    return 0;
}
