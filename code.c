#include <stdio.h>
#include <stdlib.h>
#include <string.h>

// 1. Structure definition
struct Student {
    char student_name[50]; // Increased size for names
    int student_age;
    float gpa;
};

// Comparison function for qsort (for GPA)
int compareGPA(const void* a, const void* b) {
    float gpaA = ((struct Student*)a)->gpa;
    float gpaB = ((struct Student*)b)->gpa;
    if (gpaA < gpaB) return -1;
    if (gpaA > gpaB) return 1;
    return 0;
}

// Binary Search function (assumes the array is sorted by GPA)
int binarySearch(struct Student* arr, int size, float targetGPA) {
    int left = 0, right = size - 1;
    while (left <= right) {
        int mid = left + (right - left) / 2;
        if (arr[mid].gpa == targetGPA)
            return mid;
        if (arr[mid].gpa < targetGPA)
            left = mid + 1;
        else
            right = mid - 1;
    }
    return -1; // Not found
}

int main() {
    // 2. Insert records and print
    int num_students = 8;
    struct Student* students = (struct Student*)malloc(num_students * sizeof(struct Student));

    if (students == NULL) {
        perror("Memory allocation failed");
        return 1; // Indicate an error
    }

    // Initialize student data (using strcpy for strings)
    strcpy(students[0].student_name, "Alice"); students[0].student_age = 20; students[0].gpa = 3.8;
    strcpy(students[1].student_name, "Bob"); students[1].student_age = 22; students[1].gpa = 3.5;
    strcpy(students[2].student_name, "Charlie"); students[2].student_age = 21; students[2].gpa = 3.9;
    strcpy(students[3].student_name, "David"); students[3].student_age = 23; students[3].gpa = 3.2;
    strcpy(students[4].student_name, "Emily"); students[4].student_age = 19; students[4].gpa = 3.7;
    strcpy(students[5].student_name, "Frank"); students[5].student_age = 20; students[5].gpa = 3.6;
    strcpy(students[6].student_name, "Grace"); students[6].student_age = 21; students[6].gpa = 4.0;
    strcpy(students[7].student_name, "Henry"); students[7].student_age = 22; students[7].gpa = 3.4;

    printf("Original Student Records:\n");
    printf("%-15s %-5s %-5s\n", "Name", "Age", "GPA"); // Formatted output
    printf("-----------------------------\n");
    for (int i = 0; i < num_students; i++) {
        printf("%-15s %-5d %-5.1f\n", students[i].student_name, students[i].student_age, students[i].gpa);
    }
    printf("\n");

    // 3. Sort using qsort (which is generally efficient)
    qsort(students, num_students, sizeof(struct Student), compareGPA);

    printf("Sorted Student Records (by GPA):\n");
    printf("%-15s %-5s %-5s\n", "Name", "Age", "GPA"); // Formatted output
    printf("-----------------------------\n");
    for (int i = 0; i < num_students; i++) {
        printf("%-15s %-5d %-5.1f\n", students[i].student_name, students[i].student_age, students[i].gpa);
    }
    printf("\n");

    // 4. Find students with GPA = 3.6 using Binary Search
    int index = binarySearch(students, num_students, 3.6);
    if (index != -1) {
        printf("Students with GPA 3.6:\n");
        printf("%-15s %-5s %-5s\n", "Name", "Age", "GPA"); // Formatted output
        printf("-----------------------------\n");
        printf("%-15s %-5d %-5.1f\n", students[index].student_name, students[index].student_age, students[index].gpa);
    } else {
        printf("No students found with GPA 3.6.\n");
    }

    // Free the dynamically allocated memory
    free(students);

    return 0;
}
