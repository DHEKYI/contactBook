# contactBook (java)
command line contact book built in java where the contacts in a "HashMap", using contact name as key and phone number as value, so a number can be found directly from a name without searching through a list.

#Features
-add contact(name and phone number)
-search for a contact by name
-delete a contact
-list all contacts, with message when book is empty
loop until the user choosed to exit

#how it works
-contact are stored in a 'HashMap<String, String>'(name ->number).
-'containsKey' is checked before searching, deleting, so missing names are handled nicely instead of "null"
-the list option loops over 'keySet()' and used 'get' to print each name with its number
-phone number stored as "string" so leading zeros and prefixes like "+44" are preserved

#limitations 
-names are case sensitive
