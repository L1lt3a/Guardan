# CS1OP – TEXTGAME REPORT
https://csgitlab.reading.ac.uk/hz006763/cs1op-textgame.git

## Introduction
Guardan is a terminal based text game developed using Java in VScode. The game is called Guardan because you guard your garden from enemies. For context the game is about making your very own garden and protecting them from pests that grew 100x bigger from a virus. These pests are taking over the world and killing most of nature causing chaos and future extinction of the world. It is inspired by global climate challenges and sustainability as nature has been in danger from plastic and environment. Users can buy plants in the shop and get more money from the loot that the enemies (pests) drop; the plants have different traits which can be used and stacked on top of the player's current HP and DMG so they can defeat even stronger enemies. The game is currently in a loop so players can keep going as there isn't a limit of how much money and plants they can get, but they can quit the game on the menu screen that pops up after every action. All player and system interaction is handled through numbered menu choices that are also back up with ASCII art. 

## Planning & design

 ### Project goals
-	Make a fun and interactive text game in terminal that users can play.
-	Have a combat system where enemies drop money and players can use the money to buy plants.
-	Plants should have traits of bonuses so it can increase its relevance and interactivity with the player.
-	Have a shop system.
-	Use Singleton, Observer, and Strategy design patterns in code.
-	Search up how to use Junit and install maven.

When planning the game at first, I knew that it needed the basic player.java, game.java, and enemy.java. I had many ideas of games in my mind so in the first few commits, it will display the foundation code of the player and a different description for the game like having the player start in a bedroom (room.java). But I finally decided to make a game about fighting enemies, protecting your own garden and buying plants that give you different HP and damage boosts. I, then, decided to make the game loop so it would make it easier to continue playing unless the player wants to quit and can have the quit option. The loop would be to explore, fight, earn money, buy plants, get boosts and repeat until you can defeat every single enemy.


### My java files:
-	ArtLoader.java – Should load and display my ASCII art.
-	AttackStrategy.java – interface for enemy attacks (strategy)
-	BasePlants.java – the foundation of plants which has no traits.
-	Enemy.java – foundation of enemy character’s attributes
-	EnemyTypes.java – a factory design pattern to create enemies.
-	gameConfig.java – singleton that holds game stuff like money and garden.
-	GameManager.java – Manages and controls everything of the game.
-	Garden.java – notifies the observer and manages the planted plants.
-	GardenObserver.java – observer interface for garden updates
-	Main.java – This should start the game.
-	PlantDesign.java – the abstract class decorator foundation for plant traits
-	Plants.java – interface for all plant types
-	plantTraits.java – factory design pattern like enemy that creates plants.
-	Player.java – stores player name and health and maybe more in the future
-	Room.java – primarily for rooms but in the future, change to house for future house features.
-	Shop.java – display the flowers for sale and handle the purchases made by players.
-	StrongAttack.java – strong attack strategy for enemies
-	WeakAttack.java - weak attack strategy for enemies

How the game should work:
Game starts and runs, allowing the player to enter their name under the ASCII art of the game title. Then the player can choose a starter plant. Next, the main menu should appear, and player can either explore, view garden and inventory, shop, or look at their balance. Exploring should immediately take them to an enemy where they can either attack or run. If they win the fight, they can earn money which can then be used in shop. Game should loop so after every action, they should always be back at the menu screen where they can choose the basic options again and again. They can then buy plants from shop which can then be planted in the garden after taking it out from your inventory.

Some assumptions and limitations of my game:
o	Game does not support save files 
o	Combat only uses one weapon (anti-pest spray)
o	Combat and inventory systems are very simplified
o	Game loops after killing boss enemy
o	Players should input valid menu choices
o	No limit for money, HP, and DMG

## Design patterns
The design patterns I've used in my coursework are:
-	Singleton (Creational instance) - my game configuration is put into gameConfig.java. 
-	Observer (Behavioural) - Garden.java is implemented so it knows the latest changes and notifies the observers and updates the player's plants.
-	Strategy (behavioural) - So, enemies can have an attack strategy.
-	Decorator (structural) - PlantDesign.java
-	Factory (Creational) – Interfaces for enemy and plants

Singleton- The singleton pattern is used in the development of gameConfig.java because I needed a java file that held all the player’s money, garden, plants in inventory, and the future implementation of house upgrades. I needed one consistent source for these systems and data, so I used singleton’s instance so that it ensures I have only one gameConfig.java. In my code, you will see me get data through singleton when I typed in a lot of “gameConfig.getInstance()” so some of my classes can access the data system. I believe that it is one of my game foundations and is needed to start a system for data in any to most games.
Observer- The observer pattern is used with the java file Garden.java so that when the user plants a plant from their inventory, the garden will automatically notify the observers existing. There is an observer in gameManager.java that will print a message assuring the player that their garden has been updated and their plant is in their garden. The observer pattern is especially useful and important in my game as it is needed to keep the player’s garden updating and notifying.
Strategy- The strategy design pattern is used for enemy attacks as I wanted different attacks for my enemies and wanted them to follow a strategy. Instead of having the attack system all crammed together into one class with many statements, I wanted to use this behavioural design pattern so that the stack types are organised and look cleaner. I planned to add more diverse types of attacks, but I would want to do that in a future development to prove my point of having a better, clean, and separate looking attack strategy types. I placed an interface in AttackSrategy.java with an attack method and have the weak and strong attacks implementing different ranges of damage and then placed the attacks onto the enemy types.
Decorator- The decorator pattern is used for PlantDesign.java and plantTraits.java so that my plants can produce health and damage boosts for the player. Rather than separating the classes for every plant like in strategy when using different enemies, the decorator pattern helped me wrap my basic plants with the proper bonuses for the player and the factory pattern I used for the traits made sure that the player receive the traits when they choose a specific plant.
Factory- Used within enemy types and plant traits.
Benefits:
Having design patterns made my code much easier to add on, for example if I wanted to do future improvements, I could just simply add a new plant through a case in plantTraits.java. As well as, wanting to add more enemies like I did recently (can be seen through commits) can happen through adding more cases in the java file enemy types. Also, the singleton design pattern helped me not develop a complex structure of a system as I could now pull and grab the game systems (gameConfig.java) anywhere with the get instance command. Furthermore, the system can update the garden and plants without having to be directly connected to each other.
Limitations:
I had trouble understanding when I should use a design pattern and where to use it as I really wanted to use decorator to make the implementation of plant traits development simpler but it took time and I had to use AI to explain to me how to use it and where there would be errors or the code not going as I planned it to. Trying to figure out how to wrap one object to another was confusing but I did finally understand how to in the end.
Overall, the quality of structure of my code looks much cleaner and organised as it made the individual classes into smaller ones that made it easier for me to add more characters and objects in my game without affecting the existing code. It also improved my understanding of class relationships and how to make it much easier to implement better future features. 
 

## Analysis of AI Support in Software Development
During the development of my text game, I used Claude AI as a tool to help me understand the concepts of using design patterns in object-oriented programming, as well as errors and how to implement maven and Junit. I wanted to understand how to use and what to use the design patterns for and AI has explained to me how to use it in java. I did not want to ask for an idea of my game because I know that it would be much more fun and better to produce some ideas and genre for the game. 
AI has also been used a lot for figuring out the errors, especially when I needed to run and test my code, but the program rejected it. Claude AI explained to me that the error message comes from a compiling error when it says Class Not Found Exception. When I had to install maven into java, I had a lot of help from AI to also figure out where to put my files and structure out my project as java and maven required specific needs and placements. Again, AI has solved it by sending me maven and java commands to compile and run it smoothly. I wrote the commands as notes down in Main.java. I like to learn through practical work or a demonstration as it is much easier for me, so I also asked ai to give me some YouTube videos that may show an example of how the JUnit and asserts are used. I have linked them down at the bottom of this report. 
In addition, I used Claude to suggest me ideas of the different types of testing I can do for my game, as well as research on how to use my chosen design patterns (e.g. Singleton, Observer, Strategy). 





### Challenges faced
One of my challenges was trying to get Maven in and out of my code and it was very difficult to complete its required structure. The resources folder was automatically placed in the wrong folder when I installed maven and had pom.xml. This caused the ASCII art files to not load when I tried to run my code. I learnt that maven requires the resources to always be in src/main/resources/ specifically or it will not load my art, so I solved it by moving the files to the correct location. I had to use Claude AI to help me figure out how to find my resources folder and place it where it is supposed to be using PowerShell command prompt.
During development, one of my biggest issues with my code was running it as just running it through the top of the screen doesn’t work as the program can’t find my Main.java file. However, my main java file does exist and so I had to use AI to help me figure out how to run my code. In the end, I took note of the maven and java commands I can use to make my game run successfully. 
MAVEN> 
•	To run the code select run button and run project: textgame.
•	mvn exec:java "-Dexec.mainClass=com.example.Main" -e
•	mvn compile exec:java "-Dexec.mainClass=com.example.Main"

JAVA>
•	To run game, do these commands in terminal in order
•	Make sure you are in CS1OP-TEXTGAME e.g. C:\Users\anthp\Downloads\cs1op-textgame
•	Use command: cd cs1op-textgame if not correct project
•	Then paste this to compile: javac src\*.java -d out
•	And this to finally allow the code to run: java -cp "out;resources" Main
Moreover, I had a design pattern challenge where I had to implement decorator in addition to my other chosen design patterns. I didn’t want to keep making separate trait classes for every single piece of my plants, so what I did was use inner classes inside the PlantTraits.java which is a factory design pattern, and it worked out really well for me as it kept every single trait in one java file. 

### The Benefits:
There were many benefits to using AI as a tool to help me build my game such as having efficiency when debugging and correcting errors. I received quite a lot of running and structuring file errors that could have took me a few days and hours of research to figure out how to correct it but AI has helped me understand it on the spot and almost immediately fixed it even without the whole context of the game. AI functioned as an efficient and useful tool that I could learn from, it has helped me understand concepts and topics by explaining it step by step. On top of that, it gives me videos that demonstrates the way to use it in my game. 

### Limitations of AI:
However, since AI doesn’t know the full context and idea of my game, it was slightly confusing to figure out some structuring errors as the AI would give me suggestions of where to put files that it gave as an example. It thought all my main system of combat, garden, and display were in Main.java but it was in my GameManager.java file so, I had to recheck and ask it to explain the solution before I decided what to do before it gives me more errors.

## Testing
I tested the project consistently throughout the whole project development process and I did manual tests and unit tests using Junit and maven. I did a lot of manual testing by running the game after every new code and feature has been implemented which found the first few errors of my code. Running my code was a big issue as I couldn’t just do it by clicking the run button and I had to use ai to give me compiling and running code for both java and maven. Doing multiple manual tests allowed me to make testing my units later much easier as it ensures that the output and print of the game consists of my desired results. If I hadn’t performed consistent manual tests, trying to do Junit tests will be much harder as many errors will come up. My tests were run when I installed maven using the maven structure:
TEST 1
Testing if the HP bonus works and gets added to player’s current HP.

RESULT:
Success, no errors	

TEST 2
Testing to see if players can buy items from the shop without errors.

RESULT:
Success, no errors	

TEST 3
Testing the weak and strong attack ranges for the enemies.

RESULTS:
Failed- miscalculated the range I put in for the attacks	

TEST 3 FIX
Fixing and adjusting the attack ranges for the enemies.

RESULTS:
Success, no errors	

TEST 4
Testing to see if the observer is working correctly and updates the garden.

RESULT:
Success, no errors	

TEST 5
Testing singleton gameConfig.java to see if the instances work.

RESULTS:
Success, no errors	


Other bugs fixed:
-	ASCII art was not printing, used compile command and .class files.
-	Starter plant was not saving to garden because gameConfig.java misplaced code.
-	Main class not found was solved by asking AI to give me compile and run commands.
-	Resource folder was in the wrong place, solved by moving files.

## Future improvements
Currently, I am using player.java for the name only and not for the damage and health and other properties but that will be one of my future developments and improvements as it will be good to add a health system with healing where you can control the player in player.java than in startCombat() in gameManager.java. I also intend to add a house system where you can upgrade your houses and that can get you different traits and items. In addition to my future improvements, I want to add more enemies and maybe stages to these enemies so there’s a bigger variety to make my game interesting. I was also suggested by my friend who I let test the game to add consequences if the player dies to the enemy like losing a certain amount of money. I think adding a medium strong attack will be useful for making a wider range of enemies. I should also add a code which allows java to read what the player's type in terminal and still be able to do the commands- when planting a plant, the player will need to type in the plant from their inventory exactly how it is or the program will not be able to read it and print an error message instead, so I need to program it so that players can type in the plant's name despite being in capital letters or not.
o	Save system
o	Add damage and health in player.java instead
o	Have house features where you can have different houses and bigger boosts
o	Consequences when player dies to enemy
o	Allow players to type plants in capital or lowercase letters without the system rejecting it
o	Wider range of enemies and flowers
o	Weapons 
o	ASCII art for enemies 
o	Customise player




## Conclusion
Throughout this project, I learnt how to have fun and create a whole game using java and what I have been learning through all the PC lessons. I used my practical project as a foundation base of what I know in object-oriented programming and it’s why I have similar names for the characters in both projects. I found that design patterns make it much easier to code out my game. Learning how to use design patterns has increased my knowledge in Java and it made me understand the different class relationships. I also found out how to install and use maven to test out my codes, and although that it is quite complex to do, I can now confidently do it again in future projects.
Guardan has been developed to a good early version of my adventure game as it features a working game loop with a combat system, shop, garden, and plants with bonus traits system. I had to implement a handful amount of design patterns- singleton, observer, decorator, factory, and strategy which allowed me to make my code much cleaner and easier to understand. So what went well was structuring the project and understanding what kind of files should go where like txt files go to resources and how to connect them all together so that they can run. However, what could be improved is probably the combat system as it is very simple and I think I should add more weapons and different kinds of attacks. Also, I think there should be a save system to the game, but I haven’t learnt how to make that just yet.
Overall, the project is extremely helpful as it gave me experience on how to make a game in terminal and I hope to learn how to make a moving 2D game in the terminal or a game with a user interface design. I like the creativity put into this as I had a lot of freedom to code what I would want to be in the game. 
Ethical and Legal Considerations
Regarding AI tools (Claude):
I have used Claude AI as a tool to help me understand concepts and how to make my code, I create all design and code. I understand the game I have created, and I can maintain and use this again in the future for better projects. I used AI to help me fix errors and problems that have occurred in my design. AI is not very dependable as it takes data from its training and other online sources. Any code produced by AI may not be entirely reliable as it is taken from online sources which means that it may not be best for all situations.
My game cannot save data yet and does not store any data related to the players. No data will be stored, inputting the player’s name is temporary as the game stores it until the player quits. The data will not be going anywhere, nor sent to other third parties and so there are no GDPR concerns in my project.
Other:
Since this is a terminal based game, it cannot be accessible for those with visual impairments but can be accessed by anybody else. Misuse of AI will cause many errors and the program will not make sense or work properly, also leading to consequences in academic integrity.

## Tech used
o	Claude AI
o	GitLab
o	Git
o	Maven
o	Java
o	VScode 
o	Command Prompt

## Credits/ References

•	Mintype (2022). How to DELAY CODE in Java | (simple & easy). [online] YouTube. Available at: https://www.youtube.com/watch?v=tb_-WVfGpbA [Accessed 22 May 2026].
 (For Delaying messages)
•	Mintype (2024). HashMaps in JAVA | (simple & easy). [online] YouTube. Available at: https://www.youtube.com/watch?v=O5kcoOOFXlo [Accessed 22 May 2026].
(HashMap)
•	www.youtube.com. (n.d.). Java switch ⬇【4 minutes】. [online] Available at: https://www.youtube.com/watch?v=Om3qzMoaIUo.
 (Switch)
•	Bro Code (2020). Java random numbers 🎲 【4 minutes】. [online] YouTube. Available at: https://www.youtube.com/watch?v=VMZLPl16P5c.
(Random) 
•	Geekific (2021). The Observer Pattern Explained and Implemented in Java | Behavioral Design Patterns | Geekific. [online] YouTube. Available at: https://www.youtube.com/watch?v=-oLDJ2dbadA.
 (Observer)
•	Image to ASCII: Free ASCII Art Converter. (n.d.). Image to ASCII: Free ASCII Art Converter. [online] Available at: https://www.asciiart.eu/image-to-ascii.
(ASCII art) 
•	Youtu.be. (2026). Available at: https://youtu.be/lPHjo3EWeGA?si=lYpJbnRatZKLXwbf [Accessed 22 May 2026].
(Assertions) 
