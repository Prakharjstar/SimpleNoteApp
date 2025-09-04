import React from "react";

const NoteCard = ({ note, onDelete, onEdit }) => {
  return (
    <div className="bg-white p-4 rounded-lg shadow-md mb-4">
      <h2 className="text-xl font-bold mb-2">{note.title}</h2>
      <p className="mb-2">{note.content}</p>
      <p className="text-sm text-gray-500">Created: {new Date(note.createdAt).toLocaleString()}</p>
      <div className="mt-2 flex gap-2">
        <button
          onClick={() => onEdit(note)}
          className="bg-blue-500 text-white px-3 py-1 rounded hover:bg-blue-600"
        >
          Edit
        </button>
        <button
          onClick={() => onDelete(note.id)}
          className="bg-red-500 text-white px-3 py-1 rounded hover:bg-red-600"
        >
          Delete
        </button>
      </div>
    </div>
  );
};

export default NoteCard;
