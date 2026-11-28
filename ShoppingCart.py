item = input("What item would you like to buy? ")
price = float(input("The price is "))
quantity = int(input("How many would you like? "))

total = price * quantity

print(f"You have bought {quantity} of our {item}s")
print(f"Your total is ${round(total, 2)}")