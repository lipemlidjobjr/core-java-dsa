grades = {"Ada": 85, "Bo": 72, "Cy": 90}
grades["Dee"] = 64
print(grades.keys())
print(grades["Bo"])
average = sum(grades.values()) / len(grades.keys())
print(average)