package lab.droid.ios;

import lab.droid.Droid;
import lab.droid.TextInput;
import org.robovm.apple.coregraphics.CGRect;
import org.robovm.apple.uikit.*;

/**
 * An invisible view that takes the iPhone keyboard for a view that types through its own InputConnection
 * (Compose text fields, terminals). UIKit's UIKeyInput gives each key as insertText / deleteBackward, which
 * lab.droid.TextInput hands to the app the way an Android keyboard would. The keyboard's kind, return key,
 * capitals and autocorrection follow the app's EditorInfo, as for EditText's native fields.
 */
final class IKeyInput extends UIView implements UIKeyInput {
    TextInput session;
    private UIKeyboardType kbType = UIKeyboardType.Default; private UIReturnKeyType ret = UIReturnKeyType.Default;
    private UITextAutocapitalizationType caps = UITextAutocapitalizationType.Sentences; private UITextAutocorrectionType correct = UITextAutocorrectionType.Default;
    private boolean secure;

    IKeyInput() { super(new CGRect(-10, -10, 1, 1)); setUserInteractionEnabled(false); setAlpha(0); }

    /** the keyboard settings an Android app asks for in EditorInfo.inputType and imeOptions */
    void configure(TextInput t) {
        session = t;
        int type = t.inputType(), cls = type & 0xF, var = type & 0xFF0;
        kbType = cls == 0 ? UIKeyboardType.ASCIICapable
            : cls == 2 ? ((type & 0x3000) != 0 ? ((type & 0x1000) != 0 ? UIKeyboardType.NumbersAndPunctuation : UIKeyboardType.DecimalPad) : UIKeyboardType.NumberPad)
            : cls == 3 ? UIKeyboardType.PhonePad
            : var == 0x20 || var == 0xD0 ? UIKeyboardType.EmailAddress : var == 0x10 ? UIKeyboardType.URL : UIKeyboardType.Default;
        secure = cls == 1 && (var == 0x80 || var == 0xE0) || (cls == 2 && var == 0x10);   // a visible password (0x90) shows its letters
        correct = cls == 0 || (type & 0x80000) != 0 || var == 0x80 || var == 0x90 || var == 0xE0 || var == 0x20 || var == 0x10 || cls != 1 ? UITextAutocorrectionType.No : UITextAutocorrectionType.Default;
        caps = cls != 1 ? UITextAutocapitalizationType.None : (type & 0x1000) != 0 ? UITextAutocapitalizationType.AllCharacters
            : (type & 0x2000) != 0 ? UITextAutocapitalizationType.Words : (type & 0x4000) != 0 ? UITextAutocapitalizationType.Sentences : UITextAutocapitalizationType.None;
        switch (t.returnAction()) {
            case 2: ret = UIReturnKeyType.Go; break;
            case 3: ret = UIReturnKeyType.Search; break;
            case 4: ret = UIReturnKeyType.Send; break;
            case 5: ret = UIReturnKeyType.Next; break;
            case 6: ret = UIReturnKeyType.Done; break;
            default: ret = UIReturnKeyType.Default;
        }
        if (isFirstResponder()) reloadInputViews();
    }

    @Override public boolean canBecomeFirstResponder() { return true; }

    // ---- UIKeyInput ----
    @Override public boolean hasText() { return session != null && session.hasText(); }
    @Override public void insertText(String text) {
        if (session == null) return;
        long t0 = Droid.perf ? System.nanoTime() : 0;
        session.insert(text);
        if (Droid.perf && System.nanoTime() - t0 > 16000000L) Droid.log("perf: a key took " + (System.nanoTime() - t0) / 1000000 + " ms in the app");
    }
    @Override public void deleteBackward() { if (session != null) session.deleteBackward(); }

    // ---- UITextInputTraits: what kind of keyboard ----
    @Override public UITextAutocapitalizationType getAutocapitalizationType() { return caps; }
    @Override public void setAutocapitalizationType(UITextAutocapitalizationType v) { caps = v; }
    @Override public UITextAutocorrectionType getAutocorrectionType() { return correct; }
    @Override public void setAutocorrectionType(UITextAutocorrectionType v) { correct = v; }
    @Override public UITextSpellCheckingType getSpellCheckingType() { return correct == UITextAutocorrectionType.No ? UITextSpellCheckingType.No : UITextSpellCheckingType.Default; }
    @Override public void setSpellCheckingType(UITextSpellCheckingType v) {}
    @Override public UITextSmartQuotesType getSmartQuotesType() { return UITextSmartQuotesType.No; }   // apps expect plain quotes, as Android keyboards type
    @Override public void setSmartQuotesType(UITextSmartQuotesType v) {}
    @Override public UITextSmartDashesType getSmartDashesType() { return UITextSmartDashesType.No; }
    @Override public void setSmartDashesType(UITextSmartDashesType v) {}
    @Override public UITextSmartInsertDeleteType getSmartInsertDeleteType() { return UITextSmartInsertDeleteType.No; }
    @Override public void setSmartInsertDeleteType(UITextSmartInsertDeleteType v) {}
    @Override public UITextInlinePredictionType getInlinePredictionType() { return UITextInlinePredictionType.No; }
    @Override public void setInlinePredictionType(UITextInlinePredictionType v) {}
    @Override public UIKeyboardType getKeyboardType() { return kbType; }
    @Override public void setKeyboardType(UIKeyboardType v) { kbType = v; }
    @Override public UIKeyboardAppearance getKeyboardAppearance() { return UIKeyboardAppearance.Default; }
    @Override public void setKeyboardAppearance(UIKeyboardAppearance v) {}
    @Override public UIReturnKeyType getReturnKeyType() { return ret; }
    @Override public void setReturnKeyType(UIReturnKeyType v) { ret = v; }
    @Override public boolean enablesReturnKeyAutomatically() { return false; }
    @Override public void setEnablesReturnKeyAutomatically(boolean v) {}
    @Override public boolean isSecureTextEntry() { return secure; }
    @Override public void setSecureTextEntry(boolean v) { secure = v; }
    @Override public UITextContentType getTextContentType() { return null; }
    @Override public void setTextContentType(UITextContentType v) {}
    @Override public UITextInputPasswordRules getPasswordRules() { return null; }
    @Override public void setPasswordRules(UITextInputPasswordRules v) {}
}
