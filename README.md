# Alice's Adventures in Wonderland Refactoring Assignment
<p>This codebase is originally from a course C++ for Programmers taken at Athabasca University.
I wrote this code in C++ and I began this assignment by translating my code into Java. 
I chose to translate this code to Java for this project because I wanted to make improvements 
to my game and I feel more comfortable writing unit test in JUnit. I also have some more familiarity with 
data structures in Java than in C++. </p>

## Refactoring 1: Encapsulate Field and Encapsulate Collection
#### SHA: 4397b92625f45d0306be1a3d6a3fec2a16721330
#### Branch: refactoring-1-encapsulate-field
#### Classes Affected: Action.java

<p> The code that was modified was a series of global variables and collections, lines 13-33. They were originally made as default package-private, 
without an access modifier of private and without getters and setters which violated field encapsulation principles. The refactoring
took place in the Action.java file and consisted of 14 global variables being changed from package-private to private as they do not
need to be modified outside the Action class. </p>

<p> The bad code smell that was identified was "Data Class" (https://refactoring.guru/encapsulate-field) as mentioned on 
Refactoring Guru. The code original had private-package access to each of the global variables, but following the steps on 
Refactoring Guru, I was able to resolve the encapsulation violation. The biggest concern was having variables and collections 
that could be accessed outside the Action class that may be altered unintentionally. </p>

<p> The refactoring technique that was applied was "Encapsulate Field" and "Encapsulate Collections" in the category of "Organizing Data" 
(https://refactoring.guru/encapsulate-field).
Refactoring steps for Encapsulate Field from Refactoring Guru:

1. Create a getter and setter for the field. 
2. Find all invocations of the field. Replace receipt of the field value with the getter, and replace setting of new field values with the setter.
3. After all field invocations have been replaced, make the field private.

Refactoring steps for Encapsulate Collection from Refactoring Guru:
1. Create methods for adding and deleting collection elements. They must accept collection elements in their parameters.
2. Assign an empty collection to the field as the initial value if this isn’t done in the class constructor.
3. Find the calls of the collection field setter. Change the setter so that it uses operations for adding and deleting elements, 
or make these operations call client code.
4. Note that setters can be used only to replace all collection elements with other ones. Therefore, it may be advisable to change 
the setter name (Rename Method) to replace.
5. Find all calls of the collection getter after which the collection is changed. Change the code so that it uses your new methods 
for adding and deleting elements from the collection.
6. Change the getter so that it returns a read-only representation of the collection.
7.  Inspect the client code that uses the collection for code that would look better inside of the collection class itself.
</p>

<p> The resulting code remained in the Action.java class, however may be moved in subsequent refactorings. The code changed resulted in the 
global variables in lines 13-33 to all become private, following encapsulation principles from OOP.  Getters and setters were added in lines 61-66
and lines 79-82. All the changes to access happened in commit 4397b926, due to the simplicity of this refactor multiple 
commits were not required. Access to the variables using the get and set methods were implemented, throughout the class whenever they were accessed, if
a getter was needed more than a couple of times within a function, a local variable was created so it was only called once within that method
to prevent a large de-optimization in time complexity from occurring, it is a small program however so it's not much of a concern. </p>

<p> SHA: 4397b926 </p>

```java 
    // Example from Action.java of variables that were changed from public to private
    private int counter = 0;
    private boolean win = false, lampIsOn = false, hatIsOn = false, locationChanged = false;
    private boolean door1Locked = true, door2Locked = true;
    private boolean receivedSpecialMessage = false;

    public boolean getHatIsOn() { return this.hatIsOn; }
    public boolean getDoor1Locked() { return this.door1Locked; }
    public boolean getDoor2Locked() { return this.door2Locked; }
    public boolean getReceivedSpecialMessage() { return this.receivedSpecialMessage; }
    public int getCounter() { return this.counter; }
    public Set<String> getAchievements() { return this.achievements; }
```

<p> SHA: 4397b926 </p>

```java 
class Action {
    // Example from Action.java part of a function that was changed
    public void wearHat(String itemName) {
        if (playerInventory.hasItem(allItems.get(itemName)) && allItems.get(itemName).isWearable()) {
            if (getHatIsOn()) {
                System.out.println("You are already wearing the hat.");
            } else {
                playerInventory.removeItem(allItems.get(itemName), "drop");
                if (hatIsOn && !playerInventory.isFull()) {
                    playerInventory.addItem(allItems.get(itemName));
                    System.out.println("You take off the hat and put it in your inventory.");
                }
            }
        }
    }
}

```

<p> Junit tests were created for the getters and setters, as well as attempts to directly access and modify the private variables. Setters were tested
with both valid and invalid data to ensure that the code was functioning as expected and no new bugs were introduced. </p>

<p> The code better follows OOP, and also has better security because there is less room for error or unauthorized access to the variables 
that were previously package-private as they have been updated to be private. The access modifier supports the principle of encapsulation which
is a key principle in object-oriented programming and requires that the variables be accessed and modified with more intention and restrictions. </p>

<p> Another refactoring I noticed while changing the modifier access was there was unnecessary use of ArrayList, when set would have been 
more suitable due to needing all unique values. I tried to search in the Refactoring Guru website and the Fowler text for the code smell, and the closest one I could find was 
under the same section "Organizing Data" and it was "Encapsulate Collection". While this might not entirely match the bad code smell, 
it is a refactoring that would improve the code in terms of preventing accidental duplicate values in a List when all values should be unique. 
This happened when changing the code from C++ to Java, in C++ the code was Vectors\< String, String\> which while changing to Java, it seemed fitting to use ArrayList. However, 
because it is a list of Locations in the game that must contain unique values, this does not seem so fitting. </p>

## Refactoring 2: Encapsulate Collection 
#### SHA: b265edbe18724acacee19aaa817bc22f437a7be2, 76496ec41474c728a18a5488e9efb5326ffed55d
#### Branch: refactoring-2-encapsulate-collection
#### Classes Affected: Game.java
<p> The code that was altered for this refactoring was in Game.java and Action.java. The hashmaps for all characters, all 
items, and all locations were changed to Sets in Action.java. All these hashmaps were global variables in both Action.java and Game.java. 
Which makes me realize that I have duplicated code... Anyway, back to this refactoring, the code changed was primarily in Game.java and 
line 36 in Action.java. In Game.java Changes were lines 152, 158 plus references and line 14 SHA: b265edbe.  </p>

<p> The reason I needed to change these was because it was not a good use of an ArrayList, as the Sets need to be unique values, so to avoid 
duplications of objects, it was better to use the Set data structure to avoid mistakes that could occur. Additionally, there was no 
scenario where the objects were being accessed through the Sets via index, which is a reason to use an ArrayList but unnecessary in this instance.
Storing the locations as sets follows OOP principles and prevents unnecessary mistakes, duplications and overall provides a better
idea of what the objects are being used for and indicates to others that they must be unique. The bad code smell that most closely 
matches the issue of having an Array where a Set was more appropriate is "Data Class". While this might not exactly match, I wasn't able 
to find a closer one. (https://refactoring.guru/smells/data-class). Overall this change prevents unnecessary mistakes and adds to the 
modularity and encapsulation of the code.</p>

<p> The refactoring that was applied was from "Organizing Data" called "Encapsulate Collection". While it wasn't an exact match it was fairly similar.
The steps followed were similar to the steps on refactoring guru (https://refactoring.guru/encapsulate-collection):

1. Create methods for adding and deleting collection elements. They must accept collection elements in their parameters.
2. Assign an empty collection to the field as the initial value if this isn’t done in the class constructor.
3. Find the calls of the collection field setter. Change the setter so that it uses operations for adding and deleting elements, 
or make these operations call client code.
4. Note that setters can be used only to replace all collection elements with other ones. Therefore, it may be advisable to change 
the setter name (Rename Method) to replace.
5. Find all calls of the collection getter after which the collection is changed. Change the code so that it uses your new methods 
for adding and deleting elements from the collection.
6. Change the getter so that it returns a read-only representation of the collection.
7. Inspect the client code that uses the collection for code that would look better inside of the collection class itself.

However, there were some differences, as each of the getters, and setters/add/remove functions already existed, this might've been
more of a "Renaming" refactor, because I mainly renamed the ArrayList -> Set, which is a change to a more appropriate data structure,
but with both data structures being so similar, I didn't have to introduce any new methods and way able to leave almost all code the same
aside from a few lines mentioned above. </p>

<p> SHA: b265edbe </p>

```java 
    // Example of the changes made for replacing ArrayList with Set
    private Set<Location> locations = new HashSet<>();
```

<p> The code changes in each file was more of a renaming than a large change. The reason I think it can be considered more of a remaining is 
because there was no added lines of code, ArrayList was replaced with Set and the necessary constructors HashSet were also introduced. 
The lines of code changed were in Game.java, Action.java and ActionTest.java. SHA: b265edbe,76496ec4 </p>

<p> The test cases for this code mostly existed already, however new test cases were added, such as duplicated objects as this is a key
difference between ArrayLists and Sets. </p>

<p> The code is better structured after refactoring because it is clear now that there is not able to be duplicate values for specific fields
that have been refactored from ArrayLists to Sets. This prevents accidental duplications that can lead to errors or incorrect information.
This also shows the programmer that is reading the code that the values must be unique. </p>

<p> Through doing this refactoring, I noticed the duplicated code which I think will lead to an extracted Validator class and potentially a GameState
class. The reason I noticed this was because there were multiple maps that were being used for looking up values in different classes, and this seemed
unecessary, I think the changes I made in commit b265edbe will end up in a validator class. </p>

## Refactoring 3: Extract Method
#### SHA: fa41b1c9348cc833150f65e10ba65aa1e2c6fd8f
#### Branch: refactoring-3-extract-method
#### Classes Affected: Action.java, ActionTest.java

<p> The code in Action.java was altered, specifically the method movePlayer() (lines 110-153). This method not only moves the player, 
but it also checks if the player met the winning conditions and also checks if the location exists and if it's a valid move and updates 
current location to the next location. </p>

<p> This issue falls under the "bad code smell" of Long Method (https://refactoring.guru/smells/long-method). The reason is this method contains 
too many lines of code. On Refactoring Guru they mention any method over ten lines of code may need to be reassessed 👀 (maybe don't count the length 
of my methods). This means the method name will be more associated with what the method does, it will be easier to maintain as it won't be doing so many
different tasks, and hopefully after the refactoring it will even be ✨testable✨. </p>

<p> The refactoring that was applied was "Extract Method" found under "Composing Methods" (https://refactoring.guru/extract-method). 
I followed the steps provided on Refactoring Guru (https://refactoring.guru/extract-method):

1. Create a new method and name it in a way that makes its purpose self-evident.
2. Copy the relevant code fragment to your new method. Delete the fragment from its old location and put a call for the new method there instead.
3. Find all variables used in this code fragment. If they’re declared inside the fragment and not used outside of it, simply leave them 
unchanged—they’ll become local variables for the new method.
4. If the variables are declared prior to the code that you’re extracting, you will need to pass these variables to the parameters of your 
new method in order to use the values previously contained in them. Sometimes it’s easier to get rid of these variables by resorting to Replace Temp with Query.
5. If you see that a local variable changes in your extracted code in some way, this may mean that this changed value will be needed later in your main method. 
Double-check! And if this is indeed the case, return the value of this variable to the main method to keep everything functioning.

Overall, the changes led to a simpler code that is more maintainable, and different tasks are more isolated and modular which aligns with object-oriented programming.
</p>

<p> The resulting code can be found in Action.java in lines 110- 162. The changes resulted in the creation of two new methods and the movePlayer method 
calls the two new method, each of the methods are now about 10 lines in length. 

Original: </p>
```java 
    // moves the player based on the command they enter
    public void movePlayer(String direction)
    {
        if (currentLocation.hasExit(direction))
        {
            String nextLocationName = currentLocation.getExit(direction);

            if (nextLocationName.equals("Rabbit Hole") && allLocations.containsKey(nextLocationName))
            {
                currentLocation = allLocations.get(nextLocationName);
                currentLocation.displayDescription();

                autoTransitionTo(allLocations.get("Room Full of Doors"));
                return;
            }

            // special case of winning the game
            if (currentLocation.getName().equals("Return to Above Ground") && nextLocationName.equals("Riverbank"))
            {
                if (playerInventory.hasItem(allItems.get("gold key")))
                {
                    playerWins();
                    System.out.println("""
                            You rub your eyes, was it really that dark down there. \
                            You crawl up through the small tunnel and breathe the fresh air, \
                            feel the warm sunlight and jump for joy! You find yourself back on \
                            the riverbank. That wasn't just a dream, was it?
                            """);
                    return;
                }
            }
            
            // if the location exists
            if (allLocations.containsKey(nextLocationName)) {
                currentLocation = allLocations.get(nextLocationName);
                currentLocation.displayDescription();
                setLocationChanged(true);
            } else {
                System.out.println("The destination '" + nextLocationName + "' does not exist!");
                setLocationChanged(false);
            }
        } else {
            System.out.println("You can't go that way.");
        }
    }
```
<p> Refactored: </p>

```java 
   // moves the player based on the command they enter
    public void movePlayer(String direction)
    {
        String nextLocationName = currentLocation.getExit(direction);

        if (!currentLocation.hasExit(direction)) {
            System.out.println("You can't go that way.");
            return;
        }

        if (checkWinCondition(nextLocationName)) {
            return;
        }

        updateLocation(nextLocationName);
    }

    private boolean checkWinCondition(String nextLocationName) {
        // special case of winning the game
        if (currentLocation.getName().equals("Return to Above Ground") && nextLocationName.equals("Riverbank"))
        {
            if (playerInventory.hasItem(allItems.get("gold key")))
            {
                playerWins();
                System.out.println("""
                            You rub your eyes, was it really that dark down there. \
                            You crawl up through the small tunnel and breathe the fresh air, \
                            feel the warm sunlight and jump for joy! You find yourself back on \
                            the riverbank. That wasn't just a dream, was it?
                            """);
                return true;
            }
        }
        return false;
    }

    private void updateLocation(String nextLocationName) {
        if (allLocations.containsKey(nextLocationName))
        {
            if (nextLocationName.equals("Rabbit Hole")) {
                autoTransitionTo(allLocations.get("Room Full of Doors"));
            }
            currentLocation = allLocations.get(nextLocationName);
            currentLocation.displayDescription();
            setLocationChanged(true);
        }
         else {
            System.out.println("The destination '" + nextLocationName + "' does not exist!");
            setLocationChanged(false);
        }

    }
```
<p> The code was tested with junit tests that were created to check that each function still preformed the task that it needed to. 
With the code being more modular and the methods being responsible for a single thing, it became easier to test as I needed to test 
each of the 3 methods a few times each whereas before the refactoring, I didn't know where to start. The test cases for methods where 
there is a clear goal and single use are much easier to write and manage. </p>

<p> The code is better structured because it more closely aligns with good programming practices of having each method be responsible for 
one task, and also it's easier to read and understand as the task, movePlayer() only was descriptive of moving a player and not 
checking a win condition and updating the current location. "Having good method names is the best documentation" (quote fromm Prof Hudson's slides).
The code is easier to understand and the methods are short and responsible for 1 task each, which makes the code more modular and easier
to maintain. </p>

<p> While refactoring this block of code, I started to notice that a lot of my methods were long with nested conditionals and yes, this 
refactoring definitely enables further refactorings. I think that I noticed many things that I didn't previously notice, like functions taking
on many tasks, and classes doing more than one thing. </p>

## Large Refactoring 1: Extract Class 
#### SHA: be77e731, d2a1d523
#### Branch: large-refactoring-1-extract-class
#### Classes Affected: Game.java, GameState.java

<p> The code in Game.java was altered, a lot of it was extracted to a new class, GameState.java. The code altered was originally found in 
Game.java (SHA: be77e731), then further changes occurred to make the methods work the same way they did in Game.java in GameState.java 
(SHA: d2a1d523). </p>

<p> The "bad code smell" that was detected was "Large Class" (https://refactoring.guru/smells/large-class). As I went through the code
I noticed that this "bad code smell" appeared in several classes and while writing test cases it became even more apparent. The 
Game.java class both instantiated/ended the game, and also controlled game state while the game was running. While this might be ok in 
some instances, the class was quite large. The Game.java class took on a couple separate roles, in instantiating the game world, and 
assigning the start location. </p>

<p> The refactoring that was applied was "Extract Class" (https://refactoring.guru/extract-class). My rough steps were to create a new class 
and remove all the code by copy/pasting into a new class if it dealt with the game state. After this, I went through all the errors and resolved 
them ensuring that the methods were being accessed correctly. I also set up a unidirectional relationship where gameState was instantiated in 
Game.java.

How to Refactor from Refactoring Guru: 
1. Before starting, decide on how exactly you want to split up the responsibilities of the class.
2. Create a new class to contain the relevant functionality.
3. Create a relationship between the old class and the new one. Optimally, this relationship is unidirectional; this allows 
reusing the second class without any issues. Nonetheless, if you think that a two-way relationship is necessary, this can 
always be set up. 
4. Use Move Field and Move Method for each field and method that you have decided to move to the new class. For methods, start
with private ones in order to reduce the risk of making a large number of errors. Try to relocate just a little bit at a time 
and test the results after each move, in order to avoid a pileup of error-fixing at the very end. 
5. After you’re done moving, take one more look at the resulting classes. An old class with changed responsibilities may be 
renamed for increased clarity. Check again to see whether you can get rid of two-way class relationships, if any are present.
6. Also give thought to accessibility to the new class from the outside. You can hide the class from the client entirely by 
making it private, managing it via the fields from the old class. Alternatively, you can make it a public one by allowing the 
client to change values directly. Your decision here depends on how safe it’s for the behavior of the old class when unexpected 
direct changes are made to the values in the new class.
</p>

<p> All the code in the GameState class is a result of the refactoring, the code in Game.java was slightly modified to  access GameState
rather than directly call the necessary methods. There was also less coupling required between Game.java and Action.java as when a change in 
state occurred through an Action, GameState.java handled the call to Action and Game.java no longer required an instance of Action.</p>

<p> How GameState is being used in Game.java (d2a1d523):</p>

```java
    public void endGame(String quit_word) {
        // if the quit word is exit or q, then double check that the user wants to exit the game rather than an area within the game
        // easy to accidentally press q when going for w and also maybe confusing to have exit when there's exits in the game
        if (gameState.getIsRunning() && quit_word.equals("exit")) {
            System.out.println(
                    "You are about to quit the game. Enter 'yes', 'q', 'y' or 'quit' to "
                            + "confirm or anything else to continue playing.\n> ");
            String input = scanner.nextLine();

            if (control.confirmQuitGame(input)) {
               gameState.setIsRunning(false);
                gameState.getAction().displayAchievements();
                System.out.println("The end!");
                scanner.close();
            }
            else {
                System.out.println("... resuming game play ...");
            }
        }
        else {
            gameState.setIsRunning(false);
            gameState.getAction().displayAchievements();
            System.out.println("The end!");
            scanner.close();
        }
    }
```

<p> The code was tested by junit test created for the new class GameState and also by moving current tests for Game into GameStateTest and 
adapting them to work with the new class. Additionally, from GameTest.java, tests were added to ensure that the code properly functioned when 
referencing and instantiating GameState and the functionality of the program remained the same. </p>

<p> The code is better structured after refactoring because the Game.java class more closely follows OOP principle by being responsible 
for handling starting/ending the game, and now there is a manager for the state of the game which handles the second task which Game.java
had previously been responsible for. This allowed for a shorter Game.java method which made testing and readability better and easier. </p>

<p> This refactoring suggests that there could be other classes with similar issues, specifically the Action.java class seemed to be taking on 
more than one thing, and it is possible that more of the code in Action.java could be moved to the action command classes to enhance the modularity
of the code. It is already becoming more testable in many ways through shorter classes, more modular structure and single use methods. The class extraction
did leave me thinking that there is a possibility for another class, which would be a Validator class to handle input validation which is currently 
happening in both action, game, control and possibly gameState now. </p>

## Large Refactoring 2: 
#### SHA: c8b5b8fe, 5df49516, 36fc40e4,  0a26a170, 4ac5c5dd, 39e1961d, 4808fed2, 6281df23, 6a2565d7
#### Branch: large-refactoring-2-conditional-to-polymorphism
#### Classes Affected: 
- Action.java
- FollowCharacterCommand.java
- TalkToCharacterCommand.java
- DisplayInventoryCommand.java
- HelpCommand.java
- DropItemCommand.java
- EatItemCommand.java
- InspectItemCommand.java
- TakeItemCommand.java
- UseItemCommand.java
- WearItemCommand.java
- Command.java

<p> The classes listed above under classes affected is a list of all the files that were changed during this refactoring. While
many files have been changed, the class that already existed that was changed was Action.java, the change primarily took place in the 
method doAction() which was a really long conditional that needed to be refactored into a class. The interface that was extracted 
was Command.java and using the interface, I was able to create a number of Action Command classes that implemented it. </p>

<p> The "bad code smell" that needed to be addressed was switch statements (https://refactoring.guru/smells/switch-statements). 
Even though it wasn't primarily a switch statement it was a very, very, very long conditional. The conditional worked similarly to a 
switch statement with each if block using if value == "action", then {}, and so on, for many different actions. The if statement 
was so long it was difficult to see which branches addressed what and if any cases were missed or being incorrectly accessed. </p>

<p> The refactoring that was applied was "Replace Conditional with Polymorphism" (https://refactoring.guru/replace-conditional-with-polymorphism). 
This was quite fitting because each command could use a command interface with the execute method tailored to its needs. Then, each command was 
placed into a hash map where it could be called in a short and sweet if statement with 4 branches, each representing 1 type of command class that 
could be called. With this new change, the code became much easier to understand, I was able to read and fully understand the if statement without 
getting lost in nested conditions. 

Refactoring Steps from Refactoring Guru:
1. If the conditional is in a method that performs other actions as well, perform Extract Method.
2. For each hierarchy subclass, redefine the method that contains the conditional and copy the code of the 
corresponding conditional branch to that location.
3. Delete this branch from the conditional.
4. Repeat replacement until the conditional is empty. Then delete the conditional and declare the method abstract.
</p>

<p> The resulting code was a series of new classes and a huge change to the Action.java method doAction().</p>

<p> Code before refactoring (SHA: 6a2565d7): </p>

```java
    public void doAction(ArrayList<String> actionWords) {
        if ((getCurrentLocation().hasItem(actionWords.get(1))) && actionWords.size() > 1) {
            Item item = allItems.get(actionWords.get(1));
            if ((actionWords.get(0).equals("read") || actionWords.get(0).equals("inspect"))) {
                addAchievement(item.getAchievement());
                System.out.println(item.getDescription());
            } else if (actionWords.get(0).equals("take") || actionWords.get(0).equals("pick")) {
                takeItem(item);
                if (!actionWords.get(1).equals("hat") && !actionWords.get(1).equals("flamingo")) {
                    addAchievement(item.getAchievement());
                }
            } else if ((actionWords.get(0).equals("turn on") || actionWords.get(0).equals("turn off")) && getCurrentLocation().hasItem("lamp")) {
                if (lampIsOn && actionWords.getFirst().equals("turn on")) {
                    System.out.println("The lamp is already on!");
                } else if (!lampIsOn && actionWords.get(0).equals("turn off")) {
                    System.out.println("The lamp is already off!");
                } else {
                    toggleLight();
                    System.out.println("The lamp " + (lampIsOn ? " is now ON." : " is now OFF."));
                }
            }
        } else if (actionWords.get(0).equals("inventory") || actionWords.get(0).equals("i")) {
            playerInventory.displayInventory();
        } else if (actionWords.get(0).equals("help") || actionWords.get(0).equals("h")) {
            displayHelp();
        } else if (actionWords.size() == 1) {
            System.out.println("You need to enter an item after " + actionWords.get(0) + " to " + actionWords.get(0) + " it.");
        } else if (actionWords.get(0).equals("use") || actionWords.get(0).equals("wear") || actionWords.get(0).equals("take off")) {
            if (actionWords.get(1).equals("flamingo")) {
                useFlamingo(actionWords.get(1));
            } else if (actionWords.get(1).equals("hat")) {
                switch (actionWords.get(0)) {
                    case "wear" -> {
                        if (!getHatIsOn()) {
                            wearHat(actionWords.get(1));
                        }
                    }
                    case "take off" -> {
                        if (getHatIsOn()) {
                            takeOffHat(actionWords.get(1));
                        }
                    }
                    case "use" -> {
                        if (getHatIsOn()) {
                            takeOffHat(actionWords.get(1));
                        } else {
                            wearHat(actionWords.get(1));
                        }
                    }
                }
            } else if (actionWords.size() > 2 && actionWords.get(1).equals("gold") && actionWords.get(2).equals("key")) {
                useKey("gold key");
            }
        } else if (actionWords.get(0).equals("eat")) {
            if (allItems.get(actionWords.get(1)).isEdible()) {
                eatItem(actionWords.get(1));
            }
            else {
                System.out.println("You can't eat " + actionWords.get(1) + "!");
            }
        } else if (actionWords.get(0).equals("talk to")) {
            talkToCharacter(actionWords.get(1));
        } else if (actionWords.get(0).equals("drop")) {
            dropItem(actionWords.get(1));
        } else if (actionWords.get(0).equals("follow")) {
            followCharacter(actionWords.get(0), actionWords.get(1));
        } else if (!getCurrentLocation().hasItem(actionWords.get(1)) && actionWords.size() == 2) {
            System.out.println("There is no " + actionWords.get(1) + " in " + getCurrentLocation().getName() + ".");
        } else {
            System.out.println("Cannot ");
            System.out.println("Cannot " + actionWords.get(0) + " in " + getCurrentLocation().getName());
        }
    }
```

<p> Code after refactoring (SHA: 6a2565d7): </p>

```java
public void doAction(ArrayList<String> actionWords) {
    if (actionWords.isEmpty()) return;

    String command = actionWords.get(0);

    if (getInventoryCommands().containsKey(command)) {
        inventoryCommands.get(command).execute(this, playerInventory);
    } else if (actionWords.size() > 1) {
        if (getStringCommands().containsKey(command)) {
            stringCommands.get(command).execute(this, actionWords.get(1));
        } else if (getItemCommands().containsKey(command)) {
            Item item = allItems.get(actionWords.get(1));
            if (isItem(item) && currentLocation.hasItem(item.getName())) {
                itemCommands.get(command).execute(this, item);
            }
        } else if (getListCommands().containsKey(command)) {
            listCommands.get(command).execute(this, actionWords);
        }
    }
}
```

<p> Command Interface (SHA: 0a26a170): </p>

```java
public interface Command<T> {
    void execute(Action action, T param);
}
```

<p> Take Item Command Classes (SHA: 0a26a170): </p>

```java
public class TakeItemCommand implements Command<Item> {
    @Override
    public void execute(Action action, Item item) {
        action.takeItem(item);
    }
}
```

<p> The code was tested by adding test cases to the ActionTest.java file so that the doAction method had full coverage, meaning each if branch 
was tested and the conditional being simplified from 70 lines of code to less than 15 lines of code (6a2565d7) was tested with only 6 conditional branches. </p>

<p> The code is much better structured after the refactoring because each if else statement before was very difficult to follow, and even harder to 
define test cases for. I had a hard time following the if statement myself even being familiar with the code, and I'm sure that I ended up missing some 
cases due to the brute force nature, now I can easily see if cases are being missed or not, it's easier to add new actions and items, and it is easier 
to maintain and test. It is much easier to read and understand, while the functionality remains the same. Also, it follows OOP principles as the 
doAction method and the interfaces and command classes that were created all follow the single use principle and make the code easier to understand. 

While it is possible that a new "bad code smell" has been introduced, the lazy class smell, I think that as the classes are further refined and as the 
code is separated out to being more modular, more functionality will need to be added to each class making it a positive structural change overall. It 
could also be reduced down into 4 different classes rather than the amount of classes that I ended up making, however with the formatting before, it was 
difficult to tell what was required, now that things are more modular, it is easy to see additional refactorings that would be beneficial, which  means the 
structure is much easier to understand and follow now. </p>

<p> Several other refactorings were noticed during the refactoring, some were simple (4808fed2, 39e1961d) and I was able to do as I worked on the larger refactoring, however, 
some were refactorings that would likely take up a lot of time and planning like other long conditionals that could likely be extracted to polymorphism or 
multiple methods at the very least. </p>