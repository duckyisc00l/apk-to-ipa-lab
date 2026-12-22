package com.unity3d.player;

/* JADX INFO: loaded from: classes.dex */
public final class i extends android.app.Dialog implements android.text.TextWatcher, android.view.View.OnClickListener {
    private static int d = 1627389952;
    private static int e = -1;
    public boolean a;
    private android.content.Context b;
    private com.unity3d.player.UnityPlayer c;
    private int f;
    private boolean g;

    private static final class a {
        private static final int a = android.view.View.generateViewId();
        private static final int b = android.view.View.generateViewId();
        private static final int c = android.view.View.generateViewId();
    }

    public i(android.content.Context context, com.unity3d.player.UnityPlayer unityPlayer, java.lang.String str, int i, boolean z, boolean z2, boolean z3, java.lang.String str2, int i2, boolean z4, boolean z5) {
        super(context);
        this.b = null;
        this.c = null;
        this.b = context;
        this.c = unityPlayer;
        android.view.Window window = getWindow();
        this.a = z5;
        window.requestFeature(1);
        android.view.WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.gravity = 80;
        attributes.x = 0;
        attributes.y = 0;
        window.setAttributes(attributes);
        window.setBackgroundDrawable(new android.graphics.drawable.ColorDrawable(0));
        final android.view.View viewCreateSoftInputView = createSoftInputView();
        setContentView(viewCreateSoftInputView);
        window.setLayout(-1, -2);
        window.clearFlags(2);
        window.clearFlags(134217728);
        window.clearFlags(67108864);
        if (!this.a) {
            window.addFlags(32);
            window.addFlags(262144);
        }
        android.widget.EditText editText = (android.widget.EditText) findViewById(com.unity3d.player.i.a.b);
        android.widget.Button button = (android.widget.Button) findViewById(com.unity3d.player.i.a.a);
        a(editText, str, i, z, z2, z3, str2, i2);
        button.setOnClickListener(this);
        this.f = editText.getCurrentTextColor();
        a(z4);
        this.c.getViewTreeObserver().addOnGlobalLayoutListener(new android.view.ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.unity3d.player.i.1
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                if (viewCreateSoftInputView.isShown()) {
                    android.graphics.Rect rect = new android.graphics.Rect();
                    com.unity3d.player.i.this.c.getWindowVisibleDisplayFrame(rect);
                    int[] iArr = new int[2];
                    com.unity3d.player.i.this.c.getLocationOnScreen(iArr);
                    android.graphics.Point point = new android.graphics.Point(rect.left - iArr[0], rect.height() - viewCreateSoftInputView.getHeight());
                    android.graphics.Point point2 = new android.graphics.Point();
                    com.unity3d.player.i.this.getWindow().getWindowManager().getDefaultDisplay().getSize(point2);
                    int height = com.unity3d.player.i.this.c.getHeight() - point2.y;
                    int height2 = com.unity3d.player.i.this.c.getHeight() - point.y;
                    if (height2 != height + viewCreateSoftInputView.getHeight()) {
                        com.unity3d.player.i.this.c.reportSoftInputIsVisible(true);
                    } else {
                        com.unity3d.player.i.this.c.reportSoftInputIsVisible(false);
                    }
                    com.unity3d.player.i.this.c.reportSoftInputArea(new android.graphics.Rect(point.x, point.y, viewCreateSoftInputView.getWidth(), height2));
                }
            }
        });
        editText.setOnFocusChangeListener(new android.view.View.OnFocusChangeListener() { // from class: com.unity3d.player.i.2
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(android.view.View view, boolean z6) {
                if (z6) {
                    com.unity3d.player.i.this.getWindow().setSoftInputMode(5);
                }
            }
        });
        editText.requestFocus();
    }

    private static int a(int i, boolean z, boolean z2, boolean z3) {
        int i2 = (z ? 32768 : 524288) | (z2 ? 131072 : 0) | (z3 ? 128 : 0);
        if (i < 0 || i > 11) {
            return i2;
        }
        int[] iArr = {1, 16385, 12290, 17, 2, 3, 8289, 33, 1, 16417, 17, 8194};
        return (iArr[i] & 2) != 0 ? iArr[i] : iArr[i] | i2;
    }

    private void a(android.widget.EditText editText, java.lang.String str, int i, boolean z, boolean z2, boolean z3, java.lang.String str2, int i2) {
        editText.setImeOptions(6);
        editText.setText(str);
        editText.setHint(str2);
        editText.setHintTextColor(d);
        editText.setInputType(a(i, z, z2, z3));
        editText.setImeOptions(33554432);
        if (i2 > 0) {
            editText.setFilters(new android.text.InputFilter[]{new android.text.InputFilter.LengthFilter(i2)});
        }
        editText.addTextChangedListener(this);
        editText.setSelection(editText.getText().length());
        editText.setClickable(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(java.lang.String str, boolean z) {
        ((android.widget.EditText) findViewById(com.unity3d.player.i.a.b)).setSelection(0, 0);
        this.c.reportSoftInputStr(str, 1, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public java.lang.String b() {
        android.widget.EditText editText = (android.widget.EditText) findViewById(com.unity3d.player.i.a.b);
        if (editText == null) {
            return null;
        }
        return editText.getText().toString();
    }

    public final java.lang.String a() {
        android.view.inputmethod.InputMethodSubtype currentInputMethodSubtype = ((android.view.inputmethod.InputMethodManager) this.b.getSystemService("input_method")).getCurrentInputMethodSubtype();
        if (currentInputMethodSubtype == null) {
            return null;
        }
        java.lang.String locale = currentInputMethodSubtype.getLocale();
        if (locale != null && !locale.equals("")) {
            return locale;
        }
        return currentInputMethodSubtype.getMode() + " " + currentInputMethodSubtype.getExtraValue();
    }

    public final void a(int i) {
        android.widget.EditText editText = (android.widget.EditText) findViewById(com.unity3d.player.i.a.b);
        if (editText != null) {
            if (i > 0) {
                editText.setFilters(new android.text.InputFilter[]{new android.text.InputFilter.LengthFilter(i)});
            } else {
                editText.setFilters(new android.text.InputFilter[0]);
            }
        }
    }

    public final void a(int i, int i2) {
        int i3;
        android.widget.EditText editText = (android.widget.EditText) findViewById(com.unity3d.player.i.a.b);
        if (editText == null || editText.getText().length() < (i3 = i2 + i)) {
            return;
        }
        editText.setSelection(i, i3);
    }

    public final void a(java.lang.String str) {
        android.widget.EditText editText = (android.widget.EditText) findViewById(com.unity3d.player.i.a.b);
        if (editText != null) {
            editText.setText(str);
            editText.setSelection(str.length());
        }
    }

    public final void a(boolean z) {
        this.g = z;
        android.widget.EditText editText = (android.widget.EditText) findViewById(com.unity3d.player.i.a.b);
        android.widget.Button button = (android.widget.Button) findViewById(com.unity3d.player.i.a.a);
        android.view.View viewFindViewById = findViewById(com.unity3d.player.i.a.c);
        if (z) {
            editText.setBackgroundColor(0);
            editText.setTextColor(0);
            editText.setCursorVisible(false);
            editText.setHighlightColor(0);
            editText.setOnClickListener(this);
            editText.setLongClickable(false);
            button.setTextColor(0);
            viewFindViewById.setBackgroundColor(0);
            viewFindViewById.setOnClickListener(this);
            return;
        }
        editText.setBackgroundColor(e);
        editText.setTextColor(this.f);
        editText.setCursorVisible(true);
        editText.setOnClickListener(null);
        editText.setLongClickable(true);
        button.setClickable(true);
        button.setTextColor(this.f);
        viewFindViewById.setBackgroundColor(e);
        viewFindViewById.setOnClickListener(null);
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(android.text.Editable editable) {
        this.c.reportSoftInputStr(editable.toString(), 0, false);
        android.widget.EditText editText = (android.widget.EditText) findViewById(com.unity3d.player.i.a.b);
        int selectionStart = editText.getSelectionStart();
        this.c.reportSoftInputSelection(selectionStart, editText.getSelectionEnd() - selectionStart);
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(java.lang.CharSequence charSequence, int i, int i2, int i3) {
    }

    protected final android.view.View createSoftInputView() {
        android.widget.RelativeLayout relativeLayout = new android.widget.RelativeLayout(this.b);
        relativeLayout.setLayoutParams(new android.view.ViewGroup.LayoutParams(-1, -1));
        relativeLayout.setBackgroundColor(e);
        relativeLayout.setId(com.unity3d.player.i.a.c);
        android.widget.EditText editText = new android.widget.EditText(this.b) { // from class: com.unity3d.player.i.3
            @Override // android.widget.TextView, android.view.View
            public final boolean onKeyPreIme(int i, android.view.KeyEvent keyEvent) {
                if (i == 4) {
                    com.unity3d.player.i iVar = com.unity3d.player.i.this;
                    iVar.a(iVar.b(), true);
                    return true;
                }
                if (i == 84) {
                    return true;
                }
                return super.onKeyPreIme(i, keyEvent);
            }

            @Override // android.widget.TextView
            protected final void onSelectionChanged(int i, int i2) {
                com.unity3d.player.i.this.c.reportSoftInputSelection(i, i2 - i);
            }

            @Override // android.widget.TextView, android.view.View
            public final void onWindowFocusChanged(boolean z) {
                super.onWindowFocusChanged(z);
                if (z) {
                    ((android.view.inputmethod.InputMethodManager) com.unity3d.player.i.this.b.getSystemService("input_method")).showSoftInput(this, 0);
                }
            }
        };
        android.widget.RelativeLayout.LayoutParams layoutParams = new android.widget.RelativeLayout.LayoutParams(-1, -2);
        layoutParams.addRule(15);
        layoutParams.addRule(0, com.unity3d.player.i.a.a);
        editText.setLayoutParams(layoutParams);
        editText.setId(com.unity3d.player.i.a.b);
        relativeLayout.addView(editText);
        android.widget.Button button = new android.widget.Button(this.b);
        button.setText(this.b.getResources().getIdentifier("ok", "string", com.unity3d.services.core.request.metrics.MetricCommonTags.METRIC_COMMON_TAG_PLATFORM_ANDROID));
        android.widget.RelativeLayout.LayoutParams layoutParams2 = new android.widget.RelativeLayout.LayoutParams(-2, -2);
        layoutParams2.addRule(15);
        layoutParams2.addRule(11);
        button.setLayoutParams(layoutParams2);
        button.setId(com.unity3d.player.i.a.a);
        button.setBackgroundColor(0);
        relativeLayout.addView(button);
        ((android.widget.EditText) relativeLayout.findViewById(com.unity3d.player.i.a.b)).setOnEditorActionListener(new android.widget.TextView.OnEditorActionListener() { // from class: com.unity3d.player.i.4
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(android.widget.TextView textView, int i, android.view.KeyEvent keyEvent) {
                if (i == 6) {
                    com.unity3d.player.i iVar = com.unity3d.player.i.this;
                    iVar.a(iVar.b(), false);
                }
                return false;
            }
        });
        relativeLayout.setPadding(16, 16, 16, 16);
        return relativeLayout;
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final boolean dispatchTouchEvent(android.view.MotionEvent motionEvent) {
        if (this.a || !(motionEvent.getAction() == 4 || this.g)) {
            return super.dispatchTouchEvent(motionEvent);
        }
        return true;
    }

    @Override // android.app.Dialog
    public final void onBackPressed() {
        a(b(), true);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(android.view.View view) {
        a(b(), false);
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(java.lang.CharSequence charSequence, int i, int i2, int i3) {
    }
}
