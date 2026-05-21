# CS1OP-TextGame
----------------------------------------------------------------------------------------------------
## BRIEF DESCRIPTION

This is a text game played only in the terminal. For context the game is about making your very own garden and protecting them from pests that grew 100x bigger from a virus. These pests are taking over the world and killing most of nature causing chaos and fututre extinction of the world. It is inspired by global climate challenges and sustainability as nature has been in danger from the plastic and enviroment. Users can buy plants in the shop and get more money from the loot that the enemies (pests) drop; the plants have different traits which can be used and stacked on top of the player's current HP and DMG so they can defeat even stronger enemies. The game is currently in a loop so players can keep going as there isn't a limit of how much money and plants they can get, but they can quit the game in the menu screen that pops up after every action. 


## FEATURES

Entering name, 


## RULES/ HOW TO RUN IT

Ensure that the player is on the project file cs1op-textgame- if not, type cd cs1op-textgame in terminal. Then continue in terminal typing out  javac src\*.java -d out  (exactly how it is) and wait for it to compile. After compiling, start the game by typing out:  java -cp "out;resources" Main  

Since it is a looped game, there are no specific commands as the menu screen will always pop back up. Players will be able to run the code and follow the rule: typing in the number assigned to the option of action they can take unless the system says otherwise (which is when the player wants to plant a specific plant in their inventory, they will need to type the ame of the plant specifically letter by letter).


## ASSUMPTIONS



## TECH USED

- Claude AI
- GitLab
- Git
- Maven
- Java
- VScode 
- Command Prompt


## PROJECT STRUCTURE

CS1OP-TextGame/<br>
├── src/<br>
│ ├── Main.java<br>
│ ├── GameManager.java<br>
│ ├── Player.java<br>
│ ├── [other java files]<br>
├── resources/<br>
│ ├── [my txt files for ASCII art]<br>
├── tests/<br>
│ ├── [Unit test files]<br>
├── README.md<br>
├── REPORT.md<br>
└── .gitignore<br>


## DESIGN PATTERNS

The design patterns I've used in my coursework are:
- Singleton (Creational instance) - my game configuration put into gameConfig.java. 
- Observer (Behavioural) - Garden.java is implemenented so it knows the new changes and notifies the observers and updates the player's plants.
- Strategy (Behaviour) - So enemies can have an attack strategy.


## TESTING



## AI USAGE

I used Claude AI to help me figure out why my code was giving out errors whilst trying to run, what kinds of testing I should use and do for my game, as well as research on how to use my chosen design patterns (Singleton, Observer, Strategy).


## CREDITS/ REFERENCES

- https://www.youtube.com/watch?v=tb_-WVfGpbA For Dlaying messages
- https://www.youtube.com/watch?v=O5kcoOOFXlo Hashmaps
- https://www.youtube.com/watch?v=Om3qzMoaIUo Switch
- https://www.youtube.com/watch?v=VMZLPl16P5c Random 
- https://www.youtube.com/watch?v=-oLDJ2dbadA Observer
- https://www.asciiart.eu/image-to-ascii ASCII art 




