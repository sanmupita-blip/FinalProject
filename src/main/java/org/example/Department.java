package org.example;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;

/**
 * Class of departments
 * @author Angel Santiago Pita Munevar(2629291)
 */
@ToString
@EqualsAndHashCode
@Getter
public class Department {
    private String departmentId;
    private String departmentName;

    private static int nextId = 1;

    public Department(String departmentName) {
        if (isDepartmentNameValid(departmentName)) {
            this.departmentId = String.format("D%02d", nextId++);
            this.departmentName = Util.toTitleCase(departmentName);
        } else {
            this.departmentId = null;
            this.departmentName = null;
        }

    }

    /**
     * Checks if the name of the department is valid or not
     * @param departmentName the name of the department
     * @return true if the name is valid
     */
    public static boolean isDepartmentNameValid(String departmentName) {
        if (departmentName == null || departmentName.isEmpty()) {
            return false;
        }

        for (char c : departmentName.toCharArray()) {
            if (!Character.isLetter(c) && c != ' ') {
                return false;
            }
        }

        return true;
    }

    public void setDepartmentName(String departmentName) {
        this.departmentName = (isDepartmentNameValid(departmentName)) ? Util.toTitleCase(departmentName) : this.departmentName;
    }
}
