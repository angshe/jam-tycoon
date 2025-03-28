# Personal Project Proposal - *Jam Sim*

## Instructions for End User
- First User Story: How to add an X to a Y
    You can add an X by clicking the "Purchase" button to purchase seeds which will automatically add it to your Y, list of growing crops (if you have enough money to buy the crop).
- Second User Story: How to view Y after adding X 
    You can (1) navigate to "Garden" after buying seeds from the store and then clicking "View Current Crops" to see the names of all currently growing crops. 
- Third User Story: How to view a filtered Y after adding X
    (2) You can also sort the crops by if they have been watered or not by clicking view crops, then clicking the button to view all crops that are unwatered.
- The visual component is found on the title screen
- You can save the application by clicking the "Save" button on the main menu
- You can load the application by clicking the "Load" button on the main menu

## What will the application do?
I want to make a point and click game where the player is a farmer who sells jam. The player will have a set amount of days to make a certain amount of money. If they reach this goal they'll progress onto the next week. If they fail the gameplay loop ends. 

They'll be able to farm a variety of crops and use them to create different combination flavours of jam. Multiple types of crops can be selected and you can choose to add more/less sugar, stir more/less, or use higher/lower temp. Depending on the most popular flavours at the time, the player can either choose to sell or store the jam.

There will be different game modes: easy, normal, hard, and freeplay. The amount of money needed for each weekly deadline will be adjusted based on the difficulty, with freeplay having no deadline.

Players can store an arbitrary number of Jam Jar objects.

Characteristics of the jam include the quality, date made, and type of crops used (+ other possible features). Characteristics of the crops include the type of crop, fertilizer used, date harvested, and price. Growing crops will also have a boolean for if they have been watered for the day and a harvest countdown.

## Who will use it?
People who enjoy simple cozy games like Stardew Valley (the main inspiration for this) or Cat Cafe.

## Why is this project of interest to you?
I actually originally had this idea from when I was in grade ten, but I didn't know how to code very well back then so I couldn't actually create it. My interest in casual games hasn't really changed soooo I figured this was a good opportunity to turn my ideas into reality!

## User stories
- As a user, I want to be able to store an arbitrary amount of jam to my jam cellar while preserving the flavour, value, and date created.
- As a user, I want to be able to view my entire inventory of current useable crops, including their harvested date, expiry, quality, and price.
- As a user, I want to be able to view a list of all of my sold jams with their prices and types, as well as my current budget.
- As a user, I want to be able to save a recipe of the current jam after I finish making it. I would need to document the sugar level, mixing intensity, and temperature used.

* New user stories for phase 2
- As a user, I want to be able to retain my inventory when I opt to select the save option from the main menu.
- As a user, I want to be able to choose to load into my last save with my previous inventory from file.

* New user stories for phase 3
- As a user, I want to be able to add crops to my list of crops (X to Y)
- As a user, I want to be able to use a button to see the crops I currently have 
- As a user, I want to be able to press a button to view the current crops I have that are watered
- As a user, I want to be able to load and save the state of the application using buttons

## Phase 4: Task 2
- Thu Mar 27 23:56:27 PDT 2025
- Strawberry seeds added to crops
- Thu Mar 27 23:56:28 PDT 2025
- Blueberry seeds added to crops
- Thu Mar 27 23:56:29 PDT 2025
- Grape seeds added to crops
- Thu Mar 27 23:56:33 PDT 2025
- Watered crops
- Thu Mar 27 23:56:46 PDT 2025
- Loaded file
- Thu Mar 27 23:56:48 PDT 2025
- Saved file

## Phase 4: Task 3
I think if I were to refactor something I would delete JamGame and shift most of the methods over to Inventory and GameState to divide the work between methods more clearly. I'd mainly do this to clean up the program and make it so that I have one less object that I need to call from JamGameApp. The refactoring itself would be pretty easy as I can copy paste most of the methods from JamGame into GameState or Inventory, but I might need to create another class for StoreOperations for any other methods that don't fit super well into GameState or Inventory.

Another possible thing I'd do is I would combine GameState and JamGame (for similar reasons as the last change) but then I would also refactor it so that only JamGame needs to implement Writable. To do this, I could shift the toJson() methods in fruit, inventory, gamestate, and jam all into jamGame. That would tidy up the diagram a bit more and make the cohesion in each class better.