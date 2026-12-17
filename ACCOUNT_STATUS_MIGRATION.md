\# MediTrack - Account Approval Migration



The application now requires administrator approval for

new staff registrations.



\## Existing Database Setup



Stop the Spring Boot application and back up the database.



Open MySQL and execute:



```sql

USE meditrackdb;



DESC users;

```



If the account\_status column does not exist, execute:



```sql

ALTER TABLE users

ADD COLUMN account\_status

ENUM('PENDING', 'APPROVED', 'REJECTED')

NOT NULL DEFAULT 'PENDING';

```



Review existing user accounts:



```sql

SELECT id, full\_name, username, role, account\_status

FROM users;

```



Approve your existing trusted admin account:



```sql

UPDATE users

SET account\_status = 'APPROVED'

WHERE username = 'admin'

AND role = 'ROLE\_ADMIN'

AND account\_status = 'PENDING';

```



Approve existing trusted staff accounts individually

using their verified usernames.



For example:



```sql

UPDATE users

SET account\_status = 'APPROVED'

WHERE username = 'staff'

AND role = 'ROLE\_STAFF'

AND account\_status = 'PENDING';

```



Do not approve genuine pending registration requests

through the migration.



Restart the Spring Boot application.



\## Fresh Database Setup



For a new database, configure MEDITRACK\_ADMIN\_PASSWORD

as an environment variable before starting the application.



An optional initial staff account can be created by

configuring MEDITRACK\_STAFF\_PASSWORD.



Do not commit passwords or JWT secrets to GitHub.



\## New Registration Workflow



All public registrations start with PENDING status.



APPROVED accounts can log in with valid credentials.

PENDING and REJECTED accounts cannot log in.



The administrator can manage registration requests at:



/admin/registration-requests

