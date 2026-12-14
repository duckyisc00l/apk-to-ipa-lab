package android.nfc;

/** Android's NFC API (reader mode, tag dispatch, card emulation) has no iPhone counterpart an ordinary app can use, so there is no adapter, as on a phone without NFC. */
public final class NfcAdapter {
    public static final String ACTION_NDEF_DISCOVERED = "android.nfc.action.NDEF_DISCOVERED", ACTION_TECH_DISCOVERED = "android.nfc.action.TECH_DISCOVERED",
            ACTION_TAG_DISCOVERED = "android.nfc.action.TAG_DISCOVERED", ACTION_ADAPTER_STATE_CHANGED = "android.nfc.action.ADAPTER_STATE_CHANGED",
            EXTRA_TAG = "android.nfc.extra.TAG", EXTRA_NDEF_MESSAGES = "android.nfc.extra.NDEF_MESSAGES", EXTRA_ID = "android.nfc.extra.ID",
            EXTRA_ADAPTER_STATE = "android.nfc.extra.ADAPTER_STATE";
    public static final int STATE_OFF = 1, STATE_TURNING_ON = 2, STATE_ON = 3, STATE_TURNING_OFF = 4;
    public static final int FLAG_READER_NFC_A = 1, FLAG_READER_NFC_B = 2, FLAG_READER_NFC_F = 4, FLAG_READER_NFC_V = 8, FLAG_READER_NFC_BARCODE = 16,
            FLAG_READER_SKIP_NDEF_CHECK = 128, FLAG_READER_NO_PLATFORM_SOUNDS = 256;
    private NfcAdapter() {}
    public static NfcAdapter getDefaultAdapter(android.content.Context c) { return null; }
    @Deprecated public static NfcAdapter getDefaultAdapter() { return null; }
    public boolean isEnabled() { return false; }
}
