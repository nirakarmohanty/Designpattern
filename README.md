# Design Patterns

This repository contains various examples of Design Patterns implemented in Java. These patterns are categorized into Creational and Structural patterns, showcasing their practical usage and implementation.

## Creational Design Patterns
1. **Singleton**
   - Ensures a class has only one instance and provides a global point of access to it.
   - Example: Managing a single database connection instance.

2. **Factory**
   - Provides a way to create objects without specifying the exact class of object that will be created.
   - Example: Creating different types of shapes (Circle, Rectangle) using a ShapeFactory.

3. **Prototype**
   - Allows cloning of objects to create new instances.
   - Example: Duplicating objects with complex initialization logic.

4. **Builder**
   - Constructs complex objects step by step, allowing customization of the object creation process.
   - Example: Building a car with customizable features like engine type, color, and accessories.

## Structural Design Patterns
1. **Adapter**
   - Acts as a bridge between two incompatible interfaces.
   - Example: Connecting a legacy system with a modern API.

2. **Bridge**
   - Decouples an abstraction from its implementation so that the two can vary independently.
   - Example: Separating the abstraction of a vehicle from its specific implementations like car or bike.

3. **Composite**
   - Composes objects into tree structures to represent part-whole hierarchies.
   - Example: Representing a file system where folders can contain files or other folders.

4. **Facade**
   - Provides a simplified interface to a larger body of code.
   - Example: Simplifying access to a complex library for video conversion.

## How to Run
1. Clone the repository:
   ```bash
   git clone https://github.com/nirakarmohanty/Designpattern.git
   ```
2. Navigate to the project directory:
   ```bash
   cd Designpattern
   ```
3. Build the project using Maven:
   ```bash
   mvn clean install
   ```
4. Run the examples:
   - Navigate to the specific pattern's directory and execute the main class.

## Resources
- **Documentation**: Refer to the code comments and examples for detailed explanations.
- **Video Tutorial**: Watch the [YouTube video](https://youtu.be/8MdFhWL__fE?si=YJfm6v7v2NqHKGnC) for an overview of Design Patterns.

[![Design Patterns in Java Thumbnail](https://github.com/user-attachments/assets/22d0cf36-37b9-461b-a025-de9043d9a7b5)](https://youtu.be/8MdFhWL__fE?si=YJfm6v7v2NqHKGnC)

## Contributing
Contributions are welcome! Feel free to fork the repository and submit pull requests for improvements or additional examples.

## License
This project is licensed under the MIT License. See the LICENSE file for details.
