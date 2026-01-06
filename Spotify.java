/*  You are building a music app that ranks songs for different purposes: listening time, alphabetical order, monthly listeners.

    Define a non-obvious natural ordering
    Implement selection sort for objects
    Use multiple comparators with different priorities
*/

//Part One
/*
Create a Song class. A song has the following attributes: title, artist, playcount (number of times the song has been played)
duration (how long, in minutes, has the song has been played). Implement a natural ordering for a song (Comparable or Comparator?)

Write a toString method that writes a song in the format "`title`, by `artist`" eg "Billie Jean, by Michael Jackson".
Write getter functions for song title, artist, playcount and duration.
*/

//Part Two
/*
Create a class that is an array of generic type. It should have a method that returns its full length, another that returns its non-empty size 
ie number of elements currently in the data structure.

Create a Playlist class, which is a list of songs (using the previouly created class as the data structure to store the list of songs). A playlist
can have a maximum of 30 songs. A playlist has a name. Define three ways to order 
songs by different attributes (Comparator or Comparable?)

Write a selection sort method, that accepts a generic array, and a generic comparator ie public void selectionSort(T[] t, Comparator[T] c).

Keep track of number of times the swap() method is called inside the selection sort loop, and print it to the terminal after the loop is exited.

*/

//Part Three
/*
Create a client program (Main.java). Create a playlist and add 20 songs. Create new playlists, from the first playlist. Each new playlist should 
have a list of songs sorted in the different ways defined in Part Two and in the natural way in Part One.
*/

//Part Four (Algorithm Analysis)
/*
Create a table with two columns:
Number of Songs     Number of swaps

The number of songs entries should be: 20, 200,500, 1000, 1500, 2000, 2500, 3000, 3500, 4000, 4500, 5000. Fill in the table with the number of swaps, then
create a plot of number of songs against number of swaps.

Can you find ways to reduce the number of times swap() is called and the method still works? If yes, modify your algorithmand explain
why it work. If no, explain why selection sort fundamentally limits swap reduction. Why do you think real music apps could use/not use
selection sort.

Do explanations in a readme file.
*/