# Front Page Information

Name: Temiloluwa Olasunkanmi  
Student Number: 34028182  
Module Code: CS1OP  
Assignment Report Title: Text-Based Dungeon Combat Game  
Actual Hours Spent for the Assignment: 50 Hours  
Artificial Intelligence Tools Used: ChatGPT  
Repository URL: <https://csgitlab.reading.ac.uk/rd028182/cs1op-textgame.git>

# 1. Introduction

This project involved the development of a text-based dungeon combat game in Java using object-oriented programming principles, software design patterns, testing, and documentation practices. The game follows a player named Asegun as he progresses through multiple dungeon floors, defeats enemies and bosses, unlocks increasingly powerful abilities, and ultimately enters the Final Fade, a gauntlet consisting only of Monarch-level enemies.

The project was designed around progression-based combat mechanics where the player becomes stronger over time through experience gain, stat increases, transformations, and boss encounters that gradually increase in difficulty. Throughout the dungeon, enemies evolve from simple creatures such as goblins and skeletons into powerful late-game entities designed around survival, scaling, and high-difficulty combat mechanics. The final section of the game, known as the Final Fade, was intentionally designed to create a dramatic increase in challenge through powerful boss encounters, forcing the player to fully utilise the progression systems implemented throughout the game.

The primary objective of the project was to demonstrate understanding and practical implementation of object-oriented programming concepts including inheritance, encapsulation, abstraction, polymorphism, constructor overloading, and reusable software design. The coursework also aimed to encourage implementation of software patterns, maintainable class structures, gameplay balancing, error handling, and testing practices within a complete software application.

Narrative elements were also integrated into gameplay progression in order to make the combat systems feel more meaningful and immersive. Mechanics such as Overdrive, Reaper’s Calling, Divine Ascension, and Black Mamba were designed not only as gameplay systems, but also as representations of Asegun’s growth, survival, and progression throughout the dungeon. This helped create stronger connections between gameplay mechanics and story progression rather than treating combat purely as numerical scaling.

The project was developed using Java in Visual Studio Code with version control managed through GitLab. Markdown was used for documentation and reporting. Throughout development, emphasis was placed on maintainability, scalability, gameplay balancing, software engineering practices, and creating a clean object-oriented architecture capable of supporting future expansion.

The final result is a fully playable text-based combat game featuring progressive enemy scaling, boss-specific mechanics, transformations, gameplay balancing, narrative integration, error handling, testing systems, and reusable object-oriented code structures.

# 2. Analysis of AI Support in Software Development

## 2.1 How AI Tools Were Used

Artificial Intelligence (AI) tools were used throughout development to support software design, debugging, balancing, error handling, and implementation decisions. The overall project concept, gameplay systems, progression mechanics, combat structure, story direction, and design goals were independently created and developed, while AI support was mainly used to refine ideas, evaluate alternative approaches, and improve implementation quality.

AI assistance was particularly useful during discussions involving object-oriented programming structures, gameplay balancing, software patterns, feature prioritisation, and scalability of gameplay systems. Rather than simply generating solutions, the AI tool acted similarly to a secondary development assistant by helping compare different implementation strategies, evaluate advantages and disadvantages of possible approaches, and discuss whether certain mechanics were appropriate for the coursework scope or better suited for future development after submission.

AI support also contributed heavily to gameplay balancing and mathematical scaling. As the game progressed, mechanics such as Overdrive, Reaper’s Calling, Black Mamba, boss multi-attacks, damage reduction, and Final Fade scaling required careful balancing to ensure the gameplay remained challenging without becoming unfair. AI assistance helped calculate expected stat progression, attack scaling, health increases, damage outputs, and defence interactions across later stages of the game. This significantly reduced repetitive manual calculations and unnecessary trial-and-error testing during development.

Another important use of AI support was improving gameplay robustness and error handling. During testing, invalid input scenarios such as letters, mixed inputs, invalid numbers, and unavailable abilities were identified and refined through iterative discussion and debugging. This helped improve reliability and prevented crashes caused by invalid user input.

AI discussions also helped improve understanding of several object-oriented programming concepts including inheritance, abstraction, encapsulation, constructor overloading, polymorphism, Singleton patterns, Factory patterns, and reusable software design. Rather than simply using the first working solution, multiple approaches were explored and evaluated before selecting the most appropriate implementation for the project.

## 2.2 Benefits of Using AI Tools

One of the main benefits of AI support was the ability to discuss multiple implementation approaches before committing to a final solution. This helped improve the depth of software engineering decisions throughout development by encouraging consideration of maintainability, scalability, readability, gameplay quality, balancing, and coursework suitability rather than simply focusing on functionality alone.

AI support also reduced development time by assisting with debugging and balancing calculations. Systems involving transformations, boss scaling, damage reduction, attack multipliers, and stat progression required significant balancing to ensure the gameplay remained fair throughout progression. AI assistance made it easier to predict how future scaling would affect gameplay, reducing unnecessary testing iterations and improving development efficiency.

Another major benefit involved the ability to discuss software design trade-offs in greater depth. During development, multiple discussions took place around inheritance structures, constructor overloading, transformation handling, boss mechanics, scaling systems, and error handling approaches. These discussions improved understanding of why certain implementations were more maintainable or scalable than others and encouraged more thoughtful decision-making during implementation.

AI support also helped increase the variety and depth of ideas considered throughout development. Rather than immediately implementing every mechanic discussed, features were evaluated based on whether they improved gameplay quality, increased unnecessary complexity, or were more suitable for future expansion after coursework completion. This created a more balanced and focused final project.

Overall, AI support improved efficiency, balancing, debugging, reflection, and understanding of software engineering principles while still requiring independent problem-solving and implementation decisions throughout the project.

## 2.3 Challenges and Limitations

Despite its benefits, AI support also presented several challenges and limitations during development. Not all AI-generated suggestions were optimal for the project requirements. Some ideas were overly complex, unnecessary for the coursework scope, or less effective than alternative solutions identified later during implementation and testing.

In several situations, AI tools suggested technically correct solutions that did not align with the intended gameplay experience, software architecture, maintainability goals, or pacing of progression systems within the game. This meant all AI-assisted suggestions still required human judgement, evaluation, testing, modification, and balancing before implementation.

Another limitation was that some generated ideas focused too heavily on expanding the project beyond the scope required for coursework submission. While many of these ideas were useful for future development, implementing them immediately would have increased unnecessary complexity and development time. As a result, several mechanics and systems were intentionally postponed for possible future expansion after submission.

There is also a wider concern regarding over-reliance on AI tools within software development and education. Developers may become dependent on generated solutions without fully understanding the underlying code or software engineering concepts involved. To avoid this, all AI-assisted code and ideas used within the project were manually reviewed, understood, tested, and adapted before integration into the final implementation.

The development process demonstrated that AI functions most effectively as a support tool for discussion, evaluation, debugging, and refinement rather than as a replacement for independent learning, design decisions, and software engineering judgement.

## 2.4 Overall Impact on Learning and Development

Overall, AI tools had a strongly positive impact on the development process by improving efficiency, supporting balancing calculations, encouraging deeper evaluation of software design decisions, and improving debugging and error handling workflows.

The project still required significant independent problem-solving, gameplay balancing, software architecture decisions, testing, implementation, and feature prioritisation throughout development. AI support assisted these processes rather than replacing them.

The development process significantly improved understanding of object-oriented programming principles, software patterns, scalability considerations, gameplay balancing, testing methodologies, and software engineering decision-making. The discussions throughout development also improved confidence in evaluating multiple approaches to problems and understanding the importance of maintainability, readability, scalability, balancing, and user experience within software projects.

The project demonstrated how AI can be used responsibly as a development support tool while still maintaining independent understanding, implementation control, and critical evaluation throughout the software engineering process.

# 3. Analysis of Software Patterns in the Project

## 3.1 How the Patterns Were Used

Several object-oriented programming principles and software design patterns were used throughout the project to improve maintainability, scalability, readability, and code reuse.

The Singleton pattern was implemented using the GameManager class. Only one instance of the game manager exists during gameplay, allowing centralised management of player progression, floor progression, and battle flow. This was implemented using a private static instance variable, a private constructor, and a public getInstance() method.

The Factory pattern was implemented through the EnemyFactory class. This class handled the creation of standard enemies, bosses, and Final Fade gauntlet bosses through dedicated methods such as createEnemy(), createBoss(), and createGauntletBoss(). Separating enemy creation logic from gameplay systems improved scalability and reduced unnecessary duplication throughout the project.

Inheritance formed a major part of the object-oriented structure used within the game. Shared functionality such as health, attack, defence, damage handling, and stat displays were stored within the Character class and inherited by both Player and Enemy. BossEnemy then extended Enemy to introduce additional mechanics such as damage reduction and multi-attacks while still using the same core combat structure.

Polymorphism was implemented through overridden methods and shared references. For example, BossEnemy overrides the takeDamage() method in order to apply damage reduction mechanics differently from standard enemies. Bosses could still be referenced using the parent Enemy type while maintaining specialised behaviour during gameplay.

Constructor overloading was implemented within the BossEnemy class. Standard bosses and advanced gauntlet bosses could be created using different constructors depending on whether additional mechanics such as attack counts or damage reduction were required.

Encapsulation was implemented through the use of private variables and controlled access through methods such as getters, setters, activation methods, and combat-related methods. Abstraction was used to hide complex combat calculations and transformation logic behind methods such as getEffectiveAttack(), activateOverdrive(), and activateReapersCalling().

## 3.2 Benefits of Using Software Patterns

The use of software patterns and object-oriented programming principles significantly improved the structure and maintainability of the project.

Inheritance reduced duplicated code by allowing shared functionality to exist within parent classes rather than being rewritten across multiple classes. This improved readability, maintainability, and scalability throughout development.

The Factory pattern improved organisation and scalability by separating enemy creation logic from gameplay systems. This made it easier to introduce additional enemies, bosses, and mechanics without heavily modifying existing systems.

The Singleton pattern simplified management of gameplay flow by ensuring only one central game manager controlled progression throughout the game. This prevented duplicate game states and simplified interactions between gameplay systems.

Polymorphism and method overriding allowed specialised behaviour to be introduced without rewriting the overall combat system. Boss-specific mechanics such as damage reduction and multi-attacks could be added while still using the same battle structure as standard enemies.

Encapsulation improved security and maintainability by protecting internal variables and reducing direct access to gameplay states. Abstraction also improved readability by hiding complex calculations behind simpler methods that could be reused throughout the project.

Overall, the use of software patterns significantly improved maintainability, scalability, readability, debugging, balancing, and future expandability of the project.

## 3.3 Challenges and Limitations

Despite the advantages of using software patterns, several challenges and limitations were encountered during development.

One challenge with inheritance is that larger inheritance chains can become increasingly difficult to manage as projects grow in complexity. Care had to be taken to ensure the class hierarchy remained understandable and appropriately scoped for the coursework requirements.

The Factory pattern also introduced scaling limitations as additional enemies and mechanics were added. As the project expanded, the EnemyFactory class became larger and more complex. Larger projects may require multiple specialised factories to improve maintainability and organisation further.

Gameplay balancing also became increasingly difficult as additional mechanics such as Overdrive, Reaper’s Calling, Black Mamba, boss multi-attacks, damage reduction, and Divine Ascension were introduced. Significant testing and scaling adjustments were required to ensure progression remained fair while still creating meaningful difficulty increases throughout the game.

Another challenge involved deciding which systems were appropriate for the coursework scope. Multiple additional mechanics and gameplay systems were discussed during development, but some were intentionally postponed to avoid introducing unnecessary complexity before submission.

## 3.4 Overall Impact on the Project

The use of software patterns and object-oriented programming principles had a major positive impact on the final quality of the project.

The final game became significantly more maintainable, reusable, scalable, and organised due to the use of inheritance, encapsulation, abstraction, polymorphism, constructor overloading, and software design patterns such as Singleton and Factory.

These patterns also made it easier to expand gameplay systems, scale enemy progression, introduce new bosses, implement transformations, improve balancing, and handle future development possibilities beyond the coursework requirements.

The project demonstrated how software patterns can improve both technical quality and long-term maintainability while supporting more advanced gameplay systems within object-oriented software development.

# 4. Ethical and Legal Considerations

## 4.1 Ethical Concerns Related to AI Tools

One ethical concern regarding AI usage within software development is over-reliance on generated solutions without fully understanding the underlying implementation. Developers may weaken independent problem-solving abilities if AI-generated content is accepted without proper evaluation or understanding.

To avoid this, all AI-assisted code and ideas used within the project were manually reviewed, understood, tested, and adapted before integration into the final implementation.

Another ethical concern involves academic integrity. AI tools were used responsibly as support tools for discussion, debugging, balancing, and refinement rather than as replacements for independent work or understanding.

## 4.2 Data Handling and Privacy

The project does not process or store sensitive personal information. The game operates locally and does not use online databases, APIs, or external user data.

As a result, privacy and GDPR-related risks are minimal within the scope of the project.

## 4.3 Broader Ethical and Legal Implications

AI-generated solutions may occasionally contain inaccurate information, inefficient implementations, or unsuitable suggestions. This highlights the importance of testing, human oversight, and validation when using AI tools during software development.

Accessibility was also considered during development. The text-based structure of the game allows it to run efficiently on low-spec systems while maintaining a simple and readable interface.

Legal considerations also include respecting software licensing, acknowledging external tools used during development, and ensuring transparency regarding AI usage within academic work.

# 5. Testing

## 5.1 Combat System Testing

The combat system was tested to ensure player attacks, enemy attacks, health reduction, defence calculations, and battle completion conditions functioned correctly throughout gameplay.

Testing confirmed that damage calculations, defence scaling, and attack calculations applied correctly, defence reduced incoming damage appropriately, XP rewards triggered after victories, and progression between battles and floors operated as expected.

## 5.2 Ability Testing

Abilities including Overdrive, Reaper’s Calling, Black Mamba, and Divine Ascension were tested extensively throughout development.

Testing confirmed that transformation conditions activated correctly, damage scaling functioned as intended, transformation states reset correctly after battles, and progression between abilities remained balanced throughout gameplay.

## 5.3 Boss Mechanic Testing

Boss-specific mechanics such as double attacks, triple attacks, damage reduction, and late-game scaling were tested throughout development.

Testing confirmed that bosses scaled appropriately against the player’s progression and transformations while still remaining beatable through proper gameplay decisions and balancing.

## 5.4 Error Handling Testing

Error handling tests included invalid numbers, letter inputs, mixed inputs, and invalid ability usage.

Testing confirmed that invalid inputs no longer crashed the game and that invalid actions did not incorrectly consume player turns. The game instead prompts the player to enter another valid action.

## 5.5 End-to-End Gameplay Testing

Complete gameplay runs were performed to test floor progression, level systems, Final Fade progression, victory conditions, defeat conditions, and ending sequences.

This helped identify balancing issues, gameplay pacing concerns, and progression problems throughout development.

## 5.6 Automated Test Execution

Automated tests were also created to validate key gameplay systems and combat mechanics throughout development. These tests were executed using a dedicated `GameTests` class which validated combat calculations, transformation systems, progression systems, and boss mechanics.

The automated tests verified:
- player damage calculations
- normal attack damage
- Overdrive attack scaling
- Reaper’s Calling activation and scaling
- Black Mamba conditional usage and damage
- level progression and stat increases
- boss damage reduction
- boss multi-attack mechanics
- gauntlet boss creation through the Factory Pattern

The test output additionally demonstrated that gameplay events and narrative transformation sequences executed correctly during testing. Final test execution resulted in 13 successful tests with 0 failures, confirming that the implemented systems behaved as intended.

## 5.7 Overall Testing Impact

Testing played a major role in improving gameplay balancing, reliability, progression pacing, and overall gameplay quality throughout development.

Iterative testing helped identify balancing problems, scaling concerns, invalid input scenarios, and gameplay pacing issues throughout the project. This significantly improved the final quality, stability, and gameplay experience of the completed game.

# 6. Conclusion

This project successfully implemented a fully functional text-based dungeon combat game using Java and object-oriented programming principles.

The final implementation combined progressive combat systems, transformations, gameplay balancing, boss-specific mechanics, software patterns, narrative integration, testing systems, and scalable object-oriented architecture within a complete playable application.

Throughout development, the project significantly improved understanding of inheritance, encapsulation, abstraction, polymorphism, constructor overloading, reusable code structures, gameplay balancing, software patterns, testing methodologies, and software engineering decision-making.

The project also demonstrated the importance of iterative balancing, testing, maintainability, scalability, and evaluating trade-offs during software development. Gameplay balancing became increasingly important as new mechanics and boss systems were introduced, requiring both mathematical scaling and practical gameplay testing throughout development.

AI support positively contributed to the project by improving efficiency, supporting balancing calculations, encouraging deeper evaluation of implementation approaches, and assisting with debugging and error handling. However, the project still required significant independent problem-solving, software engineering judgement, balancing decisions, testing, and implementation work throughout development.

Overall, the project achieved its objectives successfully while demonstrating understanding of object-oriented programming, software patterns, gameplay system design, testing practices, and responsible use of AI-assisted development tools.

Future improvements could include additional enemy types, save systems, inventory systems, expanded story progression, more advanced boss mechanics, additional transformations, and post-game content systems.

# 7. References

Oracle. (2026). *Java Documentation*. Available at: <https://docs.oracle.com/>

OpenAI. (2026). *ChatGPT*. Available at: <https://chat.openai.com/>

Git. (2026). *Git Documentation*. Available at: <https://git-scm.com/doc>

Markdown Guide. (2026). *Markdown Documentation*. Available at: <https://www.markdownguide.org/>

GitLab. (2024). *GitLab Documentation*. Available at: <https://docs.gitlab.com/> [Accessed 21 May 2026].