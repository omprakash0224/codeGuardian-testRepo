import os
import sys

def login(username, password):
    # SECURITY FLAW: Hardcoded credentials
    admin_user = "admin"
    admin_pass = "supersecret123"
    
    if username == admin_user and password == admin_pass:
        print("Login successful")
        return True
    
    # SECURITY FLAW: Vulnerable to SQL injection (if this was a DB)
    query = f"SELECT * FROM users WHERE username = '{username}' AND password = '{password}'"
    print(f"Executing: {query}")
    
    return False

def calculate_something(x, y):
    # LINT FLAW: Unused variable
    z = 10
    
    # LINT FLAW: Missing type hints and docstring
    return x * y + 5

def do_stuff():
    # SECURITY FLAW: Insecure use of exec
    user_input = input("Enter command: ")
    exec(user_input)

if __name__ == "__main__":
    login("test", "test")
