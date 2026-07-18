import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import org.w3c.dom.Document;
import java.io.File;
import javax.crypto.spec.SecretKeySpec;
import javax.crypto.Cipher;
import java.util.Random;

public class VulnerableApp {

    // SECURITY FLAW: Hardcoded cryptographic key
    private static final byte[] SECRET_KEY = "MySuperSecretKey".getBytes();

    public void getUserData(String username) {
        // LINT FLAW: Resource leak - Connection and Statement are not closed using try-with-resources or in a finally block
        try {
            Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/db", "root", "password");
            Statement stmt = conn.createStatement();
            
            // SECURITY FLAW: SQL Injection
            // Directly concatenating user input into the SQL query without using PreparedStatement
            String query = "SELECT * FROM users WHERE username = '" + username + "'";
            ResultSet rs = stmt.executeQuery(query);
            
            while (rs.next()) {
                System.out.println("User: " + rs.getString("username"));
            }
        } catch (Exception e) {
            // LINT FLAW: Catching generic Exception instead of specific SQLException
            // LINT FLAW: Poor error handling (just printing stack trace instead of logging or re-throwing)
            e.printStackTrace();
        }
    }

    public void parseXml(String filePath) {
        try {
            DocumentBuilderFactory dbf = DocumentBuilderFactory.newInstance();
            
            // SECURITY FLAW: XML External Entity (XXE) Injection
            // The factory is not configured to disable external entities (e.g. setFeature("http://apache.org/xml/features/disallow-doctype-decl", true))
            DocumentBuilder db = dbf.newDocumentBuilder();
            Document doc = db.parse(new File(filePath));
            
            System.out.println("Root element: " + doc.getDocumentElement().getNodeName());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    public String encryptData(String data) {
        try {
            // SECURITY FLAW: Weak cipher mode
            // Using ECB mode (Electronic Codebook) with AES is cryptographically insecure because it doesn't hide data patterns well
            SecretKeySpec secretKey = new SecretKeySpec(SECRET_KEY, "AES");
            Cipher cipher = Cipher.getInstance("AES/ECB/PKCS5Padding");
            cipher.init(Cipher.ENCRYPT_MODE, secretKey);
            
            byte[] encrypted = cipher.doFinal(data.getBytes());
            return new String(encrypted);
        } catch (Exception e) {
            return null;
        }
    }

    public void compareStrings(String input) {
        String expected = "admin";
        
        // LINT FLAW: Logic bug
        // Using `==` instead of `.equals()` compares object references rather than string values in Java
        if (input == expected) {
            System.out.println("Strings match!");
        }
    }

    public void executeCommand(String command) {
        try {
            // SECURITY FLAW: OS Command Injection
            // Directly passing user input to Runtime.exec()
            Runtime.getRuntime().exec(command);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public String generateSessionId() {
        // SECURITY FLAW: Insecure Randomness
        // Using java.util.Random is not cryptographically secure and predictable
        Random random = new Random();
        int randomInt = random.nextInt();
        return Integer.toString(randomInt);
    }

    public void deleteFile(String filename) {
        // SECURITY FLAW: Path Traversal
        // Does not validate the filename, allowing deletion of arbitrary files like "../../../etc/passwd"
        File file = new File("/var/www/uploads/" + filename);
        file.delete();
    }
}
