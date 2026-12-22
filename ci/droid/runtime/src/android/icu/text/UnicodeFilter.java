package android.icu.text;

/** ICU's filter of the characters a transliterator touches (kept for the API; every character is touched) */
public abstract class UnicodeFilter { public abstract boolean contains(int c); }
