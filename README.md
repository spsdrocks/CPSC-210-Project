# Passecure

## Attribution

This project was completed as a part of UBC's CPSC 210 course. All code and ideas are made by me through the inspiration of what the class taught me. Some features and/or decisions were made to align with the projects guidelines although I would change little if guidelines were ignored.

## Local and Secure Password Manager

The project that I will create is a **password manager**. In short, it is a place to securely store all of your passwords so that you do not need to remember them. You will be able to **add**, **view**, **remove**, and **edit** passwords. Within each password entry there will be a space for the **password**, the **email/username**, and the **location** the password is used. 

This password manager is for anyone who does not want to worry about the **security** of their passwords. For me, I have always used a password manager. Although, I consistently hear about companies like *lastpass* experiencing **data breaches**. Therefore, the password manager that I create will be held completely **local** to your PC (or optionally your fileshare service). This means that there is no way for your passwords to be leaked unless you are personally hacked. I believe that this will be of much interest to people who have similar concerns to me.



## User Stories

- As a user, I want to be able to add a password to the app along with its website and username/email
- As a user, I want to be able to view my passwords to use them in websites
- As a user, I want to be able to remove an expired password
- As a user, I want to be able to change my passwords

- As a user, I want to be able to save all of my passwords so that I can see them again next time I use my app or not save them for security purposes
- As a user, I want to be able to load previously saved passwords so that I do not have to remember them



## Instructions For End User

- Upon opening the app, select whether to load current passwords or start fresh
- To view passwords, simply click the corrosponding button
- To add password, click the corrosponding button then fill in the fields and click save
- To remove password, click the corresponding button and find the password in the list, then click the remove button and type the passwords number in the list
- To edit password, click the corresponding button, find the password you would like to edit, then click the edit button and enter the passwords number in the list, then change the username and password to the new ones and click save
- Upon exiting the program you will be prompted to save the current list of passwords
- You will find my special image on the welcome screen



## Phase 4: Task 2

Thu Aug 07 01:13:53 PDT 2025
Added password entry.
Thu Aug 07 01:13:54 PDT 2025
Retrieved password list.
Thu Aug 07 01:13:56 PDT 2025
Retrieved password list.
Thu Aug 07 01:14:00 PDT 2025
Retrieved password list.
Thu Aug 07 01:14:06 PDT 2025
Changed password entry name.
Thu Aug 07 01:14:06 PDT 2025
Changed password entry password.
Thu Aug 07 01:14:07 PDT 2025
Retrieved password list.
Thu Aug 07 01:14:10 PDT 2025
Removed password entry.
Thu Aug 07 01:14:13 PDT 2025
Retrieved password list.



## Phase 4: Task 3

I could refactor the Password class into an interface and three seperate classes for info, username, and password alike. Although this does not make sense now, as I increase the functionality around these fields (like making random password or generating username) the Password class would start to have three responsibilities rather than one.

I could also use a ui interface that would be implemented by JFrameApp and ConsoleApp to remove the repeated relationships that they have in the UML.