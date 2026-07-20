const express = require('express');
const { exec } = require('child_process');
const app = express();

app.get('/ping', (req, res) => {
    // SECURITY FLAW: Command Injection vulnerability
    // Unsanitized user input is passed directly to the shell
    const target = req.query.target;
    exec('ping -c 1 ' + target, (err, stdout, stderr) => {
        if (err) {
            res.send('Error: ' + err);
            return;
        }
        res.send(stdout);
    });
});

app.get('/greet', (req, res) => {
    // SECURITY FLAW: Reflected Cross-Site Scripting (XSS)
    // User input is reflected back into the HTML without sanitization or encoding
    const name = req.query.name;
    res.send('<h1>Hello ' + name + '</h1>');
});

function generateSessionToken() {
    // SECURITY FLAW: Insecure randomness
    // Math.random() is cryptographically weak and predictable
    // LINT FLAW: Using 'var' instead of 'const' or 'let'
    var token = Math.random().toString(36).substring(2);
    return token;
}

function processUserData(user) {
    // LINT FLAW: Unused variable
    var debugMode = true; 
    
    // LINT FLAW: Loose equality (==) instead of strict equality (===)
    if (user.role == 'admin') {
        console.log('User is admin');
    }
}

// SECURITY FLAW: Missing CSRF protection and rate limiting on the app globally

app.listen(3000, '0.0.0.0', () => {
    // SECURITY FLAW: Binding to all interfaces ('0.0.0.0') could expose the service unintentionally
    console.log('Server running on port 3000');
});
