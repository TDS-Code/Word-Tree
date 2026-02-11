import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Objects;
import java.util.Stack;
import java.util.TreeMap;
import java.util.TreeSet;

/**
 * Prefix-based tree structure for storing a set of words.
 *
 * Each node represents a character and paths from the root form words.
 * Supports efficient insertion, lookup, removal, and enumeration.
 * The root is a sentinel node and does not represent a character.
 */

public class WordTree {
	// Sentinel root node (does not represent a character).
	private Node root;
	public WordTree() {
		root = new Node(' ');
	}
	
	// Exclude the sentinel root from the total.
	public int nodeCount() {
		return nodeCountRecursive(root) - 1;
	}
	
	private int nodeCountRecursive(Node curr) {
	    int result = 1;
	    for(Node n : curr.children) {
	       result += nodeCountRecursive(n); 
	    }
	    return result;
	}

	/**
 	* Returns the sum of lengths of all stored words.
 	* Example: {"apple", "apples"} -> 11.
 	*/
	public int letterCount() {
	    int total = 0;
	    total = letterCountRecursive(root, 0);
		return total;
	}
	
	private int letterCountRecursive(Node curr, int size) {
	    int total = 0;
	    if(curr.endOfWord) {
	       total += size; 
	    }
	    for(Node n : curr.children) {
	        total += letterCountRecursive(n, size+1);
	    }
	    return total;
	}

 	// Returns the number of distinct words stored in the tree.
	public int wordCount() {
	    
		return wordCountRecursive(root);
	}
	
	private int wordCountRecursive(Node curr) {
	    int total = 0;
	    if(curr.endOfWord) {
	       total++; 
	    }
	    for(Node n : curr.children) {
	        total += wordCountRecursive(n);
	    }
	    return total;
	}

	public String toString() {
	    
		String result = root + " ";
		
		return result;
	}


	//Returns all stored words in lexicographic order.
	public ArrayList<String> wordList() {
		ArrayList<String> result = new ArrayList<>();
		
		wordListRecursive(root, "", result);
		
		Collections.sort(result);
		
		return result;
	}
	
	private void wordListRecursive(Node curr, String wordSoFar, ArrayList<String> result) {
	    if(curr.endOfWord) {
	        result.add(wordSoFar.trim() + curr.letter);
	    }
	    for(Node n : curr.children) {
	        wordListRecursive(n, wordSoFar + curr.letter, result);
	    }
	}

	/**
 	* Inserts a word into the tree if it is not already present.
 	*
 	* @throws IllegalArgumentException if word is empty
 	* @return true if the word was added; false if it already existed
 	*/
	public boolean add(String word) {
		if (word.equals("")) {
			throw new IllegalArgumentException("Can't add empty string.");
		}
		boolean result = addRecursive(word, root);
		
		return result;
	}

	private boolean addRecursive(String word, Node curr) {
	   if(word.length() == 0) {
	       if(curr.endOfWord == true) {
	           return false;
	       }
	       else {
	           curr.endOfWord = true;
	           return true;
	       }
	   }
	   else {
	       Node next = curr.getChild(word.charAt(0));
	       if(next == null) {
	           Node newChar = new Node(word.charAt(0));
	           curr.children.add(newChar);
	           next = newChar;
	       }
	       
	       return addRecursive(word.substring(1), next);
	   }
	}

	/**
 	* Returns true if and only if the exact word exists in the tree.
 	* (A prefix is not considered a word unless it was explicitly added.)
 	*/
	public boolean contains(String word) {
	    return containsRecursive(word, root);
	}
	
	
	private boolean containsRecursive(String word, Node curr) {
	    if(word.length() == 0 && curr.endOfWord) {
	        return true;
	    }
	    else if(word.length() == 0 && curr.endOfWord == false) {
	        return false;
	    }
	    else {
    	    Node next = curr.getChild(word.charAt(0));
    	    if(next != null) {
    	       return containsRecursive(word.substring(1), next); 
    	    }
    	    else {
    	       return false;
    	    }
	    }
	}

	/**
 	* Removes a word if present.
 	*
 	* Strategy:
 	* 1) Walk down the word while recording the path.
 	* 2) Unmark end-of-word at the terminal node.
 	* 3) Prune nodes bottom-up while they are non-terminal and have no children.
 	*
 	* @return true if the word was removed; false if it was not found
 	*/

	public boolean remove(String word) {
	    Stack<Node> wordTrack = new Stack<>();
	    wordTrack.add(root);
	    if(!removeRecursive(word, wordTrack, root)) {
	        return false;
	    }
	    
	    else {
	        while(!wordTrack.isEmpty()) {
	            Node toRemove = wordTrack.pop();
	            if(!toRemove.children.isEmpty() || toRemove.endOfWord) {
	                return true;
	            }
	            if(!wordTrack.isEmpty()) {
	                wordTrack.peek().children.remove(toRemove);;
	            }
	            
	            
	            
	        }
	        return true;
	        
	    }
	}
	
	private boolean removeRecursive(String wordLeft, Stack<Node> wordTrack, Node curr) {
	    if(wordLeft.equals("") && curr.endOfWord == true) {
	        wordTrack.peek().endOfWord = false;
	        return true;
	    }
	    else if(wordLeft.equals("")) {
	        return false;
	    }
	    else {
    	    for(Node n : curr.children) {
    	        if(n.letter == wordLeft.charAt(0)) {
    	            wordTrack.push(n);
    	            return removeRecursive(wordLeft.substring(1), wordTrack, n);
    	            
    	        }
    	        }
    	    }
	    return false;
	}

	// Removes all words from the tree.
	public void clear() {
	    root.children.clear();
		
	}

	/**
 	* Builds a frequency map of starting letters to the number of stored words
 	* beginning with that letter.
 	*/
	public TreeMap<Character, Integer> letterMap() {
	    TreeMap<Character, Integer> tm = new TreeMap<>();
	    for(Node n : root.children) {
	        tm.put(n.letter, letterMapRecursive(n));
	    }
		return tm;
	}

	private int letterMapRecursive(Node n) {
	    int total = 0;
	    if(n.endOfWord) {
	        total++;
	    }
	    for(Node there : n.children) {
	        total += letterMapRecursive(there);
	    }
	    return total;
	}

 	// Tree node representing a single character and its outgoing edges.
	class Node {
		char letter;
		HashSet<Node> children; 
		boolean endOfWord;

		Node(char letter) {
			this.letter = letter;
			this.children = new HashSet<>();
			this.endOfWord = false;
		}


 		// Returns the child node for the given character, or null if none exists.

		public Node getChild(char c) {
		    for(Node n : children) {
		        if(n.letter == c) {
		            return n;
		        }
		    }
			return null;
		}
		
		public String toString() {
		    String thing = "";
		    String thrown = "";
		    String result = children.size() + "" + (endOfWord ? Character.toUpperCase(letter) : letter)
		            + "\n " + children;
		    result = result.replace("]", ".");
		    return result;
		}
	}

}
