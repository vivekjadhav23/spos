import tkinter as tk
from tkinter import messagebox

def transfer_funds():
    sender = entry_sender.get()
    receiver = entry_receiver.get()
    amount = entry_amount.get()
    payment_method = method_listbox.get(tk.ACTIVE)

    # Simple validation
    if not sender or not receiver or not amount:
        messagebox.showwarning("Input Error", "Please fill all fields!")
        return
    try:
        amount = float(amount)
        if amount <= 0:
            raise ValueError
    except ValueError:
        messagebox.showerror("Invalid Amount", "Please enter a valid positive amount!")
        return

    messagebox.showinfo(
        "Transaction Successful",
        f"✅ Fund Transfer Completed!\n\n"
        f"Sender: {sender}\n"
        f"Receiver: {receiver}\n"
        f"Amount: ₹{amount:.2f}\n"
        f"Payment Method: {payment_method}"
    )

# Main window
root = tk.Tk()
root.title("Fund Transfer Portal")
root.geometry("400x400")
root.resizable(False, False)

# Title label
tk.Label(root, text="💰 Fund Transfer Screen", font=("Arial", 16, "bold")).pack(pady=10)

# Sender name
tk.Label(root, text="Sender Name:").pack(anchor="w", padx=20)
entry_sender = tk.Entry(root, width=40)
entry_sender.pack(padx=20, pady=5)

# Receiver name
tk.Label(root, text="Receiver Name:").pack(anchor="w", padx=20)
entry_receiver = tk.Entry(root, width=40)
entry_receiver.pack(padx=20, pady=5)

# Amount
tk.Label(root, text="Amount (₹):").pack(anchor="w", padx=20)
entry_amount = tk.Entry(root, width=40)
entry_amount.pack(padx=20, pady=5)

# Payment method (Listbox)
tk.Label(root, text="Select Payment Method:").pack(anchor="w", padx=20)
method_listbox = tk.Listbox(root, height=4)
for method in ["UPI", "Net Banking", "Credit Card", "Debit Card"]:
    method_listbox.insert(tk.END, method)
method_listbox.pack(padx=20, pady=5)

# Transfer button
tk.Button(root, text="Transfer Now", command=transfer_funds, bg="green", fg="white", width=15).pack(pady=20)

root.mainloop()
