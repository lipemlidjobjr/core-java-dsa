exercise_count = 0

if exercise_count != 0 and 120 / exercise_count >= 60:
    print("At least 60 minutes per exercise.")

if 120 / exercise_count >= 60 and exercise_count != 0:
    print("At least 60 minutes per exercise.")

print("Check finished.")