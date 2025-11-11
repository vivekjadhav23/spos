import tkinter as tk
from tkinter import messagebox

def register():
    name = entry_name.get()
    age = entry_age.get()
    gender = gender_var.get()
    sport = sport_listbox.get(tk.ACTIVE)
    contact = entry_contact.get()

    # Collect experience details
    exp = []
    if chk_beginner.get():
        exp.append("Beginner")
    if chk_intermediate.get():
        exp.append("Intermediate")
    if chk_advanced.get():
        exp.append("Advanced")

    if not name or not age or not contact:
        messagebox.showwarning("Input Error", "Please fill all required fields!")
        return

    info = (
        f"🏅 Sports Academy Registration Successful!\n\n"
        f"Name: {name}\nAge: {age}\nGender: {gender}\n"
        f"Contact: {contact}\nSport: {sport}\n"
        f"Experience Level: {', '.join(exp) if exp else 'Not specified'}"
    )
    messagebox.showinfo("Registration Complete", info)
    root.destroy()

# Main window
root = tk.Tk()
root.title("Sports Academy Registration")
root.geometry("420x550")
root.resizable(False, False)
root.config(bg="#e6ffe6")  # light green background

# Title
tk.Label(root, text="🏆 Sports Academy Registration Form", font=("Arial", 16, "bold"), bg="#e6ffe6", fg="#003300").pack(pady=15)

# Name
tk.Label(root, text="Full Name:", bg="#e6ffe6").pack(anchor="w", padx=20)
entry_name = tk.Entry(root, width=40)
entry_name.pack(padx=20, pady=5)

# Age
tk.Label(root, text="Age:", bg="#e6ffe6").pack(anchor="w", padx=20)
entry_age = tk.Entry(root, width=40)
entry_age.pack(padx=20, pady=5)

# Gender (Radio Buttons)
tk.Label(root, text="Gender:", bg="#e6ffe6").pack(anchor="w", padx=20)
gender_var = tk.StringVar(value="Male")
tk.Radiobutton(root, text="Male", variable=gender_var, value="Male", bg="#e6ffe6").pack(anchor="w", padx=40)
tk.Radiobutton(root, text="Female", variable=gender_var, value="Female", bg="#e6ffe6").pack(anchor="w", padx=40)

# Contact number
tk.Label(root, text="Contact Number:", bg="#e6ffe6").pack(anchor="w", padx=20)
entry_contact = tk.Entry(root, width=40)
entry_contact.pack(padx=20, pady=5)

# Sports (Listbox)
tk.Label(root, text="Select Your Sport:", bg="#e6ffe6").pack(anchor="w", padx=20)
sport_listbox = tk.Listbox(root, height=6)
for sport in ["Cricket", "Football", "Badminton", "Tennis", "Basketball", "Swimming"]:
    sport_listbox.insert(tk.END, sport)
sport_listbox.pack(padx=20, pady=5)

# Experience level (Checkbuttons)
tk.Label(root, text="Experience Level:", bg="#e6ffe6").pack(anchor="w", padx=20)
chk_beginner = tk.BooleanVar()
chk_intermediate = tk.BooleanVar()
chk_advanced = tk.BooleanVar()
tk.Checkbutton(root, text="Beginner", variable=chk_beginner, bg="#e6ffe6").pack(anchor="w", padx=40)
tk.Checkbutton(root, text="Intermediate", variable=chk_intermediate, bg="#e6ffe6").pack(anchor="w", padx=40)
tk.Checkbutton(root, text="Advanced", variable=chk_advanced, bg="#e6ffe6").pack(anchor="w", padx=40)

# Submit button
tk.Button(root, text="Submit Registration", command=register, bg="#009933", fg="white", width=20).pack(pady=20)

# Footer
tk.Label(root, text="Thank you for joining our Sports Academy!", font=("Arial", 10, "italic"), bg="#e6ffe6").pack(pady=10)

root.mainloop()
