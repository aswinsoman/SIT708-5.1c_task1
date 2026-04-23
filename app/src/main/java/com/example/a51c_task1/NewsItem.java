package com.example.a51c_task1;

import android.os.Parcel;
import android.os.Parcelable;

public class NewsItem implements Parcelable {
    private int id;
    private String title;
    private String description;
    private String imageUrl;
    private String category;
    private boolean isFeatured;

    public NewsItem(int id, String title, String description, String imageUrl, String category, boolean isFeatured) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.imageUrl = imageUrl;
        this.category = category;
        this.isFeatured = isFeatured;
    }

    protected NewsItem(Parcel in) {
        id = in.readInt();
        title = in.readString();
        description = in.readString();
        imageUrl = in.readString();
        category = in.readString();
        isFeatured = in.readByte() != 0;
    }

    public static final Creator<NewsItem> CREATOR = new Creator<NewsItem>() {
        @Override
        public NewsItem createFromParcel(Parcel in) {
            return new NewsItem(in);
        }

        @Override
        public NewsItem[] newArray(int size) {
            return new NewsItem[size];
        }
    };

    public int getId() { return id; }
    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public String getImageUrl() { return imageUrl; }
    public String getCategory() { return category; }
    public boolean isFeatured() { return isFeatured; }

    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(id);
        dest.writeString(title);
        dest.writeString(description);
        dest.writeString(imageUrl);
        dest.writeString(category);
        dest.writeByte((byte) (isFeatured ? 1 : 0));
    }
}
