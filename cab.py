import tkinter as tk
from tkinter import messagebox

def book_ride():
    name = entry_name.get()
    contact = entry_contact.get()
    pickup = entry_pickup.get()
    drop = entry_drop.get()
    cab_type = cab_var.get()

    # Extra services
    extras = []
    if var_ac.get():
        extras.append("AC Cab")
    if var_music.get():
        extras.append("Music")
    if var_fast.get():
        extras.append("Fast Pickup")

    if not name or not contact or not pickup or not drop:
        messagebox.showwarning("Missing Info", "Please fill all fields!")
        return

    info = (
        f"🚖 Cab Booking Confirmed!\n\n"
        f"Name: {name}\nContact: {contact}\n"
        f"Pickup: {pickup}\nDrop: {drop}\n"
        f"Cab Type: {cab_type}\n"
        f"Extras: {', '.join(extras) if extras else 'None'}\n\n"
        f"✅ Your cab will arrive shortly!"
    )

    messagebox.showinfo("Booking Successful", info)
    root.destroy()

# Main window
root = tk.Tk()
root.title("Cab / Auto Booking App")
root.geometry("420x500")
root.config(bg="#e6f7ff")  # light blue background

# Title
tk.Label(root, text="🚖 CAB / AUTO BOOKING APP", font=("Arial", 16, "bold"), bg="#e6f7ff", fg="#004466").pack(pady=15)

# Passenger name
tk.Label(root, text="Passenger Name:", bg="#e6f7ff").pack(anchor="w", padx=20)
entry_name = tk.Entry(root, width=40)
entry_name.pack(padx=20, pady=5)

# Contact number
tk.Label(root, text="Contact Number:", bg="#e6f7ff").pack(anchor="w", padx=20)
entry_contact = tk.Entry(root, width=40)
entry_contact.pack(padx=20, pady=5)

# Pickup location
tk.Label(root, text="Pickup Location:", bg="#e6f7ff").pack(anchor="w", padx=20)
entry_pickup = tk.Entry(root, width=40)
entry_pickup.pack(padx=20, pady=5)

# Drop location
tk.Label(root, text="Drop Location:", bg="#e6f7ff").pack(anchor="w", padx=20)
entry_drop = tk.Entry(root, width=40)
entry_drop.pack(padx=20, pady=5)

# Cab Type (Radio Buttons)
tk.Label(root, text="Select Cab Type:", bg="#e6f7ff").pack(anchor="w", padx=20)
cab_var = tk.StringVar(value="Auto")
tk.Radiobutton(root, text="Auto", variable=cab_var, value="Auto", bg="#e6f7ff").pack(anchor="w", padx=40)
tk.Radiobutton(root, text="Mini Cab", variable=cab_var, value="Mini Cab", bg="#e6f7ff").pack(anchor="w", padx=40)
tk.Radiobutton(root, text="Sedan", variable=cab_var, value="Sedan", bg="#e6f7ff").pack(anchor="w", padx=40)
tk.Radiobutton(root, text="SUV", variable=cab_var, value="SUV", bg="#e6f7ff").pack(anchor="w", padx=40)

# Extra Options (Checkbuttons)
tk.Label(root, text="Extra Options:", bg="#e6f7ff").pack(anchor="w", padx=20)
var_ac = tk.BooleanVar()
var_music = tk.BooleanVar()
var_fast = tk.BooleanVar()
tk.Checkbutton(root, text="AC Cab", variable=var_ac, bg="#e6f7ff").pack(anchor="w", padx=40)
tk.Checkbutton(root, text="Music", variable=var_music, bg="#e6f7ff").pack(anchor="w", padx=40)
tk.Checkbutton(root, text="Fast Pickup", variable=var_fast, bg="#e6f7ff").pack(anchor="w", padx=40)

# Submit button
tk.Button(root, text="Book Ride", command=book_ride, bg="#007acc", fg="white", width=20).pack(pady=20)

# Footer
tk.Label(root, text="Thank you for choosing SmartRide 🚗", font=("Arial", 10, "italic"), bg="#e6f7ff").pack(pady=10)

root.mainloop()
