package android.provider;

import android.net.Uri;

/** The calendar provider's addresses. iPhone apps can't read the phone's calendars through them, so queries find no rows. */
public final class CalendarContract {
    public static final String AUTHORITY = "com.android.calendar", CALLER_IS_SYNCADAPTER = "caller_is_syncadapter", ACCOUNT_TYPE_LOCAL = "LOCAL",
        ACTION_EVENT_REMINDER = "android.intent.action.EVENT_REMINDER", ACTION_HANDLE_CUSTOM_EVENT = "android.provider.calendar.action.HANDLE_CUSTOM_EVENT",
        EXTRA_EVENT_BEGIN_TIME = "beginTime", EXTRA_EVENT_END_TIME = "endTime", EXTRA_EVENT_ALL_DAY = "allDay", EXTRA_CUSTOM_APP_URI = "customAppUri";
    public static final Uri CONTENT_URI = Uri.parse("content://" + AUTHORITY);
    private CalendarContract() {}
    public static final class Calendars { public static final Uri CONTENT_URI = Uri.parse("content://" + AUTHORITY + "/calendars"); public static final String DEFAULT_SORT_ORDER = "calendar_displayName", NAME = "name", CALENDAR_LOCATION = "calendar_location"; private Calendars() {} }
    public static final class Events {
        public static final Uri CONTENT_URI = Uri.parse("content://" + AUTHORITY + "/events"), CONTENT_EXCEPTION_URI = Uri.parse("content://" + AUTHORITY + "/exception");
        public static final String _ID = "_id", CALENDAR_ID = "calendar_id", TITLE = "title", DESCRIPTION = "description", EVENT_LOCATION = "eventLocation", DTSTART = "dtstart", DTEND = "dtend",
            DURATION = "duration", EVENT_TIMEZONE = "eventTimezone", ALL_DAY = "allDay", RRULE = "rrule", DELETED = "deleted";
        private Events() {}
    }
    public static final class Instances {
        public static final Uri CONTENT_URI = Uri.parse("content://" + AUTHORITY + "/instances/when"), CONTENT_BY_DAY_URI = Uri.parse("content://" + AUTHORITY + "/instances/whenbyday"),
            CONTENT_SEARCH_URI = Uri.parse("content://" + AUTHORITY + "/instances/search"), CONTENT_SEARCH_BY_DAY_URI = Uri.parse("content://" + AUTHORITY + "/instances/searchbyday");
        public static final String BEGIN = "begin", END = "end", EVENT_ID = "event_id", START_DAY = "startDay", END_DAY = "endDay";
        public static android.database.Cursor query(android.content.ContentResolver cr, String[] projection, long begin, long end) { return new android.database.MatrixCursor(projection == null ? new String[0] : projection); }
        public static android.database.Cursor query(android.content.ContentResolver cr, String[] projection, long begin, long end, String searchQuery) { return query(cr, projection, begin, end); }
        private Instances() {}
    }
    public static final class Attendees { public static final Uri CONTENT_URI = Uri.parse("content://" + AUTHORITY + "/attendees"); private Attendees() {}
        public static android.database.Cursor query(android.content.ContentResolver cr, long eventId, String[] projection) { return new android.database.MatrixCursor(projection == null ? new String[0] : projection); } }
    public static final class Reminders { public static final Uri CONTENT_URI = Uri.parse("content://" + AUTHORITY + "/reminders"); public static final int MINUTES_DEFAULT = -1; private Reminders() {}
        public static android.database.Cursor query(android.content.ContentResolver cr, long eventId, String[] projection) { return new android.database.MatrixCursor(projection == null ? new String[0] : projection); } }
    public static final class CalendarAlerts { public static final Uri CONTENT_URI = Uri.parse("content://" + AUTHORITY + "/calendar_alerts"), CONTENT_URI_BY_INSTANCE = Uri.parse("content://" + AUTHORITY + "/calendar_alerts/by_instance"); private CalendarAlerts() {} }
    public static final class Colors { public static final Uri CONTENT_URI = Uri.parse("content://" + AUTHORITY + "/colors"); private Colors() {} }
    public static final class ExtendedProperties { public static final Uri CONTENT_URI = Uri.parse("content://" + AUTHORITY + "/extendedproperties"); private ExtendedProperties() {} }
    public static final class EventDays { public static final Uri CONTENT_URI = Uri.parse("content://" + AUTHORITY + "/instances/groupbyday"); private EventDays() {} }
    public static final class SyncState { public static final Uri CONTENT_URI = Uri.parse("content://" + AUTHORITY + "/syncstate"); private SyncState() {} }
    public static final class EventsEntity { public static final Uri CONTENT_URI = Uri.parse("content://" + AUTHORITY + "/event_entities"); private EventsEntity() {} }
    public static final class CalendarCache { public static final Uri URI = Uri.parse("content://" + AUTHORITY + "/properties"); public static final String KEY_TIMEZONE_TYPE = "timezoneType", TIMEZONE_TYPE_AUTO = "auto", TIMEZONE_TYPE_HOME = "home"; private CalendarCache() {} }
}
