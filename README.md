Credit System Simulator

A Java-based simulation of a credit and tier management system, built as part of an internship project.

Overview

This project simulates a credit-based access system where users are assigned tiers by an Admin, and each action they perform deducts a set amount of credits from their balance. It demonstrates core OOP principles including encapsulation, enums, and service-based architecture.

Features

• Tier assignment (Free, Pro, Business) by an Admin
• Credit allocation based on tier
• Action performance with individual credit costs
• Blocking users from taking actions when credits are insufficient
• Admin ability to reset a user’s credits and reassign tiers

Actions and Costs

|Action          |Cost      |
|----------------|----------|
|Generate Image  |10 credits|
|Generate Video  |25 credits|
|Generate Caption|5 credits |
|Add Occasion    |10 credits|

How to Run

1. Clone the repository
2. Open in VS Code with the Java Extension Pack installed
3. Run Main.java

Project Structure

Credit System Simulator/
├── src/
│   ├── Main.java
│   ├── User.java
│   ├── Admin.java
│   ├── Tier.java
│   ├── Action.java
│   └── CreditService.java
└── README.md