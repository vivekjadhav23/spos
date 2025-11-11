import tkinter as tk
from tkinter import messagebox

def open_login():
    messagebox.showinfo("Login", "Redirecting to Login Screen...")

def open_signup():
    messagebox.showinfo("Sign Up", "Redirecting to Sign Up Screen...")

def exit_app():
    root.destroy()

# Main window
root = tk.Tk()
root.title("Welcome Screen")
root.geometry("400x350")
root.resizable(False, False)
root.config(bg="#e6f2ff")  # Light blue background

# Title / Welcome message
tk.Label(root, text="👋 Welcome to Our Application", font=("Arial", 16, "bold"), bg="#e6f2ff", fg="#003366").pack(pady=30)

# Subtitle
tk.Label(root, text="Please choose an option below", font=("Arial", 12), bg="#e6f2ff").pack(pady=10)

# Buttons
tk.Button(root, text="Login", command=open_login, bg="#007acc", fg="white", width=15, height=1).pack(pady=10)
tk.Button(root, text="Sign Up", command=open_signup, bg="#009933", fg="white", width=15, height=1).pack(pady=10)
tk.Button(root, text="Exit", command=exit_app, bg="#cc0000", fg="white", width=15, height=1).pack(pady=10)

# Footer
tk.Label(root, text="Thank you for visiting!", font=("Arial", 10, "italic"), bg="#e6f2ff").pack(side="bottom", pady=20)

root.mainloop()
