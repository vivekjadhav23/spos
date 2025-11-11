import tkinter as tk
from tkinter import messagebox

def submit_form():
    name = entry_name.get()
    age = entry_age.get()
    gender = gender_var.get()
    course = course_listbox.get(tk.ACTIVE)
    
    hobbies = []
    if hobby_reading.get():
        hobbies.append("Reading")
    if hobby_sports.get():
        hobbies.append("Sports")
    if hobby_music.get():
        hobbies.append("Music")

    # Display information
    info = f"Name: {name}\nAge: {age}\nGender: {gender}\nCourse: {course}\nHobbies: {', '.join(hobbies)}"
    messagebox.showinfo("Student Details", info)

# Main window
root = tk.Tk()
root.title("Student Registration Form")
root.geometry("400x450")
root.resizable(False, False)

# Title
tk.Label(root, text="Student Registration Form", font=("Arial", 16, "bold")).pack(pady=10)

# Name
tk.Label(root, text="Full Name:").pack(anchor="w", padx=20)
entry_name = tk.Entry(root, width=40)
entry_name.pack(padx=20, pady=5)

# Age
tk.Label(root, text="Age:").pack(anchor="w", padx=20)
entry_age = tk.Entry(root, width=40)
entry_age.pack(padx=20, pady=5)

# Gender (Radio Buttons)
tk.Label(root, text="Gender:").pack(anchor="w", padx=20)
gender_var = tk.StringVar(value="Male")
tk.Radiobutton(root, text="Male", variable=gender_var, value="Male").pack(anchor="w", padx=40)
tk.Radiobutton(root, text="Female", variable=gender_var, value="Female").pack(anchor="w", padx=40)

# Course (Listbox)
tk.Label(root, text="Select Course:").pack(anchor="w", padx=20)
course_listbox = tk.Listbox(root, height=4)
for course in ["Computer Engineering", "IT", "Mechanical", "Civil", "Electrical"]:
    course_listbox.insert(tk.END, course)
course_listbox.pack(padx=20, pady=5)

# Hobbies (Checkbuttons)
tk.Label(root, text="Hobbies:").pack(anchor="w", padx=20)
hobby_reading = tk.BooleanVar()
hobby_sports = tk.BooleanVar()
hobby_music = tk.BooleanVar()
tk.Checkbutton(root, text="Reading", variable=hobby_reading).pack(anchor="w", padx=40)
tk.Checkbutton(root, text="Sports", variable=hobby_sports).pack(anchor="w", padx=40)
tk.Checkbutton(root, text="Music", variable=hobby_music).pack(anchor="w", padx=40)

# Submit Button
tk.Button(root, text="Submit", command=submit_form, bg="blue", fg="white", width=10).pack(pady=20)

root.mainloop()
