import React, { useEffect, useState } from "react";
import axios from "axios";
import NoteCard from "./components/NoteCard";
import NoteForm from "./components/NoteForm";
import LoginForm from "./components/LoginForm"; // create this

function App() {
  const [notes, setNotes] = useState([]);
  const [editingNote, setEditingNote] = useState(null);
  const [user, setUser] = useState(null); // track logged-in user

  const backendURL = "http://localhost:8080/api/notes";

  // Fetch notes
  const fetchNotes = async () => {
    if (!user) return; // fetch only if logged in
    try {
      const res = await axios.get(backendURL);
      setNotes(res.data);
    } catch (err) {
      console.error("Error fetching notes:", err);
    }
  };

  useEffect(() => {
    fetchNotes();
  }, [user]);

  // Add or update note
  const handleSave = async (note) => {
    try {
      if (note.id) {
        await axios.put(`${backendURL}/${note.id}`, note, {
          headers: { "Content-Type": "application/json" },
        });
      } else {
        await axios.post(backendURL, note, {
          headers: { "Content-Type": "application/json" },
        });
      }
      setEditingNote(null);
      fetchNotes();
    } catch (err) {
      console.error("Error saving note:", err);
      alert("Failed to save note. Check console.");
    }
  };

  // Delete note
  const handleDelete = async (id) => {
    try {
      await axios.delete(`${backendURL}/${id}`);
      fetchNotes();
    } catch (err) {
      console.error("Error deleting note:", err);
    }
  };

  // Handle login
  const handleLogin = (credentials) => {
    // For now, just accept any username/password for testing
    setUser({ username: credentials.username });
  };

  return (
    <div className="container mx-auto p-4">
      {!user ? (
        <LoginForm onLogin={handleLogin} />
      ) : (
        <>
          <h1 className="text-3xl font-bold mb-4 text-center">Notes App</h1>
          <NoteForm onSave={handleSave} editingNote={editingNote} onCancel={() => setEditingNote(null)} />
          {notes.map((note) => (
            <NoteCard key={note.id} note={note} onDelete={handleDelete} onEdit={setEditingNote} />
          ))}
        </>
      )}
    </div>
  );
}

export default App;
