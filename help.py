import tkinter as tk
from tkinter import messagebox

def submit_help():
    name = entry_name.get()
    email = entry_email.get()
    topic = topic_listbox.get(tk.ACTIVE)
    message = text_query.get("1.0", tk.END).strip()

    if not name or not email or not message:
        messagebox.showwarning("Missing Info", "Please fill all fields before submitting.")
        return

    messagebox.showinfo("Help Request Submitted",
                        f"Thank you, {name}!\nYour query about '{topic}' has been submitted.\nWe'll reach you at {email} soon.")
    root.destroy()

# Main window
root = tk.Tk()
root.title("Help & Support")
root.geometry("400x500")
root.resizable(False, False)

# Title
tk.Label(root, text="💬 Help & Support", font=("Arial", 16, "bold")).pack(pady=10)

# Name
tk.Label(root, text="Your Name:").pack(anchor="w", padx=20)
entry_name = tk.Entry(root, width=40)
entry_name.pack(padx=20, pady=5)

# Email
tk.Label(root, text="Email ID:").pack(anchor="w", padx=20)
entry_email = tk.Entry(root, width=40)
entry_email.pack(padx=20, pady=5)

# Help Topic (Listbox)
tk.Label(root, text="Select Help Topic:").pack(anchor="w", padx=20)
topic_listbox = tk.Listbox(root, height=5)
for topic in ["Login Issue", "Payment Problem", "App Error", "Feedback", "Other"]:
    topic_listbox.insert(tk.END, topic)
topic_listbox.pack(padx=20, pady=5)

# Message box for query
tk.Label(root, text="Describe Your Problem:").pack(anchor="w", padx=20)
text_query = tk.Text(root, width=40, height=6)
text_query.pack(padx=20, pady=5)

# Submit button
tk.Button(root, text="Submit Request", command=submit_help, bg="blue", fg="white", width=15).pack(pady=20)

root.mainloop()
