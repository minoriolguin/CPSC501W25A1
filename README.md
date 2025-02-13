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
4. Note that setters can be used only to replace all collection elements with other ones. Therefore it may be advisable to change 
the setter name (Rename Method) to replace.
5. Find all calls of the collection getter after which the collection is changed. Change the code so that it uses your new methods 
for adding and deleting elements from the collection.
6. Change the getter so that it returns a read-only representation of the collection.
7.  Inspect the client code that uses the collection for code that would look better inside of the collection class itself.
</p>

<p> The resulting code remained in the Action.java class, however may be moved in subsequent refactorings. The code changed resulted in the 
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
4. Note that setters can be used only to replace all collection elements with other ones. Therefore it may be advisable to change 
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

<p> Through doing this refactoring, I noticed duplicated code which I think will lead to an extracted Validator class and potentially a GameState
class. The reason I noticed this was because there was multiple maps that were being used for looking up values, and this seems unecessary, I think 
the changes I made in commit b265edbe will end up in a validator class. </p>

## Refactoring 3:
1. What code in which files was altered. (don’t include the full source, only the parts relevant to the refactoring).
2. What needed to be improved? That is, what “bad code smell” was detected? Use the terminology found in the Fowler text.
3. What refactoring was applied? What steps did you follow? Use the terminology and mechanics outlined in the Fowler text.
4. What code in which files was the result of the refactoring.
5. How was the code tested?
6. Why is the code better structured after the refactoring?
7. Does the result of the refactoring suggest or enable further refactorings?
8. Use SHA numbers to cross-reference your code as you describe each refactoring. Also, note branch name the refactorings took place under.

## Refactoring 4:
1. What code in which files was altered. (don’t include the full source, only the parts relevant to the refactoring).
2. What needed to be improved? That is, what “bad code smell” was detected? Use the terminology found in the Fowler text.
3. What refactoring was applied? What steps did you follow? Use the terminology and mechanics outlined in the Fowler text.
4. What code in which files was the result of the refactoring.
5. How was the code tested?
6. Why is the code better structured after the refactoring?
7. Does the result of the refactoring suggest or enable further refactorings?
8. Use SHA numbers to cross-reference your code as you describe each refactoring. Also, note branch name the refactorings took place under.

## Refactoring 5:
1. What code in which files was altered. (don’t include the full source, only the parts relevant to the refactoring).
2. What needed to be improved? That is, what “bad code smell” was detected? Use the terminology found in the Fowler text.
3. What refactoring was applied? What steps did you follow? Use the terminology and mechanics outlined in the Fowler text.
4. What code in which files was the result of the refactoring.
5. How was the code tested?
6. Why is the code better structured after the refactoring?
7. Does the result of the refactoring suggest or enable further refactorings?
8. Use SHA numbers to cross-reference your code as you describe each refactoring. Also, note branch name the refactorings took place under. 