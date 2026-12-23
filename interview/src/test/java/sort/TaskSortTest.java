package sort;

import org.junit.jupiter.api.Test;

import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.assertEquals;

class TaskSortTest {
    TaskSort solution = new TaskSort();

    @Test
    void bubbleSort1() {
        var actual = solution.bubbleSort(Arrays.asList(1, 5, 8, 4));
        assertEquals(Arrays.asList(1, 4, 5, 8), actual);
    }

    @Test
    void bubbleSort2() {
        var actual = solution.bubbleSort(Arrays.asList(5, 2, 9, 1));
        assertEquals(Arrays.asList(1, 2, 5, 9), actual);
    }


    @Test
    void quickSort1() {
        var actual = solution.quickSort(Arrays.asList(1, 5, 8, 4));
        assertEquals(Arrays.asList(1, 4, 5, 8), actual);
    }

    @Test
    void quickSort2() {
        var actual = solution.quickSort(Arrays.asList(5, 2, 9, 1));
        assertEquals(Arrays.asList(1, 2, 5, 9), actual);
    }


    @Test
    void quickSort3() {
        var actual = solution.quickSort(Arrays.asList(5, 2, 9, 1, 8, 7));
        assertEquals(Arrays.asList(1, 2, 5, 7, 8, 9), actual);
    }


    @Test
    void mergeSort1() {
        var actual = solution.mergeSort(Arrays.asList(5, 2, 9, 1));
        assertEquals(Arrays.asList(1, 2, 5, 9), actual);
    }


    @Test
    void mergeSort2() {
        var actual = solution.mergeSort(Arrays.asList(5, 2, 9, 1, 8, 7));
        assertEquals(Arrays.asList(1, 2, 5, 7, 8, 9), actual);
    }
}