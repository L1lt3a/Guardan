### CS1OP-TextGame

# GUARDEN

----------------------------------------------------------------------------------------------------
## BRIEF DESCRIPTION

This is a text game played only in the terminal. For context the game is about making your very own garden and protecting them from pests that grew 100x bigger from a virus. These pests are taking over the world and killing most of nature causing chaos and future extinction of the world. It is inspired by global climate challenges and sustainability as nature has been in danger from the plastic and enviorment. Users can buy plants in the shop and get more money from the loot that the enemies (pests) drop; the plants have different traits which can be used and stacked on top of the player's current HP and DMG so they can defeat even stronger enemies. The game is currently in a loop so players can keep going as there isn't a limit of how much money and plants they can get, but they can quit the game in the menu screen that pops up after every action. 


## FEATURES

- Name the player
- Shop system
- Own a garden
- Plants traits and have HP & DMG boost
- Attack enemies
- Money system (you get currency from enemies)
- ASCII art Title screen and Quit screen
- Inventory system


## RULES/ HOW TO RUN IT

Ensure that the player is on the project file cs1op-textgame- if not, type cd cs1op-textgame in terminal. Then continue in terminal typing out  javac src\*.java -d out  (exactly how it is) and wait for it to compile. After compiling, start the game by typing out:  java -cp "out;resources" Main  

Since it is a looped game, there are no specific commands as the menu screen will always pop back up. Players will be able to run the code and follow the rule: typing in the number assigned to the option of action they can take unless the system says otherwise (which is when the player wants to plant a specific plant in their inventory, they will need to type the ame of the plant specifically letter by letter).


## ASSUMPTIONS

- Game does not support save files 
- Combat only uses one weapon (anti-pest spray)
- Combat and inventory systems are very simplified
- Game loops after killing boss enemy
- Player should input valid menu choices
- No limit for money, HP, and DMG

### Made by Anthea Gayle Padilla

