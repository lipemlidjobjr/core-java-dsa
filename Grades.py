marks = 72
if marks >= 90:
    print("A")
elif marks >= 80:
    print("B")
elif marks >= 70:
    print("C")
elif marks >= 60:
    print("D")
else:
    print("F")

print(5 == 5.0)
print(5 == "5")
print(5 != 3)
print("apple" < "banana")
print(10 >= 10)
x = 5
print(x == 5)

age = 20
gpa = 3.5
print(age >= 18 and gpa >= 3.0)
print(age < 18 or gpa >= 3.0)
print(not(age < 18))
print(True and False)
print(True or False)

print(bool(0))
print(bool(""))
print(bool([]))
print(bool(None))
print(bool("false"))
print(bool(-1))
print(bool([0]))

age = 20
has_id = True

if age >= 18:
    if has_id:
        print("Enter the exam hall")

if age >= 18 and has_id:
    print("Enter the exam hall")