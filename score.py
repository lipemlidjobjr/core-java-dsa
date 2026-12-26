name = input("What's your name? ")
score = int(input("On the exam, what did you score? (0-100): "))

if score >= 50:
    print(f"Congrats {name}, you passed!")
else:
    print("Keep pushing {name}!")