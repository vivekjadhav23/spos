import tkinter as tk
from tkinter import messagebox

# Quiz questions, options, and answers
questions = [
    "1. What is the capital of India?",
    "2. What is 2 + 2?",
    "3. Which language is used for AI?",
    "4. Who developed Python?",
    "5. What is the full form of GUI?"
]

options = [
    ["Mumbai", "New Delhi", "Kolkata", "Chennai"],
    ["2", "3", "4", "5"],
    ["Python", "C", "HTML", "JavaScript"],
    ["Guido van Rossum", "Dennis Ritchie", "James Gosling", "Elon Musk"],
    ["Graphical User Interface", "Global Unique Identifier", "General User Internet", "None of these"]
]

answers = [1, 2, 0, 0, 0]  # Correct option indices

# Global variables
current_q = 0
score = 0

def next_question():
    global current_q, score
    selected = answer_var.get()
    
    if selected == -1:
        messagebox.showwarning("No Selection", "Please select an answer before continuing!")
        return
    
    if selected == answers[current_q]:
        score += 1

    current_q += 1
    answer_var.set(-1)
    
    if current_q < len(questions):
        load_question()
    else:
        messagebox.showinfo("Quiz Finished", f"Your Score: {score}/{len(questions)}")
        root.destroy()

def load_question():
    question_label.config(text=questions[current_q])
    for i in range(4):
        option_buttons[i].config(text=options[current_q][i])

# Main Window
root = tk.Tk()
root.title("Online Quiz")
root.geometry("400x350")
root.resizable(False, False)

# Title
tk.Label(root, text="🧠 Simple Online Quiz", font=("Arial", 16, "bold")).pack(pady=10)

# Question label
question_label = tk.Label(root, text="", font=("Arial", 12), wraplength=350, justify="left")
question_label.pack(pady=10)

# Radio buttons for options
answer_var = tk.IntVar(value=-1)
option_buttons = []
for i in range(4):
    rb = tk.Radiobutton(root, text="", variable=answer_var, value=i, font=("Arial", 11))
    rb.pack(anchor="w", padx=40)
    option_buttons.append(rb)

# Next button
tk.Button(root, text="Next", command=next_question, bg="blue", fg="white", width=10).pack(pady=20)

# Load first question
load_question()

root.mainloop()
