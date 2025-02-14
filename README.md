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
took place in the core.Action.java file and consisted of 14 global variables being changed from package-private to private as they do not
need to be modified outside the core.Action class. </p>

<p> The bad code smell that was identified was "Data Class" (https://refactoring.guru/encapsulate-field) as mentioned on 
Refactoring Guru. The code original had private-package access to each of the global variables, but following the steps on 
Refactoring Guru, I was able to resolve the encapsulation violation. The biggest concern was having variables and collections 
that could be accessed outside the core.Action class that may be altered unintentionally. </p>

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

<p> The resulting code remained in the core.Action.java class, however may be moved in subsequent refactorings. The code changed resulted in the 
global variables in lines 13-33 to all become private, following encapsulation principles from OOP.  Getters and setters were added in lines 61-66
and lines 79-82. All the changes to access happened in commit 4397b926 (full SHA above), due to the simplicity of this refactor multiple 
commits were not required. Access to the variables using the get and set methods were implemented, throughout the class whenever they were accessed, if
a getter was needed more than a couple of times within a function, a local variable was created so it was only called once within that method
to prevent a de-optimization from occurring. </p>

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
line 36 in Action.java. In Game.java Changes were lines 152, 158 plus references and line 14 SHA: b265edbe (full SHA above).  </p>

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
5. How was the code tested?
6. Why is the code better structured after the refactoring?
7. Does the result of the refactoring suggest or enable further refactorings?
8. Use SHA numbers to cross-reference your code as you describe each refactoring. Also, note branch name the refactorings took place under.

## Large Refactoring 1: 
1. What code in which files was altered. (don’t include the full source, only the parts relevant to the refactoring).
2. What needed to be improved? That is, what “bad code smell” was detected? Use the terminology found in the Fowler text.
3. What refactoring was applied? What steps did you follow? Use the terminology and mechanics outlined in the Fowler text.
4. What code in which files was the result of the refactoring.
5. How was the code tested?
6. Why is the code better structured after the refactoring?
7. Does the result of the refactoring suggest or enable further refactorings?
8. Use SHA numbers to cross-reference your code as you describe each refactoring. Also, note branch name the refactorings took place under.

## Large Refactoring 2:
#### SHA: c8b5b8fe, 5df49516, 36fc40e4,  0a26a170, 4ac5c5dd, 39e1961d, 4808fed2, 6281df23, 6a2565d7
#### Branch: large-refactoring-2-conditional-to-polymorphism
#### Classes Affected: Action.java, ActionTest.java, FollowCharacterCommand.java, TalkToCharacterCommand.java, DisplayInventoryCommand.java, HelpCommand.java, DropItemCommand.java, EatItemCommand.java, InspectItemCommand.java, TakeItemCommand.java, UseItemCommand.java, WearItemCommand.java, Command.java
1. What code in which files was altered. (don’t include the full source, only the parts relevant to the refactoring).
2. What needed to be improved? That is, what “bad code smell” was detected? Use the terminology found in the Fowler text.
3. What refactoring was applied? What steps did you follow? Use the terminology and mechanics outlined in the Fowler text.
4. What code in which files was the result of the refactoring.

<p> The code was tested by adding test cases to the ActionTest.java file so that the doAction method had full coverage, meaning each if branch 
was tested and the conditional being simplified from 70 lines of code to less than 15 lines of code (6a2565d7) was able to be tested with only 6 conditional branches. </p>

<p> The code is much better structured after the refactoring because each if else statement before was very difficult to follow, and even harder to 
define test cases for. I had a hard time following the if statement myself even being familiar with the code, and I'm sure that I ended up missing some 
cases due to the brute force nature, now I can easily see if cases are being missed or not, it's easier to add new actions and items, and it is easier 
to maintain and test. It is much easier to read and understand, while the functionality remains the same. Also, it follows OOP principles as the 
doAction method and the interfaces and command classes that were created all follow the single use principle and make the code easier to understand. </p>

<p> Several other refactorings were noticed during the refactoring, some were simple (4808fed2, 39e1961d) and I was able to do as I worked on the larger refactoring, however, 
some were refactorings that would likely take up a lot of time and planning like other long conditionals that could likely be extracted to polymorphism or 
multiple methods at the very least. </p>