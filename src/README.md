# Group Chat Application

## About

This is a group chat application I made using Java. It allows four users to connect to one server and send messages to each other.

Each user opens their own chat window with a username. When someone sends a message, the server receives it and sends it to the other connected users.

I wanted to practise working with Java networking and learn how multiple users can communicate through one server.

## Features

- Four separate user windows.
- Send and receive messages.
- Each user has their own username.
- Messages are shared between connected users.
- Displays when someone joins or leaves the chat.
- Messages can be sent using the Enter key or Send button.

## Files

- `server.java` – Runs the server and manages connections.
- `main.java` – Contains the chat window.
- `firstUser.java` – Starts User One.
- `secondUser.java` – Starts User Two.
- `thirdUser.java` – Starts User Three.
- `fourthUser.java` – Starts User Four.

## Technologies

- Java
- Java Swing
- Socket programming
- Multithreading

## How to Run

1. Open the project in your Java IDE.
2. Run `server.java`.
3. Run `firstUser.java`.
4. Run the other three user files.
5. Each user will have their own chat window.
6. You can now send messages between the users.

The server must be running before starting the users.

## What I Learned

Working on this project helped me understand how client-server communication works in Java. I also got to practise using sockets, threads and Java Swing.

## Future Improvements

- Add a login screen.
- Show which users are online.
- Allow users to send private messages.
- Improve the chat window design.

----------------------------------

#AUTHOR 

Wamkelwa Shongwe (UWC BSc Computer Science student)
-------