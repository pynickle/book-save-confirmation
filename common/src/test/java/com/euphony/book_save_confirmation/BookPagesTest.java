package com.euphony.book_save_confirmation;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class BookPagesTest {
    @Test
    void ignoresTrailingEmptyPagesWhenComparing() {
        List<String> initial = BookPages.normalize(List.of("Page one", "Page two"));
        assertFalse(BookPages.hasUnsavedChanges(initial, List.of("Page one", "Page two", "")));
    }

    @Test
    void detectsAddedRemovedAndEditedPages() {
        List<String> initial = BookPages.normalize(List.of("Page one", "Page two"));
        assertTrue(BookPages.hasUnsavedChanges(initial, List.of("Page one")));
        assertTrue(BookPages.hasUnsavedChanges(initial, List.of("Page one", "Edited")));
        assertTrue(BookPages.hasUnsavedChanges(initial, List.of("Page one", "Page two", "New page")));
    }

    @Test
    void normalizationReturnsImmutablePagesWithoutEmptyTail() {
        assertEquals(List.of("Page one"), BookPages.normalize(List.of("Page one", "", "")));
        assertEquals(List.of(), BookPages.normalize(List.of("", "")));
    }
}
