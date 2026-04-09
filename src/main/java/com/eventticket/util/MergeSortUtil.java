package com.eventticket.util;

import com.eventticket.model.Event;
import java.util.ArrayList;
import java.util.List;

/**
 * MergeSortUtil — Provides merge sort algorithms for sorting events.
 * Implements divide-and-conquer sorting with O(n log n) time complexity.
 *
 * Two sorting criteria:
 *   1. By Date       — ascending (earliest events first)
 *   2. By Popularity — descending (most booked events first)
 */
public class MergeSortUtil {

    // ── Sort by Date ──────────────────────────────────────────────────────

    /**
     * Sorts a list of events by date using merge sort (ascending order).
     * @param events List of Event objects to sort.
     * @param left   Starting index.
     * @param right  Ending index.
     * Time Complexity: O(n log n)
     */
    public static void mergeSortByDate(List<Event> events, int left, int right) {
        if (left < right) {
            int mid = left + (right - left) / 2;    // Find middle point
            mergeSortByDate(events, left, mid);      // Sort first half
            mergeSortByDate(events, mid + 1, right); // Sort second half
            mergeByDate(events, left, mid, right);   // Merge sorted halves
        }
    }

    /**
     * Merges two sorted subarrays by date.
     * @param events List of Event objects.
     * @param left   Starting index of the array.
     * @param mid    Middle index of the array.
     * @param right  Ending index of the array.
     * Time Complexity: O(n)
     */
    private static void mergeByDate(List<Event> events, int left, int mid, int right) {
        List<Event> leftList  = new ArrayList<>(events.subList(left, mid + 1));
        List<Event> rightList = new ArrayList<>(events.subList(mid + 1, right + 1));
        List<Event> temp = new ArrayList<>();

        int i = 0, j = 0;
        while (i < leftList.size() && j < rightList.size()) {
            if (leftList.get(i).compareTo(rightList.get(j)) <= 0) {
                temp.add(leftList.get(i++));
            } else {
                temp.add(rightList.get(j++));
            }
        }
        while (i < leftList.size())  temp.add(leftList.get(i++));
        while (j < rightList.size()) temp.add(rightList.get(j++));

        for (int k = 0; k < temp.size(); k++) {
            events.set(left + k, temp.get(k));
        }
    }

    // ── Sort by Popularity ────────────────────────────────────────────────

    /**
     * Sorts a list of events by popularity using merge sort (descending order).
     * @param events List of Event objects to sort.
     * @param left   Starting index.
     * @param right  Ending index.
     * Time Complexity: O(n log n)
     */
    public static void mergeSortByPopularity(List<Event> events, int left, int right) {
        if (left < right) {
            int mid = left + (right - left) / 2;
            mergeSortByPopularity(events, left, mid);
            mergeSortByPopularity(events, mid + 1, right);
            mergeByPopularity(events, left, mid, right);
        }
    }

    /**
     * Merges two sorted subarrays by popularity.
     * @param events List of Event objects.
     * @param left   Starting index of the array.
     * @param mid    Middle index of the array.
     * @param right  Ending index of the array.
     * Time Complexity: O(n)
     */
    private static void mergeByPopularity(List<Event> events, int left, int mid, int right) {
        List<Event> leftList  = new ArrayList<>(events.subList(left, mid + 1));
        List<Event> rightList = new ArrayList<>(events.subList(mid + 1, right + 1));
        List<Event> temp = new ArrayList<>();

        int i = 0, j = 0;
        while (i < leftList.size() && j < rightList.size()) {
            if (leftList.get(i).compareByPopularity(rightList.get(j)) <= 0) {
                temp.add(leftList.get(i++));
            } else {
                temp.add(rightList.get(j++));
            }
        }
        while (i < leftList.size())  temp.add(leftList.get(i++));
        while (j < rightList.size()) temp.add(rightList.get(j++));

        for (int k = 0; k < temp.size(); k++) {
            events.set(left + k, temp.get(k));
        }
    }

    // ── Sort by Name ──────────────────────────────────────────────────────

    /**
     * Sorts a list of events alphabetically by name.
     * @param events List of Event objects to sort.
     * @param left   Starting index.
     * @param right  Ending index.
     * Time Complexity: O(n log n)
     */
    public static void mergeSortByName(List<Event> events, int left, int right) {
        if (left < right) {
            int mid = left + (right - left) / 2;
            mergeSortByName(events, left, mid);
            mergeSortByName(events, mid + 1, right);
            mergeByName(events, left, mid, right);
        }
    }

    private static void mergeByName(List<Event> events, int left, int mid, int right) {
        List<Event> leftList  = new ArrayList<>(events.subList(left, mid + 1));
        List<Event> rightList = new ArrayList<>(events.subList(mid + 1, right + 1));
        List<Event> temp = new ArrayList<>();

        int i = 0, j = 0;
        while (i < leftList.size() && j < rightList.size()) {
            if (leftList.get(i).getName().compareToIgnoreCase(rightList.get(j).getName()) <= 0) {
                temp.add(leftList.get(i++));
            } else {
                temp.add(rightList.get(j++));
            }
        }
        while (i < leftList.size())  temp.add(leftList.get(i++));
        while (j < rightList.size()) temp.add(rightList.get(j++));

        for (int k = 0; k < temp.size(); k++) {
            events.set(left + k, temp.get(k));
        }
    }
}
