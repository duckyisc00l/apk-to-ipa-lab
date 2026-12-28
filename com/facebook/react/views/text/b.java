package com.facebook.react.views.text;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final com.facebook.react.views.text.b f14882a = new com.facebook.react.views.text.b();

    private b() {
    }

    public static final com.facebook.react.bridge.WritableArray a(java.lang.CharSequence charSequence, android.text.Layout layout, android.content.Context context) {
        p206z5.l.f(charSequence, "text");
        p206z5.l.f(layout, "layout");
        p206z5.l.f(context, "context");
        android.util.DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        com.facebook.react.bridge.WritableArray writableArrayCreateArray = com.facebook.react.bridge.Arguments.createArray();
        p206z5.l.e(writableArrayCreateArray, "createArray(...)");
        android.text.TextPaint textPaint = new android.text.TextPaint(layout.getPaint());
        textPaint.setTextSize(textPaint.getTextSize() * 100.0f);
        android.graphics.Rect rect = new android.graphics.Rect();
        int i8 = 0;
        int i9 = 1;
        textPaint.getTextBounds("T", 0, 1, rect);
        float fHeight = (rect.height() / 100.0f) / displayMetrics.density;
        android.graphics.Rect rect2 = new android.graphics.Rect();
        java.lang.String str = "x";
        textPaint.getTextBounds("x", 0, 1, rect2);
        float fHeight2 = (rect2.height() / 100.0f) / displayMetrics.density;
        int lineCount = layout.getLineCount();
        while (i8 < lineCount) {
            float lineWidth = (charSequence.length() <= 0 || charSequence.charAt(layout.getLineEnd(i8) - i9) != '\n') ? layout.getLineWidth(i8) : layout.getLineMax(i8);
            android.graphics.Rect rect3 = new android.graphics.Rect();
            layout.getLineBounds(i8, rect3);
            com.facebook.react.bridge.WritableMap writableMapCreateMap = com.facebook.react.bridge.Arguments.createMap();
            p206z5.l.e(writableMapCreateMap, "createMap(...)");
            com.facebook.react.bridge.ReadableMapBuilder readableMapBuilder = new com.facebook.react.bridge.ReadableMapBuilder(writableMapCreateMap);
            readableMapBuilder.put(str, layout.getLineLeft(i8) / displayMetrics.density);
            readableMapBuilder.put("y", rect3.top / displayMetrics.density);
            readableMapBuilder.put("width", lineWidth / displayMetrics.density);
            readableMapBuilder.put("height", rect3.height() / displayMetrics.density);
            readableMapBuilder.put("descender", layout.getLineDescent(i8) / displayMetrics.density);
            readableMapBuilder.put("ascender", (-layout.getLineAscent(i8)) / displayMetrics.density);
            readableMapBuilder.put("baseline", layout.getLineBaseline(i8) / displayMetrics.density);
            readableMapBuilder.put("capHeight", fHeight);
            readableMapBuilder.put("xHeight", fHeight2);
            readableMapBuilder.put("text", charSequence.subSequence(layout.getLineStart(i8), layout.getLineEnd(i8)).toString());
            writableArrayCreateArray.pushMap(writableMapCreateMap);
            i8++;
            str = str;
            lineCount = lineCount;
            i9 = 1;
        }
        return writableArrayCreateArray;
    }
}
