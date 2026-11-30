package com.kodewala.collections.LinkedlListPractice;

import java.util.LinkedList;

public class MusicPlaylist {

	public static void main(String[] args) {
		LinkedList<String> music = new LinkedList<String>();
		music.add("Beleiver");
		music.add("Shape of You");
		music.add("Product");
		music.add("Memories");
		music.add("Faded");
		
		music.add(2, "On my way");
		System.out.println(music); 
		// T.C. = 0(1) LinkedList maintains a reference to its last node, 
		//  so adding an element at the end takes constant time.
		
		System.out.println(music.removeFirst());
		// T.C. = 0(1) Java must traverse the LinkedList to reach the specified index. 
		//Insertion itself takes O(1) once the position is reached.
		
		System.out.println(music.removeLast());
		
		System.out.println(music);
		
	}

}
