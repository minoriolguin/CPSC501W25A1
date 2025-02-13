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
and lines 79-82. Access to the variables using the get and set methods were implemented, throughout the class whenever they were accessed, if  a 
getter was needed more than a couple of times within a function, a local variable was created so it was only called once within that method
to prevent a de-optimization from occurring. </p>

<p> Junit tests were created for the getters and setters, as well as attempts to directly access and modify the private variables. Setters were tested
with both valid and invalid data to ensure that the code was functioning as expected and no new bugs were introduced. </p>

<p> The code better follows OOP, and also has better security because there is less room for error or unauthorized access to the variables 
that were previously package-private as they have been updated to be private. The access modifier supports the principle of encapsulation which
is a key principle in object-oriented programming and requires that the variables be accessed and modified with more intention and restrictions. </p>

<p> Another refactoring I noticed while changing the modifier access was there was unnecessary use of Maps, when lists would have sufficed. 
I tried to search in the Refactoring Guru website and the Fowler text for the code smell, and the closest one I could find was 
under the same section "Organizing Data" and it was "Encapsulate Collection". While this might not entirely match the bad code smell, 
it is a refactoring that would improve the code in terms of not using unnecessary storage. This happened when changing the code from 
C++ to Java, in C++ the code was Vectors\< String, String\> which while changing to Java, it seemed fitting to use Hashmap. However, 
because it is a list of Characters in the game that does not need to be modified, this does not seem so fitting, it seems unnecessary. </p>

## Refactoring 2:
1. What code in which files was altered. (don’t include the full source, only the parts relevant to the refactoring).
2. What needed to be improved? That is, what “bad code smell” was detected? Use the terminology found in the Fowler text.
3. What refactoring was applied? What steps did you follow? Use the terminology and mechanics outlined in the Fowler text.
4. What code in which files was the result of the refactoring.
5. How was the code tested?
6. Why is the code better structured after the refactoring?
7. Does the result of the refactoring suggest or enable further refactorings?
8. Use SHA numbers to cross-reference your code as you describe each refactoring. Also, note branch name the refactorings took place under. 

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