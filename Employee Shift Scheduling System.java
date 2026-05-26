// The schedule system was used to assign employees to preferred shifts and manage the working days for each week to ensure balanced scheduling. 
// It also resolved shift conflicts, ensured minimum staffing and showed weekly assignments and the total number of working days.

import java.util.*;

public class EmployeeSchedule {

        public static void main(String[] args) {

                // Defining days of the week
                String[] days = {
                                "Monday", "Tuesday", "Wednesday",
                                "Thursday", "Friday", "Saturday", "Sunday"
                };

                // Defining shift names
                String[] shifts = {
                                "Morning", "Afternoon", "Evening"
                };

                // Storing employee preferences
                HashMap<String, ArrayList<String>> employees = new HashMap<>();

                employees.put("John",
                                new ArrayList<>(Arrays.asList(
                                                "Morning", "Evening", "Afternoon")));

                employees.put("Sarah",
                                new ArrayList<>(Arrays.asList(
                                                "Afternoon", "Morning", "Evening")));

                employees.put("Mike",
                                new ArrayList<>(Arrays.asList(
                                                "Evening", "Morning", "Afternoon")));

                employees.put("Emma",
                                new ArrayList<>(Arrays.asList(
                                                "Morning", "Afternoon", "Evening")));

                employees.put("David",
                                new ArrayList<>(Arrays.asList(
                                                "Afternoon", "Evening", "Morning")));

                employees.put("Lisa",
                                new ArrayList<>(Arrays.asList(
                                                "Evening", "Afternoon", "Morning")));

                employees.put("Chris",
                                new ArrayList<>(Arrays.asList(
                                                "Morning", "Afternoon", "Evening")));

                employees.put("Sophia",
                                new ArrayList<>(Arrays.asList(
                                                "Afternoon", "Morning", "Evening")));

                employees.put("Daniel",
                                new ArrayList<>(Arrays.asList(
                                                "Evening", "Morning", "Afternoon")));

                employees.put("Olivia",
                                new ArrayList<>(Arrays.asList(
                                                "Morning", "Evening", "Afternoon")));

                employees.put("Ava",
                                new ArrayList<>(Arrays.asList(
                                                "Morning", "Afternoon", "Evening")));

                employees.put("Ethan",
                                new ArrayList<>(Arrays.asList(
                                                "Evening", "Morning", "Afternoon")));

                employees.put("Mia",
                                new ArrayList<>(Arrays.asList(
                                                "Afternoon", "Morning", "Evening")));

                employees.put("Noah",
                                new ArrayList<>(Arrays.asList(
                                                "Morning", "Evening", "Afternoon")));

                // Creating schedule storage
                HashMap<String, HashMap<String, ArrayList<String>>> schedule = new HashMap<>();

                // Adding days and shifts into schedule
                for (String day : days) {

                        HashMap<String, ArrayList<String>> shiftMap = new HashMap<>();

                        for (String shift : shifts) {

                                shiftMap.put(
                                                shift,
                                                new ArrayList<>());
                        }

                        schedule.put(day, shiftMap);
                }

                // Creating work day counter
                HashMap<String, Integer> workDays = new HashMap<>();

                // Setting initial working days
                for (String employee : employees.keySet()) {

                        workDays.put(employee, 0);
                }

                // Creating daily assignment storage
                HashMap<String, ArrayList<String>> dailyAssignment = new HashMap<>();

                // Adding empty daily assignment list
                for (String day : days) {

                        dailyAssignment.put(day, new ArrayList<>());
                }

                // Setting shift limits
                int MAX_EMPLOYEES_PER_SHIFT = 3;
                int MIN_EMPLOYEES_PER_SHIFT = 2;

                // Starting scheduling process
                for (String day : days) {

                        for (String employee : employees.keySet()) {

                                // Checking maximum working days
                                if (workDays.get(employee) >= 5) {
                                        continue;
                                }

                                boolean assigned = false;

                                ArrayList<String> preferences = employees.get(employee);

                                // Checking preferred shifts
                                for (String preferredShift : preferences) {

                                        // Preventing multiple shifts in one day
                                        if (dailyAssignment.get(day)
                                                        .contains(employee)) {
                                                break;
                                        }

                                        // Checking available shift space
                                        if (schedule.get(day)
                                                        .get(preferredShift)
                                                        .size() < MAX_EMPLOYEES_PER_SHIFT) {

                                                // Adding employee into preferred shift
                                                schedule.get(day)
                                                                .get(preferredShift)
                                                                .add(employee);

                                                // Adding employee into daily assignment
                                                dailyAssignment.get(day)
                                                                .add(employee);

                                                // Increasing working day count
                                                workDays.put(
                                                                employee,
                                                                workDays.get(employee) + 1);

                                                assigned = true;

                                                break;
                                        }
                                }

                                // Checking alternate shifts
                                if (!assigned) {

                                        for (String alternateShift : shifts) {

                                                // Preventing multiple shifts in one day
                                                if (dailyAssignment.get(day)
                                                                .contains(employee)) {
                                                        break;
                                                }

                                                // Checking available shift space
                                                if (schedule.get(day)
                                                                .get(alternateShift)
                                                                .size() < MAX_EMPLOYEES_PER_SHIFT) {

                                                        // Adding employee into alternate shift
                                                        schedule.get(day)
                                                                        .get(alternateShift)
                                                                        .add(employee);

                                                        // Adding employee into daily assignment
                                                        dailyAssignment.get(day)
                                                                        .add(employee);

                                                        // Increasing working day count
                                                        workDays.put(
                                                                        employee,
                                                                        workDays.get(employee) + 1);

                                                        assigned = true;

                                                        break;
                                                }
                                        }
                                }
                        }
                }

                // Creating random value generator
                Random random = new Random();

                // Checking minimum shift requirement
                for (String day : days) {

                        for (String shift : shifts) {

                                while (schedule.get(day)
                                                .get(shift)
                                                .size() < MIN_EMPLOYEES_PER_SHIFT) {

                                        // Creating available employee list
                                        ArrayList<String> availableEmployees = new ArrayList<>();

                                        // Checking employee availability
                                        for (String employee : employees.keySet()) {

                                                if (!dailyAssignment.get(day)
                                                                .contains(employee)
                                                                && workDays.get(employee) < 5) {

                                                        availableEmployees.add(employee);
                                                }
                                        }

                                        // Stopping process if no employees available
                                        if (availableEmployees.size() == 0) {
                                                break;
                                        }

                                        // Selecting random employee
                                        int randomIndex = random.nextInt(
                                                        availableEmployees.size());

                                        String selectedEmployee = availableEmployees.get(randomIndex);

                                        // Adding employee into shift
                                        schedule.get(day)
                                                        .get(shift)
                                                        .add(selectedEmployee);

                                        // Adding employee into daily assignment
                                        dailyAssignment.get(day)
                                                        .add(selectedEmployee);

                                        // Increasing working day count
                                        workDays.put(
                                                        selectedEmployee,
                                                        workDays.get(selectedEmployee) + 1);
                                }
                        }
                }

                // Displaying weekly schedule
                System.out.println("FINAL EMPLOYEE WEEKLY SHIFT SCHEDULE");

                // Displaying shifts for each day
                for (String day : days) {

                        System.out.println("\n" + day);
                        System.out.println("-----------------------------------");

                        for (String shift : shifts) {

                                ArrayList<String> assignedEmployees = schedule.get(day).get(shift);

                                System.out.println(
                                                shift + ": " + assignedEmployees);
                        }
                }

                // Displaying employee working days
                System.out.println("EMPLOYEE WORK SUMMARY");

                // Displaying total working days
                for (String employee : workDays.keySet()) {

                        System.out.println(
                                        employee + ": "
                                                        + workDays.get(employee)
                                                        + " working days");
                }
        }
}