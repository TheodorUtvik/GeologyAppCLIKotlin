# Main Menu
```
loop until user chooses Quit:
print "Main Menu"
print "1. Locations"
print "2. Minerals"
print "3. Employees"
print "4. Quit"

    choice = read user input

    if choice == 1:
        call locationMenu()
    else if choice == 2:
        call mineralMenu()
    else if choice == 3:
        call employeeMenu()
    else if choice == 4:
        exit program
    else:
        print "Invalid choice, try again"

```

# Mineral Menu 

```
function mineralMenu():
    loop until back:
        print "Mineral Menu"
        print "1. Add mineral"
        print "2. Update mineral"
        print "3. Delete mineral"
        print "4. List all minerals"
        print "5. Sort minerals alphabetically"
        print "6. Filter minerals"
        print "7. Search for mineral by name"
        print "8. Back to Main Menu"

        choice = read input

        if choice == 1:
            read mineral data (name?, luster(s), color(s), hardness?, fracture)
            validate hardness range (1.0–10.0)
            call MineralRepository.add(Mineral(...))

        else if choice == 2:
            ask for mineral ID
            read updated values
            call MineralRepository.update(id, ...)

        else if choice == 3:
            ask for mineral ID
            call MineralRepository.delete(id)

        else if choice == 4:
            call MineralRepository.listAll()
            print each mineral’s data

        else if choice == 5:
            call MineralService.sortByName()
            print result

        else if choice == 6:
            ask which filter type (name, color, hardness, fracture)
            read filter value(s)
            call MineralService.filter(criteria)
            print result

        else if choice == 7:
            ask for mineral name
            result = MineralService.search(name)
            if found: print mineral
            else: print "Not found"

        else if choice == 8:
            return

        else:
            print "Invalid choice, try again"

```

# Location Menu

```
function locationMenu():
    loop until back:
        print "Location Menu"
        print "1. Add location"
        print "2. Update location"
        print "3. Delete location"
        print "4. List all locations"
        print "5. Show minerals at a location"
        print "6. Back"

        choice = read input

        if choice == 1:
            read name, description, latitude, longitude
            validate lat (-90..90), lon (-180..180)
            LocationRepository.add(Location(...))

        else if choice == 2:
            ask for location ID
            read updated values
            LocationRepository.update(id, ...)

        else if choice == 3:
            ask for location ID
            LocationRepository.delete(id)

        else if choice == 4:
            list = LocationRepository.listAll()
            print list

        else if choice == 5:
            ask for location ID
            minerals = LocationRepository.getMinerals(id)
            print minerals

        else if choice == 6: return
        else: print "Invalid choice"

```

# Employee Menu

```
function employeeMenu():
    loop until back:
        print "Employee Menu"
        print "1. Add employee"
        print "2. Update employee"
        print "3. Delete employee"
        print "4. List all employees"
        print "5. Show employee by ID"
        print "6. Calculate paycheck (one)"
        print "7. Calculate paychecks (all)"
        print "8. Sort employees by last name"
        print "9. List workers at a location"
        print "10. Back"

        choice = read input

        if choice == 1:
            read name, employee ID, phone, hourly wage, assigned locations, shifts
            EmployeeRepository.add(Employee(...))

        else if choice == 2:
            ask for employee ID
            read updated values
            EmployeeRepository.update(id, ...)

        else if choice == 3:
            ask for employee ID
            EmployeeRepository.delete(id)

        else if choice == 4:
            list = EmployeeRepository.listAll()
            print list

        else if choice == 5:
            ask for employee ID
            emp = EmployeeRepository.get(id)
            print emp

        else if choice == 6:
            ask for employee ID
            pay = PayrollService.calculatePaycheck(emp)
            print pay

        else if choice == 7:
            pays = PayrollService.calculateAll()
            print pays

        else if choice == 8:
            sorted = EmployeeRepository.sortByLastName()
            print sorted

        else if choice == 9:
            ask for location ID
            workers = EmployeeRepository.getByLocation(id)
            print workers

        else if choice == 10: return
        else: print "Invalid choice"

```

