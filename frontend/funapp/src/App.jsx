import { useState } from "react";
import "./App.css";

function App() {

  const [name, setName] = useState("");
  const [email, setEmail] = useState("");
  const [message, setMessage] = useState("");

  const addUser = async () => {

    try {
      const response = await fetch("http://localhost:2006/users/add", {
        method: "POST",
        headers: {
          "Content-Type": "application/json"
        },
        body: JSON.stringify({ name, email })
      });

      if (response.ok) {
        setMessage("User added successfully 🎉");
        setName("");
        setEmail("");
      } else {
        setMessage("Failed to add user ❌");
      }

    } catch (err) {
      setMessage("Server error ❌");
    }
  };

  return (
    <div className="container">
      <h1>Add User</h1>

      <input
        type="text"
        placeholder="Enter Name"
        value={name}
        onChange={(e) => setName(e.target.value)}
      />

      <input
        type="email"
        placeholder="Enter Email"
        value={email}
        onChange={(e) => setEmail(e.target.value)}
      />

      <button onClick={addUser}>
        Add User
      </button>

      <div className="message">{message}</div>
    </div>
  );
}

export default App;