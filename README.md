# Lexical Twist Puzzle

## Project Overview
[cite_start]The **Lexical Twist Puzzle** is a console-based Java application that processes two words and performs transformations based on specific logical conditions[cite: 3]. [cite_start]The system validates inputs, checks for reverse relationships, performs string transformations, and analyzes vowel-consonant distribution[cite: 4].

[cite_start]This project demonstrates software evolution by highlighting the drawbacks of procedural code and progressively moving toward a fully modular, **OOPS-compliant architecture**[cite: 5].

---

## The Evolution: Use Cases
[cite_start]The application was developed through eight structured use cases, each improving upon the design of the last[cite: 4, 176].

| Use Case | Title | Goal |
| :--- | :--- | :--- |
| **UC1** | Display Puzzle Title | [cite_start]Display a static message indicating the purpose of the application[cite: 6, 8]. |
| **UC2** | Accept Word Inputs | [cite_start]Accept two words from the user for puzzle processing[cite: 24, 26]. |
| **UC3** | Validate Single Word | [cite_start]Ensure each input contains only one word by checking for whitespace[cite: 45, 47]. |
| **UC4** | Check Reverse Relationship | [cite_start]Determine if the second word is a case-insensitive reverse of the first[cite: 65, 67]. |
| **UC5** | Transform Word | [cite_start]Replace all vowels with '@' if a reverse match is found[cite: 84, 86, 92]. |
| **UC6** | Combine Words | [cite_start]Merge words and count vowel/consonant distribution if not a reverse match[cite: 103, 105, 111]. |
| **UC7** | Rule-Based Output | [cite_start]Print the first 2 unique characters of the majority type (vowels vs. consonants)[cite: 124, 127, 131, 134]. |
| **UC8** | Modular OOPS System | [cite_start]Deliver a clean, reusable, and extensible puzzle analyzer using OOPS principles[cite: 147, 149]. |

---

## Core Transformation Rules

### 1. Reverse Match Logic
[cite_start]If the second word is the reverse of the first (case-insensitive)[cite: 67, 77]:
* [cite_start]The first word is converted to **lowercase**[cite: 91].
* [cite_start]All vowels ($a, e, i, o, u$) are replaced with the '**@**' symbol[cite: 92].
* [cite_start]The transformed word is displayed to the user[cite: 93].

### 2. Character Distribution Logic
[cite_start]If the words are not reversed, they are combined and converted to **uppercase**[cite: 109, 110]. The output is determined by these rules:
* [cite_start]**Vowels > Consonants**: Prints the first 2 unique vowels[cite: 131, 132].
* [cite_start]**Consonants > Vowels**: Prints the first 2 unique consonants[cite: 134, 135].
* [cite_start]**Equal Count**: Displays "Vowels and consonants are equal"[cite: 136, 137].
* [cite_start]**Constraint**: The system maintains the original order and avoids duplicate characters[cite: 142].

---

## OOPS Architecture (UC8)
[cite_start]To adhere to the **Single Responsibility Principle** and **Encapsulation**, the logic is separated into specialized classes[cite: 158, 159, 164, 168]:

| Class | Responsibility |
| :--- | :--- |
| `LexicalTwistPuzzle` | [cite_start]Handles Input and Output (User Interaction)[cite: 169]. |
| `LexicalAnalyzer` | [cite_start]Encapsulates all puzzle and transformation logic[cite: 169]. |
| `WordValidator` | [cite_start]Handles input validation and whitespace constraints[cite: 169]. |