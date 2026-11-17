# MyPhoneManager

## What This Project Does
**MyPhoneManager** is a beginner-friendly Java mini-project that simulates a basic phone contact book and user identity system.
It allows you to:
1. **Store Contacts:** Create contact records containing a name, email, and phone number.
2. **Manage & Search Contacts:** Save up to 500 contacts in memory, track the total number of saved contacts, and look up a contact's phone number by searching their name.
3. **Verify User Identity:** Represent a person with private credentials (`userName` and `SSN`) and check whether two `Person` objects belong to the same individual.

---

## Project Structure


MyPhoneManager/
├── Contact.java          # Blueprint for storing individual contact details
├── ContactsManager.java  # Stores contacts in an array and searches them by name
└── Person.java           # Demonstrates encapsulation and identity comparison
