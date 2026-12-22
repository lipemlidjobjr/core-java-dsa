TARGET_MINUTES = 120
REQUIRED_EXERCISES = 2

study_minutes = int(input("Study minutes: "))
completed_exercises = int(input("Completed exercises: "))
saved_text = input("Session saved? (yes/no): ").strip().lower()

if study_minutes < 0 or completed_exercises < 0:
    print("Error: Minutes and exercises cannot be negative.")
elif saved_text != "yes" and saved_text != "no":
    print("Error: Enter 'yes' or 'no' for the saved response.")
elif saved_text == "no":
    print("Session not saved. No progress status assigned.")
else:
    # Previous branches guarantee saved_text == "yes" here.
    time_target_met = study_minutes >= 120
    practice_target_met = completed_exercises >= REQUIRED_EXERCISES
    if time_target_met and practice_target_met:
        print("Time and practice targets met.")
    elif time_target_met:
        print("Time target met; practice target not met.")
    elif practice_target_met:
        minutes_remaining = TARGET_MINUTES - study_minutes

        print("Practice target met; time target not met.")
        print(f"Minutes remaining: {minutes_remaining}")
    else:
        minutes_remaining = TARGET_MINUTES - study_minutes
        exercises_remaining = REQUIRED_EXERCISES - completed_exercises

        print("Time and practice targets not met.")
        print(f"Minutes remaining: {minutes_remaining}")
        print(f"Exercises remaining: {exercises_remaining}")

print("Review complete.")