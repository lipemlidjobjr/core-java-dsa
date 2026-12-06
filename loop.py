count = 1
while count <= 5:
    print("Push-up", count)
    count += 1

answer = ""
while answer != "quit":
    answer = input("Type quit to escape: ")

for i in range(5):
    print(i)

for i in range(2, 6):
    print(i)

for i in range(10, 0, -2):
    print(i)

for letter in "ICT":
    print(letter)

total = 0
for i in range(1, 11):
    total += 1
print(total)
print(total / 10)

marks = [45, 82, 67, 90, 38]
passed = 0
for m in marks:
    if m >= 50:
        passed += i
print(passed, "passed")

for i in range(1, 10):
    if i == 5:
        break
    print(i)

for i in range(1, 7):
    if i % 2 == 0:
        continue
    print(i)

for i in range(1, 4):
    for j in range(1, 4):
        print(i * j, end=" ")
    print()