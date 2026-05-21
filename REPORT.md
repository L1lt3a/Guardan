https://csgitlab.reading.ac.uk/hz006763/cs1op-textgame.git 

DEVELOPMENT OF MY TEXT GAME:

I will need to make a game that is interactable through the terminal panel in VS code. 

The context of the game:


PLAN:
have loading screen facts:  did u know that taking 10-15 min walks in nature is good for your mental well-being?
                            did u know that ......
    climate change facts
    flower facts
    gardening facts
    bees facts

add game title in resources 


Currently, I am using player.java for the name only and not for the damage and health and other properties but that will be one of my future developments and improvemtns as it will be good to add a health system with healing where you can control the player in player.java than in startCombat() in gameManager.java. I also intend to add a house system where you can upgrade your houses and that can get you different traits and items. In addition to my future improvements, I want to add more enemies and maybe stages to these enemies so theres a bigger variety to make my game interestong. I was also suggested by my friend who I let test the gme to add a concequence if the player dies to the enemy like loosing a certain amount of money. I think adding a medium strong attack will be useful for making a wider range of enemies. I should also add a code which allows java to read what the player's type in terminal and still be able to do the commands- when planting a plant, the player will need to type in the plant from their inventory exactly how it is or the program will not be able to read it and print an error message instead, so I need to programit so that players can type in the plant's name despite being in capital letters or not.

AI: 


design patterns I have chosen:

singleton - my game configuration put into gameConfig.java (creational instance)
observer - garden.java so players can look at their garden which updates the players plants so it knows the new change (behavioural)
strategy - (behaviour) so enemies can have an attack strategy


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
- https://youtu.be/lPHjo3EWeGA?si=lYpJbnRatZKLXwbf Assertions JUnit
