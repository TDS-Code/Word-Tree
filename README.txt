# WordTree

A prefix-based tree structure for storing and managing a set of words efficiently.

This project implements a character-level word tree that supports fast insertion, lookup, removal, and enumeration of words using a recursive tree-based design.

## Features

- Add and remove words
- Exact word lookup (prefixes are not treated as words unless explicitly added)
- Count:
  - total words
  - total letters across all words
  - total nodes in the structure
- Retrieve all stored words in lexicographic order
- Build a frequency map of starting letters
- Clear the entire structure

## Design Overview

- Each node represents a single character
- Words are formed by paths from the root to terminal nodes
- The root node is a sentinel and does not represent a character
- Nodes store:
  - their character
  - child nodes
  - whether they terminate a valid word
- Recursive traversal is used for counting, listing, and aggregation
- Word removal performs bottom-up pruning to avoid unused nodes

## Example Usage

WordTree tree = new WordTree();

tree.add("apple");
tree.add("apples");
tree.add("cat");

tree.contains("apple");   // true
tree.contains("app");     // false

tree.wordCount();         // 3
tree.letterCount();       // 14

tree.wordList();          // ["apple", "apples", "cat"]

tree.remove("apple");
tree.contains("apple");   // false

## Performance Notes

- Insert, search, and removal run in O(L), where L is the word length
- Enumeration and aggregate operations traverse the full structure
- Memory usage grows with the number of unique stored characters

## Motivation

Built to practice recursive data structures, tree traversal, and efficient word storage strategies. The focus is on clean implementation, correctness, and maintainable design.
