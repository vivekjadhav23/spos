import tkinter as tk
from tkinter import messagebox

def register_patient():
    name = entry_name.get()
    age = entry_age.get()
    gender = gender_var.get()
    dept = dept_listbox.get(tk.ACTIVE)
    phone = entry_phone.get()

    # Collect symptoms
    symptoms = []
    if chk_fever.get():
        symptoms.append("Fever")
    if chk_cough.get():
        symptoms.append("Cough")
    if chk_pain.get():
        symptoms.append("Body Pain")

    if not name or not age or not phone:
        messagebox.showwarning("Input Error", "Please fill all required fields!")
        return
    
    info = (
        f"Patient Name: {name}\n"
        f"Age: {age}\n"
        f"Gender: {gender}\n"
        f"Phone: {phone}\n"
        f"Department: {dept}\n"
        f"Symptoms: {', '.join(symptoms) if symptoms else 'None'}"
    )
    
    messagebox.showinfo("Registration Successful", "Patient Registered Successfully!\n\n" + info)
    root.destroy()

# Main window
root = tk.Tk()
root.title("Hospital Patient Registration Form")
root.geometry("400x550")
root.resizable(False, False)

# Title
tk.Label(root, text="🏥 Patient Registration Form", font=("Arial", 16, "bold")).pack(pady=10)

# Name
tk.Label(root, text="Patient Name:").pack(anchor="w", padx=20)
entry_name = tk.Entry(root, width=40)
entry_name.pack(padx=20, pady=5)

# Age
tk.Label(root, text="Age:").pack(anchor="w", padx=20)
entry_age = tk.Entry(root, width=40)
entry_age.pack(padx=20, pady=5)

# Gender
tk.Label(root, text="Gender:").pack(anchor="w", padx=20)
gender_var = tk.StringVar(value="Male")
tk.Radiobutton(root, text="Male", variable=gender_var, value="Male").pack(anchor="w", padx=40)
tk.Radiobutton(root, text="Female", variable=gender_var, value="Female").pack(anchor="w", padx=40)

# Phone number
tk.Label(root, text="Phone Number:").pack(anchor="w", padx=20)
entry_phone = tk.Entry(root, width=40)
entry_phone.pack(padx=20, pady=5)

# Department (Listbox)
tk.Label(root, text="Select Department:").pack(anchor="w", padx=20)
dept_listbox = tk.Listbox(root, height=5)
for dept in ["General", "Cardiology", "Orthopedic", "Pediatrics", "ENT"]:
    dept_listbox.insert(tk.END, dept)
dept_listbox.pack(padx=20, pady=5)

# Symptoms (Checkbuttons)
tk.Label(root, text="Symptoms:").pack(anchor="w", padx=20)
chk_fever = tk.BooleanVar()
chk_cough = tk.BooleanVar()
chk_pain = tk.BooleanVar()
tk.Checkbutton(root, text="Fever", variable=chk_fever).pack(anchor="w", padx=40)
tk.Checkbutton(root, text="Cough", variable=chk_cough).pack(anchor="w", padx=40)
tk.Checkbutton(root, text="Body Pain", variable=chk_pain).pack(anchor="w", padx=40)

# Submit Button
tk.Button(root, text="Register", command=register_patient, bg="green", fg="white", width=12).pack(pady=20)

root.mainloop()
