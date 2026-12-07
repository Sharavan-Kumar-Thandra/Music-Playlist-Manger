# Spotify Playlist Manager

A Java-based music playlist application featuring a doubly-linked list implementation with playback controls and shuffle functionality. Navigate through your favorite songs with next/previous controls.

## Features
- **Add Songs to Playlist** - Build your custom playlist with song metadata
- **Play Next/Previous** - Navigate between tracks with intuitive controls
- **Audio Playback** - Play WAV audio files using Java's built-in audio API
- **Shuffle Support** - Automatically shuffle songs when reaching the end of the playlist
- **Doubly-Linked List Structure** - Efficient song navigation with bidirectional pointers
- **Thread-Based Playback** - Synchronized song duration handling

## Technologies Used
- **Java 11+**
- **Java Sound API** (`javax.sound.sampled`)
- **Data Structures** - Doubly-Linked Lists, ArrayList
- **Collections Framework** - Shuffle functionality
- **Multithreading** - Thread.sleep() for song duration

## How to Run

1. **Compile the project:**
   ```bash
   javac playList.java
   ```

2. **Run the application:**
   ```bash
   java PlayList
   ```

3. **Usage:**
   - Type `next` to play the next song
   - Type `prev` to play the previous song
   - Type `exit` to quit the application

## Project Structure
```
spotify/
├── playList.java       # Main application with Song and PlayList classes
├── README.md
└── Audio files (.wav)
```

## How It Works
- Songs are stored in a **doubly-linked list** with ArrayList backup
- Each song contains: ID, name, file path, and duration
- Supports **shuffle mode** that loops through the playlist randomly
- Audio playback uses Java's `Clip` class with proper resource management



