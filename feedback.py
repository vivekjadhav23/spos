import tkinter as tk
from tkinter import messagebox

def submit_feedback():
    name = entry_name.get()
    rating = rating_listbox.get(tk.ACTIVE)
    feedback = text_feedback.get("1.0", tk.END).strip()
    
    liked_items = []
    if chk_taste.get():
        liked_items.append("Taste")
    if chk_service.get():
        liked_items.append("Service")
    if chk_cleanliness.get():
        liked_items.append("Cleanliness")

    if not name or not feedback:
        messagebox.showwarning("Input Error", "Please fill all fields before submitting!")
        return

    info = f"Name: {name}\nRating: {rating}\nLiked: {', '.join(liked_items)}\nFeedback:\n{feedback}"
    messagebox.showinfo("Thank You!", "Your feedback has been submitted successfully.\n\n" + info)

# Main window
root = tk.Tk()
root.title("Customer Feedback Form")
root.geometry("400x500")
root.resizable(False, False)

# Title
tk.Label(root, text="🍽️ Hotel Food Feedback Form", font=("Arial", 16, "bold")).pack(pady=10)

# Customer name
tk.Label(root, text="Your Name:").pack(anchor="w", padx=20)
entry_name = tk.Entry(root, width=40)
entry_name.pack(padx=20, pady=5)

# Food rating (Listbox)
tk.Label(root, text="Rate Our Food (1 = Poor, 5 = Excellent):").pack(anchor="w", padx=20)
rating_listbox = tk.Listbox(root, height=5)
for r in ["1", "2", "3", "4", "5"]:
    rating_listbox.insert(tk.END, r)
rating_listbox.pack(padx=20, pady=5)

# What did you like? (Checkbuttons)
tk.Label(root, text="What did you like the most?").pack(anchor="w", padx=20)
chk_taste = tk.BooleanVar()
chk_service = tk.BooleanVar()
chk_cleanliness = tk.BooleanVar()
tk.Checkbutton(root, text="Taste", variable=chk_taste).pack(anchor="w", padx=40)
tk.Checkbutton(root, text="Service", variable=chk_service).pack(anchor="w", padx=40)
tk.Checkbutton(root, text="Cleanliness", variable=chk_cleanliness).pack(anchor="w", padx=40)

# Feedback text box
tk.Label(root, text="Additional Comments:").pack(anchor="w", padx=20, pady=5)
text_feedback = tk.Text(root, width=40, height=5)
text_feedback.pack(padx=20, pady=5)

# Submit button
tk.Button(root, text="Submit Feedback", command=submit_feedback, bg="green", fg="white", width=15).pack(pady=20)

root.mainloop()
