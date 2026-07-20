<?php

// 1. Cross-Site Scripting (XSS)
$name = $_GET['name'];
echo "<h1>Welcome, " . $name . "!</h1>"; // No sanitization

// 2. SQL Injection
$username = $_POST['username'];
$password = $_POST['password'];

$conn = new mysqli("localhost", "root", "password", "mydb");
// Vulnerable query
$sql = "SELECT * FROM users WHERE username = '$username' AND password = '$password'";
$result = $conn->query($sql);

if ($result && $result->num_rows > 0) {
    echo "Login successful!";
} else {
    echo "Login failed!";
}

// 3. Command Injection
$domain = $_GET['domain'];
// Executing user input directly in shell
$output = shell_exec("ping -c 4 " . $domain);
echo "<pre>$output</pre>";

// 4. Path Traversal / Arbitrary File Read
$file = $_GET['file'];
// Reading file directly from user input without validation
$content = file_get_contents("/var/www/uploads/" . $file);
echo $content;

// 5. Using weak hashing
$user_password = "my_secret_password";
$hashed_password = md5($user_password); // MD5 is weak
echo "Hashed password: " . $hashed_password;

?>
