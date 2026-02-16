--Installation Instructions--
1. Ensure PostgreSQL is properly installed and configured (download installer from here: https://www.postgresql.org/download/ and set a password)
2. Clone repository into local development environment
3. Open SQL Shell (psql)
4. Run the following command: CREATE DATABASE characterdb; (creating a table is unnecessary, and handled by the program)
5. Replace the string stored in PASSWORD in DatabaseConnection.java with the password you set in step 1.
6. Run Main.java to begin adding characters to the database.
7. To view stored characters, open psql again and run the following commands: \c characterdb; SELECT * FROM characters;
