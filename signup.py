import tkinter as tk
from tkinter import messagebox

def signup():
    name = entry_name.get()
    email = entry_email.get()
    password = entry_password.get()
    gender = gender_var.get()

    if not name or not email or not password:
        messagebox.showwarning("Input Error", "Please fill all fields!")
        return
    
    # You can save details to a file or database here
    messagebox.showinfo("Sign Up Successful", f"Welcome, {name}!\nAccount created successfully.")
    root.destroy()  # closes window after success

# Main window
root = tk.Tk()
root.title("Sign Up")
root.geometry("350x350")
root.resizable(False, False)

# Title
tk.Label(root, text="Create New Account", font=("Arial", 16, "bold")).pack(pady=10)

# Name
tk.Label(root, text="Full Name:").pack(anchor="w", padx=20)
entry_name = tk.Entry(root, width=35)
entry_name.pack(padx=20, pady=5)

# Email
tk.Label(root, text="Email:").pack(anchor="w", padx=20)
entry_email = tk.Entry(root, width=35)
entry_email.pack(padx=20, pady=5)

# Password
tk.Label(root, text="Password:").pack(anchor="w", padx=20)
entry_password = tk.Entry(root, show="*", width=35)
entry_password.pack(padx=20, pady=5)

# Gender (Radio Buttons)
tk.Label(root, text="Gender:").pack(anchor="w", padx=20)
gender_var = tk.StringVar(value="Male")
tk.Radiobutton(root, text="Male", variable=gender_var, value="Male").pack(anchor="w", padx=40)
tk.Radiobutton(root, text="Female", variable=gender_var, value="Female").pack(anchor="w", padx=40)

# Sign Up Button
tk.Button(root, text="Sign Up", command=signup, bg="green", fg="white", width=10).pack(pady=20)

root.mainloop()
