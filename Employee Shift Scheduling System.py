# The schedule system allowed employees to work shifts that fit their preferred schedule and restricted work to 5 days per week. 
# The process also verified the minimum shift staffing and the weekly schedule and also provided the total days worked for each staff member.

import random

# Defining days of the week
days = [
    "Monday", "Tuesday", "Wednesday",
    "Thursday", "Friday", "Saturday", "Sunday"
]

# Defining shift names
shifts = ["Morning", "Afternoon", "Evening"]

# Storing employee shift preferences
employees = {
    "John": ["Morning", "Evening", "Afternoon"],
    "Sarah": ["Afternoon", "Morning", "Evening"],
    "Mike": ["Evening", "Morning", "Afternoon"],
    "Emma": ["Morning", "Afternoon", "Evening"],
    "David": ["Afternoon", "Evening", "Morning"],
    "Lisa": ["Evening", "Afternoon", "Morning"],
    "Chris": ["Morning", "Afternoon", "Evening"],
    "Sophia": ["Afternoon", "Morning", "Evening"],
    "Daniel": ["Evening", "Morning", "Afternoon"],
    "Olivia": ["Morning", "Evening", "Afternoon"],
    "Ava": ["Morning", "Afternoon", "Evening"],
    "Ethan": ["Evening", "Morning", "Afternoon"],
    "Mia": ["Afternoon", "Morning", "Evening"],
    "Noah": ["Morning", "Evening", "Afternoon"]
}

# Creating empty schedule storage
schedule = {}

# Adding days and shifts into schedule
for day in days:

    schedule[day] = {}

    for shift in shifts:

        schedule[day][shift] = []

# Creating work day counter
work_days = {}

# Setting initial working days
for employee in employees:

    work_days[employee] = 0

# Creating daily assignment storage
daily_assignment = {}

# Adding empty daily assignment list
for day in days:

    daily_assignment[day] = []

# Setting shift limits
MAX_EMPLOYEES_PER_SHIFT = 3
MIN_EMPLOYEES_PER_SHIFT = 2

# Starting shift assignment process
for day in days:

    for employee, preferences in employees.items():

        # Checking maximum working days
        if work_days[employee] >= 5:
            continue

        assigned = False

        # Checking preferred shifts
        for preferred_shift in preferences:

            # Preventing multiple shifts in one day
            if employee in daily_assignment[day]:
                break

            # Checking available shift space
            if len(schedule[day][preferred_shift]) < MAX_EMPLOYEES_PER_SHIFT:

                # Adding employee into preferred shift
                schedule[day][preferred_shift].append(employee)

                # Adding employee into daily assignment
                daily_assignment[day].append(employee)

                # Increasing working day count
                work_days[employee] += 1

                assigned = True

                break

        # Checking alternate shifts
        if not assigned:

            for alternate_shift in shifts:

                # Preventing multiple shifts in one day
                if employee in daily_assignment[day]:
                    break

                # Checking available shift space
                if len(schedule[day][alternate_shift]) < MAX_EMPLOYEES_PER_SHIFT:

                    # Adding employee into alternate shift
                    schedule[day][alternate_shift].append(employee)

                    # Adding employee into daily assignment
                    daily_assignment[day].append(employee)

                    # Increasing working day count
                    work_days[employee] += 1

                    assigned = True

                    break

# Checking minimum shift requirement
for day in days:

    for shift in shifts:

        while len(schedule[day][shift]) < MIN_EMPLOYEES_PER_SHIFT:

            # Creating available employee list
            available_employees = []

            # Checking employee availability
            for employee in employees:

                if (
                    employee not in daily_assignment[day]
                    and work_days[employee] < 5
                ):
                    available_employees.append(employee)

            # Stopping process if no employees available
            if len(available_employees) == 0:
                break

            # Selecting random employee
            selected_employee = random.choice(available_employees)

            # Adding employee into shift
            schedule[day][shift].append(selected_employee)

            # Adding employee into daily assignment
            daily_assignment[day].append(selected_employee)

            # Increasing working day count
            work_days[selected_employee] += 1

# Displaying daily shift schedule
print("FINAL EMPLOYEE WEEKLY SHIFT SCHEDULE")

# Displaying shifts for each day
for day in days:

    print(f"\n{day}")
    print("-------------------------------------")

    for shift in shifts:

        assigned_employees = ", ".join(schedule[day][shift])

        print(f"{shift}: {assigned_employees}")

# Displaying employee working days
print("EMPLOYEE WORK SUMMARY")

# Displaying total working days
for employee, count in work_days.items():

    print(f"{employee}: {count} working days")