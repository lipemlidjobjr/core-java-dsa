# study_report.py

student_name = input("Student name: ")
study_minutes = int(input("Study minutes: "))
completed_exercises = int(input("Completed exercises: "))

TARGET_MINUTES = 120

whole_hours = study_minutes // 60
remaining_minutes = study_minutes % 60
decimal_hours = study_minutes / 60
met_target = study_minutes >= TARGET_MINUTES

print("\n--- SWE STUDY REPORT ---")
print(f"Student: {student_name}")
print(f"Time: {whole_hours}h {remaining_minutes}m")
print(f"Decimal hours: {decimal_hours:.2f}")
print(f"Exercises: {completed_exercises}")
print(f"Target met: {met_target}")