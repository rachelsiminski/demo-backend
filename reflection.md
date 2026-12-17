1. The repository answers "is this email taken?" Why does the decision to refuse a duplicate belong in the service, 
   and not in the repository or the controller?
   - The service layer is where the business logic or business rules actually live. The repository is strictly for communicating with the database and the controller is strictly for passing incoming requests to the correct place within the service layer.
2. Your rule runs on POST. What about PUT? Predict first. Then try it: PUT your test candidate (never someone else's) 
   with the email jan@example.com. What happens, and how would you fix it?
   - I predict that the program will allow users to PUT duplicate emails, because right now the logic preventing duplicate emails exists in createCandidate only. I do think it will be pretty simple to connect the PUT functionality with the business logic.
3. Why 409 Conflict, and not 400 Bad Request or 500 Internal Server Error?
   - 409 Conflict is used to show that the request won't work because there already exists an object in the database with that data. This prevents users from creating multiple accounts using the same email, in other words it prevents the system from being overloaded with useless data ( a million duplicate accounts).