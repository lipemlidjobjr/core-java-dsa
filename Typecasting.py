# Typecasting = The process of converting a value of one data type to another
#               [string, integer, float, boolean]
#               Explicit vs Implicit

name = "JP"
age = 18
gpa = 3.35
student = True

print(type(name))
print(type(age))
print(type(gpa))
print(type(student))

# Explicit
age = float(age)
print(age)

gpa = int(gpa)
print(gpa)

student = str(student)
print(student)

age = bool(age)
print(age)

# Implicit
x = 2
y = 2.0
x = x / y
print(x)