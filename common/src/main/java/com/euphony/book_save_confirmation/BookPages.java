package com.euphony.book_save_confirmation;

import java.util.List;

/** Page comparison that follows vanilla book serialization, which discards trailing empty pages. */
public final class BookPages {
    private BookPages() {}

    public static List<String> normalize(List<String> pages) {
        int end = pages.size();
        while (end > 0 && pages.get(end - 1).isEmpty()) end--;
        return List.copyOf(pages.subList(0, end));
    }

    public static boolean hasUnsavedChanges(List<String> initialPages, List<String> currentPages) {
        return !normalize(currentPages).equals(initialPages);
    }
}
