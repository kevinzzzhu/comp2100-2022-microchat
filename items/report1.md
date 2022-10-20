# [Black Avengers] Report

The following is a report template to help your team successfully provide all the details necessary for your report in a structured and organised manner. Please give a straightforward and concise report that best demonstrates your project. Note that a good report will give a better impression of your project to the reviewers.

*Here are some tips to write a good report:*

* *Try to summarise and list the `bullet points` of your project as many as possible rather than give long, tedious paragraphs that mix up everything together.*

* *Try to create `diagrams` instead of text descriptions, which are more straightforward and explanatory.*

* *Try to make your report `well structured`, which is easier for the reviewers to capture the necessary information.*

*We give instructions enclosed in square brackets [...] and examples for each sections to demonstrate what are expected for your project report.*

*Please remove the instructions or examples in `italic` in your final report.*

## Table of Contents

1. [Team Members and Roles](#team-members-and-roles)
2. [Summary of Individual Contributions](#summary-of-individual-contributions)
3. [Conflict Resolution Protocol](#conflict-resolution-protocol)
4. [Application Description](#application-description)
5. [Application UML](#application-uml)
6. [Application Design and Decisions](#application-design-and-decisions)
7. [Summary of Known Errors and Bugs](#summary-of-known-errors-and-bugs)
8. [Testing Summary](#testing-summary)
9. [Implemented Features](#implemented-features)
10. [Team Meetings](#team-meetings)

## Team Members and Roles

| UID | Name | Role |
| :--- | :----: | ---: |
| [u7338066] | [Hongzhe Zhu] | [role] |
| [u7365505] | [Yuan Cheng] | [role] |
| [u7413370] | [Rui Wang] | [Software Backend Engineer] |

## Summary of Individual Contributions

*[Summarise the contributions made by each member to the project, e.g. code implementation, code design, UI design, report writing, etc.]*

*[Code Implementation]*

*U7338066, Hongzhe Zhu, I contribute 33.3% of the code. Here are my contributions:*
* A.class
* B.class: function1(), function2(), ...
* ....

*U7365505, Yuan Cheng, I contribute 33.3% of the code. Here are my contributions:*
* A.class
* B.class: function1(), function2(), ...
* ....

*U7413370, Rui Wang, I contribute 33.3% of the code. Here are my contributions:*
* DatabaseHelper.class: getInstance(), AddUser(), AddProduct(), AddOrder(), getUser(), getUsers(), getProduct(), getProducts(), getOrder(), getOrders(), updateUser(), updateProduct(), updateOrder(), DeleteUsers(), DeleteProducts(), DeleteOrders()
[https://gitlab.cecs.anu.edu.au/u7365505/ga-22s2-comp2100-6442/-/blob/main/src/app/src/main/java/com/example/android/_data/dao/DatabaseHelper.java#L1]
* ProductCSVFileDAO.class: findAllProducts()
[https://gitlab.cecs.anu.edu.au/u7365505/ga-22s2-comp2100-6442/-/blob/main/src/app/src/main/java/com/example/android/_data/dao/ProductCSVFileDAO.java#L1]
* ProductFactory.class: createProduct()
[https://gitlab.cecs.anu.edu.au/u7365505/ga-22s2-comp2100-6442/-/blob/main/src/app/src/main/java/com/example/android/_data/dao/ProductFactory.java#L1]
* UserAuth.class: getInstance(), login(), register()
[https://gitlab.cecs.anu.edu.au/u7365505/ga-22s2-comp2100-6442/-/blob/main/src/app/src/main/java/com/example/android/_data/dao/UserAuth.java#L1]
* AppleProduct.class: getModelName(), setModelName(), getCondition(), setCondition(), getColor(), setColor(), getPublishDate(), setPublishDate(), getState(), setState(), getPrice(), setPrice()
[https://gitlab.cecs.anu.edu.au/u7365505/ga-22s2-comp2100-6442/-/blob/main/src/app/src/main/java/com/example/android/_data/model/AppleProduct.java#L1]
* IPad.class: All Functions
[https://gitlab.cecs.anu.edu.au/u7365505/ga-22s2-comp2100-6442/-/blob/main/src/app/src/main/java/com/example/android/_data/model/IPad.java#L1]
* IPhone.class: All Functions
[https://gitlab.cecs.anu.edu.au/u7365505/ga-22s2-comp2100-6442/-/blob/main/src/app/src/main/java/com/example/android/_data/model/IPhone.java#L1]
* MacBook.class: All Functions
[https://gitlab.cecs.anu.edu.au/u7365505/ga-22s2-comp2100-6442/-/blob/main/src/app/src/main/java/com/example/android/_data/model/MacBook.java#L1]
* Order.class: All Functions
[https://gitlab.cecs.anu.edu.au/u7365505/ga-22s2-comp2100-6442/-/blob/main/src/app/src/main/java/com/example/android/_data/model/Order.java#L1]
* Product.class: All Functions
[https://gitlab.cecs.anu.edu.au/u7365505/ga-22s2-comp2100-6442/-/blob/main/src/app/src/main/java/com/example/android/_data/model/Product.java#L1]
* User.class: All Functions
[https://gitlab.cecs.anu.edu.au/u7365505/ga-22s2-comp2100-6442/-/blob/main/src/app/src/main/java/com/example/android/_data/model/User.java#L1]
* AVLTree.class: All Functions
[https://gitlab.cecs.anu.edu.au/u7365505/ga-22s2-comp2100-6442/-/blob/main/src/app/src/main/java/com/example/android/_data/structure/AVLTree.java#L1]
* BinarySearchTree.class: All Functions
[https://gitlab.cecs.anu.edu.au/u7365505/ga-22s2-comp2100-6442/-/blob/main/src/app/src/main/java/com/example/android/_data/structure/BinarySearchTree.java#L1]
* DatePair.class: All Functions
[https://gitlab.cecs.anu.edu.au/u7365505/ga-22s2-comp2100-6442/-/blob/main/src/app/src/main/java/com/example/android/_data/structure/DatePair.java#L1]
* EmptyTree.class: All Functions
[https://gitlab.cecs.anu.edu.au/u7365505/ga-22s2-comp2100-6442/-/blob/main/src/app/src/main/java/com/example/android/_data/structure/EmptyTree.java#L1]
* Pair.class: All Functions
[https://gitlab.cecs.anu.edu.au/u7365505/ga-22s2-comp2100-6442/-/blob/main/src/app/src/main/java/com/example/android/_data/structure/Pair.java#L1]
* PricePair.class: All Functions
[https://gitlab.cecs.anu.edu.au/u7365505/ga-22s2-comp2100-6442/-/blob/main/src/app/src/main/java/com/example/android/_data/structure/PricePair.java#L1]
* StructureFactory.class: All Functions
[https://gitlab.cecs.anu.edu.au/u7365505/ga-22s2-comp2100-6442/-/blob/main/src/app/src/main/java/com/example/android/_data/structure/StructureFactory.java#L1]
* Tree.class: All Functions
[https://gitlab.cecs.anu.edu.au/u7365505/ga-22s2-comp2100-6442/-/blob/main/src/app/src/main/java/com/example/android/_data/structure/Tree.java#L1]
* ColorPredicate.class: All Functions
[https://gitlab.cecs.anu.edu.au/u7365505/ga-22s2-comp2100-6442/-/blob/main/src/app/src/main/java/com/example/android/_data/util/ColorPredicate.java#L1]
* ConditionPredicate.class: All Functions
[https://gitlab.cecs.anu.edu.au/u7365505/ga-22s2-comp2100-6442/-/blob/main/src/app/src/main/java/com/example/android/_data/util/ConditionPredicate.java#L1]
* PredicateGenerator.class: All Functions
[https://gitlab.cecs.anu.edu.au/u7365505/ga-22s2-comp2100-6442/-/blob/main/src/app/src/main/java/com/example/android/_data/util/PredicateGenerator.java#L1]
* StringPredicate.class: All Functions
[https://gitlab.cecs.anu.edu.au/u7365505/ga-22s2-comp2100-6442/-/blob/main/src/app/src/main/java/com/example/android/_data/util/StringPredicate.java#L1]


*[Code Design]*
*Design Patterns* 

*[Rui Wang]*
* DAO (use)
* Factory Method (use)
* MVC (use)
* Singleton (use)
* State (implement)
* Adapter Pattern (implement)
* Filter Pattern (implement)


*Data Structures* 

*[Rui Wang]*
* AVLtree
* Map

*[UI Design. Specify what design did the involved member propose? What tools were used for the design?]*

*[Hongzhe Zhu]*
* ...

*[Yuan Cheng]*
* ...

*[Report Writing. Which part of the report did the involved member write?]*

*[Hongzhe Zhu]*
* Team Members and Roles
* Summary of Individual Contributions
* ...

*[Yuan Cheng]*
* Team Members and Roles
* Summary of Individual Contributions
* ...

*[Rui Wang]*
* Team Members and Roles
* Summary of Individual Contributions
* Design Patterns
* Data Structures
* Application UML
* Application Description
* Application Design and Decisions
* Summary of Known Errors and Bugs
* Implemented Features
* Team Meetings

*[Slide preparation]*
Participating team members:
[Hongzhe Zhu]
[Yuan Cheng]
[Rui Wang]

*[Miscellaneous contributions]*

*[Hongzhe Zhu]*
* ...

*[Yuan Cheng]*
* ...

*[Rui Wang]*
* Created firebase data.
[https://console.firebase.google.com/u/2/project/my-marketplace-app-database/overview]
* Provided the UML design for the team.

## Conflict Resolution Protocol

*When there is an obvious conflict between the teams, a group meeting will be held in the shortest possible time. Since we are a three-person group, we will vote by show of hands. If more than two or more people agree, the implementation will begin, and vice versa.*


## Application Description

*Spy x Android is a marketplace application that specialises in second-hand Apple products. It offers deals on used Apple products in three main categories: iPhone, iPad and MacBook. For each product you can see its individual details including: colour, capacity, condition, Publish Date, Battery Health, price and more. Buyers and sellers can communicate with each other at any time to find out more about the current product. Sellers can upload their products to the app at any time.*

**Application Use Cases and or Examples**

*Target audience: used mobile phone buyers.*
1. *Allen's Android phone has recently become too old and has been lagging a lot during use.*
2. *Allen had the idea of replacing his phone.*
3. *However, as Allen is still a student at university and has limited financial resources, the first thing he considered was buying a second-hand phone, which is a very cost-effective option for him at the moment.*
4. *Due to the constant lag of his Android phone, Allen decided to move to iOS and chose Apple as his next phone.*
5. *Allen logged onto Spy x Android, used Filter to select a price range he was comfortable with, chose an iPhone 12 that he was happy with in terms of colour, capacity, condition and Battery Health, and had a friendly chat with the seller before placing his order.*
6. *After successfully paying for the iPhone, Allen was already excitedly waiting for the iPhone to arrive.*

*Target user: Used phone sellers.*
1. *Bob is a technology enthusiast and has purchased the recently released iPhone 14 Pro.*
2. *But when he looked at his iPhone 13 Pro, he decided that it was too much of a waste to leave it at home, so he thought he would sell it.*
3. *So Bob logged onto Spy x Android, selected all the information about his iPhone 13 Pro, set a price he was happy with and posted it on the marketplace.*
4. *2 days later, a user sent a message wanting to know more about Bob's iPhone 13 Pro.*
5. *After a friendly chat, Bob successfully sells his iPhone 13 Pro.*


## Application UML

![UML](./images/UML.jpg) <br>

## Application Design and Decisions

*Please give clear and concise descriptions for each subsections of this part. It would be better to list all the concrete items for each subsection and give no more than `5` concise, crucial reasons of your design. Here is an example for the subsection `Data Structures`:*

*I used the following Data Structures in my project:*

1. *AVLtree*

   * *Objective: For use in filter searches to improve performance.*

   * *Locations: structure package.*

   * *Reasons:*

     * *AVLtree is more balanced than RB-tree, more intuitive in structure and more time efficient for reading*

     * *The AVLtree has slightly higher performance compared to the RB-tree query and is suitable for our current search situation where we do not have a large amount of data.*

*I used the following Design Patterns in my project:*

1. *DAO*

   * *Objective: Separate the data persistence logic in a separate layer.*

   * *Locations: dao package*

   * *Reasons:*

     * *While changing a persistence mechanism, service layer doesn't even have to know where the data comes from.*

     * *DAO pattern emphasis on the low coupling between different components of an application.*

2. *Factory Method*

   * *Objective: The factory pattern is a creation pattern that provides an optimal way to create objects.*

   * *Locations: ProductFactory.java*

   * *Reasons:*

     * *Highly extensible, if you want to add a feature to the app, just extend a factory class.*

     * *The software development process shields the specific implementation of the product and is only concerned with the product's interface.*

3. *MVC*

   * *Objective: The MVC model is used for the layered development of applications.*

   * *Reasons:*

     * *Makes layered development of applications clear and easy.*

4. *Singleton*

   * *Objective: It provides a way of accessing its unique object, which can be accessed directly, without instantiating an object of that class.*

   * *Reasons:*

     * *Ensure that a class has only one instance and provide a global access point to access it*

**Grammar(s)**

Production Rules:
    
    <Non-Terminal> ::= <some output>
    <Non-Terminal> ::= <some output>

*[How do you design the grammar? What are the advantages of your designs?]*

*If there are several grammars, list them all under this section and what they relate to.*

**Tokenizer and Parsers**

*[Where do you use tokenisers and parsers? How are they built? What are the advantages of the designs?]*

**Surprise Item**

*[If you implement the surprise item, explain how your solution addresses the surprise task. What decisions do your team make in addressing the problem?]*

**Other**

1. *In the creation of firebase, we used the Realtime database.*

   * *Realtime Database allows secure access to the database directly from client-side code, enabling us to build feature-rich, collaborative applications. Data is permanently retained locally, and real-time events continue to be triggered even when offline. When the device is reconnected to the network, Realtime Database synchronises local data changes with remote updates that occurred while the client was offline, automatically merging any inconsistent data.*

   * *Realtime Database provides a flexible expression-based rule language that defines data structures and when data can be read or written.*

## Summary of Known Errors and Bugs

1. *Error 1:*

- *The use of filter does not yet allow you to select colour and condition for classification.*


## Testing Summary

*[What features have you tested? What is your testing coverage?]*

*Here is an example:*

- *Number of test cases: ...*

- *Code coverage: ...*

- *Types of tests created: ...*

*Please provide some screenshots of your testing summary, showing the achieved testing coverage. Feel free to provide further details on your tests.*

## Implemented Features

Feature Category: Firebase Integration <br>
*Implemented features:* <br>
1. **Use Firebase to implement user Authentication/Authorisation. (easy)**
   * DataTestActivity.java: lines of code: whole file
   * …

2. **Use Firebase to persist all data used in your app. (medium)**
   * DataTestActivity.java: lines of code: whole file

3. **Using Firebase or another remote database to store user information and having the app updated
as the remote database is updated without restarting the application. E.g. User A makes a transfer,
user B on a separate instance of the application sees user A’s transfer appear on their app instance
without restarting their application. (very hard)**
   * RegisterActivity.java, DataTestActivity.java: lines of code: whole file



*List all features you have completed in their separate categories with their difficulty classification. If they are features that are suggested and approved, please state this somewhere as well.*

## Team Meetings

*Here is an example (you could start numbering your meetings from 1):*

- *[Team Meeting 1](./Meetings/meeting1.md)*

- *[Team Meeting 2](./Meetings/meeting2.md)*

- *[Team Meeting 3](./Meetings/meeting3.md)*

- *[Team Meeting 4](./Meetings/meeting4.md)*

- *[Team Meeting 5](./Meetings/meeting5.md)*

- *[Team Meeting 6](./Meetings/meeting6.md)*

- *[Team Meeting 7](./Meetings/meeting7.md)*

* Link to the minutes of your meetings as above. There must be at least 4 team meetings. 
Note that you must commit your minute meetings shortly after your meeting has taken place (e.g., within 24h), otherwise your meeting minute will not be accepted.
Uour meetings should also have a reasonable date span across Week 6 to 11.*
 
