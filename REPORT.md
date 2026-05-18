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




AI:
design patterns I have chosen:

singleton - my game configuration put into gameConfig.java (creational instance)
observer - garden.java so players can look at their garden which updates the players plants so it knows the new change (behavioural)
decorator - so I can add different traits to my plants so it can signify different worth for selling in plantTraits.java (structural)
strategy - (behaviour) so enemies can have an attack strategy