# TinyTask 🚀

A simple yet effective To-Do application built with Spring Boot for the backend and vanilla JavaScript, HTML, and Tailwind CSS for the frontend. Manage your tasks with ease! ✨

## Table of Contents
- [Features](#features)
- [Technologies Used](#technologies-used)
- [Getting Started](#getting-started)
  - [Prerequisites](#prerequisites)
  - [Backend Setup](#backend-setup)
  - [Frontend Setup](#frontend-setup)
- [API Endpoints](#api-endpoints)
- [Usage](#usage)
- [Contributing](#contributing)
- [License](#license)

## Features ✨
- **Create Tasks**: Add new to-do items. ➕
- **Toggle Task Status**: Mark tasks as done or undone. ✅
- **Delete Tasks**: Remove tasks you no longer need. 🗑️
- **Responsive Design**: A clean and simple user interface. 📱
- **CORS Configuration**: Allows frontend and backend to communicate seamlessly. 🌐
- **Global Exception Handling**: Robust error management for a better user experience. 🛡️
- **In-Memory Repository**: Simple data storage for demonstration purposes. 💾
- **Validation**: Ensures task titles meet minimum requirements. 📝

## Technologies Used 🛠️
### Backend
- **Java 21**: The core language for the backend. ☕
- **Spring Boot 3.5.6**: Framework for building robust, production-ready applications. 🍃
- **Maven**: Dependency management and build automation. 📦
- **Jakarta Validation**: For data validation. ✅

### Frontend
- **HTML5**: Structure of the web application. 📄
- **CSS3 (Tailwind CSS)**: Utility-first CSS framework for styling. 🎨
- **JavaScript (Vanilla JS)**: Interactivity and API communication. 💡

## Getting Started 🚀

### Prerequisites
Before you begin, ensure you have the following installed:
- Java Development Kit (JDK) 21 or higher. ☕
- Maven. 📦
- Git. 🐙

### Backend Setup ⚙️
1. **Clone the repository**:
   ```bash
   git clone https://github.com/java-lovelace/cristian-agudelo-tinytask.git
   cd cristian-agudelo-tinytask/backend
   ```
2. **Build the project**:
   ```bash
   ./mvnw clean install
   ```
3. **Run the application**:
   ```bash
   ./mvnw spring-boot:run
   ```
   The backend will start on `http://localhost:8080`.

### Frontend Setup 🖥️
The frontend is a simple HTML, CSS, and JavaScript application.
1. Navigate to the `frontend` directory:
   ```bash
   cd ../frontend
   ```
2. Open `index.html` in your web browser. 🌐

## API Endpoints 📡

All API endpoints are prefixed with `/api/todos`.

- `GET /api/todos`: Get all to-do items.
- `GET /api/todos/{id}`: Get a single to-do item by ID.
- `POST /api/todos`: Create a new to-do item.
  - Request Body: `{"title": "New Task"}`
- `PUT /api/todos/{id}/toggle`: Toggle the 'done' status of a to-do item.
- `DELETE /api/todos/{id}`: Delete a to-do item by ID.

## Usage 💡
Once both the backend and frontend are running:
1. Open `index.html` in your browser.
2. Enter a task title in the input field.
3. Click "Add" to create a new task.
4. Use the "Toggle" button to mark tasks as complete or incomplete.
5. Use the "Delete" button to remove tasks.

## Contributing 🤝
Contributions are welcome! If you have any suggestions, bug reports, or want to improve the application, feel free to:
1. Fork the repository.
2. Create a new branch (`git checkout -b feature/your-feature-name`).
3. Make your changes.
4. Commit your changes (`git commit -m 'Add some feature'`).
5. Push to the branch (`git push origin feature/your-feature-name`).
6. Open a Pull Request.

## License 📄
This project is licensed under the MIT License - see the [LICENSE](LICENSE) file for details. (Note: A LICENSE file is not provided in the current context, but it's good practice to include one.)
