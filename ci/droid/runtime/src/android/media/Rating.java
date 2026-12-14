package android.media;

public final class Rating implements android.os.Parcelable {
    public static final int RATING_NONE = 0, RATING_HEART = 1, RATING_THUMB_UP_DOWN = 2, RATING_3_STARS = 3, RATING_4_STARS = 4, RATING_5_STARS = 5, RATING_PERCENTAGE = 6;
    private final int style; private final float value;
    private Rating(int s, float v) { style = s; value = v; }
    public static Rating newUnratedRating(int s) { return new Rating(s, -1); }
    public static Rating newHeartRating(boolean h) { return new Rating(RATING_HEART, h ? 1 : 0); }
    public static Rating newThumbRating(boolean up) { return new Rating(RATING_THUMB_UP_DOWN, up ? 1 : 0); }
    public static Rating newStarRating(int s, float stars) { return new Rating(s, stars); }
    public static Rating newPercentageRating(float p) { return new Rating(RATING_PERCENTAGE, p); }
    public boolean isRated() { return value >= 0; }
    public int getRatingStyle() { return style; }
    public boolean hasHeart() { return value == 1; }
    public boolean isThumbUp() { return value == 1; }
    public float getStarRating() { return value; }
    public float getPercentRating() { return value; }
    public int describeContents() { return 0; }
    public void writeToParcel(android.os.Parcel d, int f) { d.writeValue(this); }
    public static final Creator<Rating> CREATOR = new Creator<Rating>() { public Rating createFromParcel(android.os.Parcel p) { return (Rating) p.readValue(null); } public Rating[] newArray(int n) { return new Rating[n]; } };
}
