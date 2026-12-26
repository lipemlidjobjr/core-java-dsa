print("We are starting over.")

print("Step 1: Wake up")
print("Step 2: Drink tea")
print("Step 3: Actually understand Python")

name = "Clarisse"
age = 20
gpa = 3.85
is_hungry = True

print(f"Hi {name}, you are {age} years old!")

name = input("What is your name? ")
print(f"Welcome to Python, {name}!")

fare = int(input("Enter taxi fare: "))
total = fare + 100
print(f"Total with tip: {total}FCFA")

money = 200

if money >= 300:
    print("Take a taxi.")
    print("Stay dry!")
elif money >= 150:
    print("Take a moto.")
else:
    print("Bestie, start trekking..")

print("Good luck getting to class!")

password = input("Password: ")
if password == "ictu2026":
    print("Access granted!")

foods = ["ndole", "eru", "koki"]
foods.append("poulet DG")

for food in foods:
    print(f"I wanna eat {food}")

for i in range(5):
    print("Python is actually easy!")

grades = {
    "Amina": 3.9,
    "Junior": 3.2,
    "Clarisse": 3.7
}

print(grades["Amina"])

def add_delivery_fee(food_price):
    total = food_price + 500
    return total

bill = add_delivery_fee(2000)
print(f"Pay the rider: {bill}FCFA")