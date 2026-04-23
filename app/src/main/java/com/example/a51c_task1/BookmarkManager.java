package com.example.a51c_task1;

import android.content.Context;
import android.content.SharedPreferences;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

public class BookmarkManager {
    private static final String PREF_NAME = "bookmarks_pref";
    private static final String KEY_BOOKMARKS = "bookmarks";
    private final SharedPreferences sharedPreferences;
    private final Gson gson;

    public BookmarkManager(Context context) {
        sharedPreferences = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
        gson = new Gson();
    }

    public void addBookmark(NewsItem item) {
        List<NewsItem> bookmarks = getBookmarks();
        for (NewsItem b : bookmarks) {
            if (b.getId() == item.getId()) return;
        }
        bookmarks.add(item);
        saveBookmarks(bookmarks);
    }

    public void removeBookmark(int itemId) {
        List<NewsItem> bookmarks = getBookmarks();
        bookmarks.removeIf(item -> item.getId() == itemId);
        saveBookmarks(bookmarks);
    }

    public boolean isBookmarked(int itemId) {
        List<NewsItem> bookmarks = getBookmarks();
        for (NewsItem item : bookmarks) {
            if (item.getId() == itemId) return true;
        }
        return false;
    }

    public List<NewsItem> getBookmarks() {
        String json = sharedPreferences.getString(KEY_BOOKMARKS, null);
        if (json == null) return new ArrayList<>();
        Type type = new TypeToken<List<NewsItem>>() {}.getType();
        return gson.fromJson(json, type);
    }

    private void saveBookmarks(List<NewsItem> bookmarks) {
        String json = gson.toJson(bookmarks);
        sharedPreferences.edit().putString(KEY_BOOKMARKS, json).apply();
    }
}
