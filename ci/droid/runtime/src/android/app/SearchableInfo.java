package android.app;

/** The runtime keeps no searchable.xml registry, so SearchManager hands out none; androidx SearchView carries on without it. */
public final class SearchableInfo implements android.os.Parcelable {
    private SearchableInfo() {}
    public android.content.ComponentName getSearchActivity() { return null; }
    public String getSuggestAuthority() { return null; }
    public String getSuggestPath() { return null; }
    public String getSuggestSelection() { return null; }
    public String getSuggestIntentAction() { return null; }
    public String getSuggestIntentData() { return null; }
    public int getSuggestThreshold() { return 0; }
    public int getHintId() { return 0; }
    public int getSettingsDescriptionId() { return 0; }
    public int getVoiceSearchMode() { return 0; }
    public boolean getVoiceSearchEnabled() { return false; }
    public boolean getVoiceSearchLaunchWebSearch() { return false; }
    public boolean getVoiceSearchLaunchRecognizer() { return false; }
    public int getVoiceLanguageModeId() { return 0; }
    public int getVoicePromptTextId() { return 0; }
    public int getVoiceLanguageId() { return 0; }
    public int getVoiceMaxResults() { return 0; }
    public int getInputType() { return 1; }
    public int getImeOptions() { return 3; }
    public boolean shouldRewriteQueryFromData() { return false; }
    public boolean shouldRewriteQueryFromText() { return false; }
    public boolean queryAfterZeroResults() { return false; }
    public boolean autoUrlDetect() { return false; }
    public boolean shouldIncludeInGlobalSearch() { return false; }
    public int describeContents() { return 0; }
    public void writeToParcel(android.os.Parcel p, int f) {}
}
