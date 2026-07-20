using System;
using System.Data.SqlClient;
using System.Security.Cryptography;
using System.Text;

namespace BadCodeExample
{
    public class VulnerableClass
    {
        // 1. Hardcoded Credentials
        private const string ConnectionString = "Server=myServerAddress;Database=myDataBase;User Id=myUsername;Password=mySuperSecretPassword;";

        // 2. SQL Injection Vulnerability
        public void GetUserData(string username)
        {
            using (SqlConnection connection = new SqlConnection(ConnectionString))
            {
                // Vulnerable query construction
                string query = "SELECT * FROM Users WHERE Username = '" + username + "'";
                SqlCommand command = new SqlCommand(query, connection);
                
                connection.Open();
                SqlDataReader reader = command.ExecuteReader();
                while (reader.Read())
                {
                    Console.WriteLine(reader[0]);
                }
            }
        }

        // 3. Weak Cryptography (MD5)
        public string HashPassword(string password)
        {
            using (MD5 md5 = MD5.Create())
            {
                byte[] inputBytes = Encoding.ASCII.GetBytes(password);
                byte[] hashBytes = md5.ComputeHash(inputBytes);
                
                StringBuilder sb = new StringBuilder();
                for (int i = 0; i < hashBytes.Length; i++)
                {
                    sb.Append(hashBytes[i].ToString("X2"));
                }
                return sb.ToString();
            }
        }

        // 4. Catching general Exception and swallowing it
        public void DoSomethingRisky()
        {
            try
            {
                // Some risky operation
                int x = 10;
                int y = 0;
                int result = x / y;
            }
            catch (Exception)
            {
                // Doing nothing with the exception (swallowing)
            }
        }
    }
}
