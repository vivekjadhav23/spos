import tkinter as tk
from tkinter import messagebox

# Function to handle login
def login():
    username = entry_username.get()
    password = entry_password.get()
    
    # Simple check (you can replace with real validation)
    if username == "admin" and password == "1234":
        messagebox.showinfo("Login Success", f"Welcome, {username}!")
    else:
        messagebox.showerror("Login Failed", "Invalid username or password")

# Create main window
root = tk.Tk()
root.title("Login Window")
root.geometry("300x200")
root.resizable(False, False)

# Title label
tk.Label(root, text="Please Login", font=("Arial", 14, "bold")).pack(pady=10)

# Username label and entry
tk.Label(root, text="Username:").pack()
entry_username = tk.Entry(root, width=30)
entry_username.pack(pady=5)

# Password label and entry
tk.Label(root, text="Password:").pack()
entry_password = tk.Entry(root, show="*", width=30)
entry_password.pack(pady=5)

# Login button
tk.Button(root, text="Login", command=login, width=10, bg="blue", fg="white").pack(pady=10)

# Run the GUI loop
root.mainloop()
