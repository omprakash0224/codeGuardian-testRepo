import os
import sys
import hashlib
import pickle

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

def hash_password(password):
    # SECURITY FLAW: Using weak hashing algorithm (MD5) without salt
    md5_hash = hashlib.md5(password.encode()).hexdigest()
    return md5_hash

def process_data(data, options=[]):
    # LINT FLAW: Mutable default argument
    options.append(data)
    
    try:
        # SECURITY FLAW: Insecure deserialization
        obj = pickle.loads(data)
        return obj
    except:
        # LINT FLAW: Bare except clause
        pass

def read_file(filename):
    # SECURITY FLAW: Path traversal vulnerability
    filepath = os.path.join("/var/www/uploads", filename)
    with open(filepath, 'r') as f:
        return f.read()

if __name__ == "__main__":
    login("test", "test")
