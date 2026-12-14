package android.provider;

import android.net.Uri;

/** The contacts provider's addresses. iPhone apps can't read the phone's address book through them, so queries find no rows. */
public final class ContactsContract {
    public static final String AUTHORITY = "com.android.contacts", CALLER_IS_SYNCADAPTER = "caller_is_syncadapter", DIRECTORY_PARAM_KEY = "directory",
        LIMIT_PARAM_KEY = "limit", PRIMARY_ACCOUNT_NAME = "name_for_primary_account", PRIMARY_ACCOUNT_TYPE = "type_for_primary_account",
        REMOVE_DUPLICATE_ENTRIES = "remove_duplicate_entries", DEFERRED_SNIPPETING = "deferred_snippeting", DEFERRED_SNIPPETING_QUERY = "deferred_snippeting_query";
    public static final Uri AUTHORITY_URI = Uri.parse("content://" + AUTHORITY);
    private ContactsContract() {}
    static Uri u(String path) { return Uri.withAppendedPath(AUTHORITY_URI, path); }

    public static boolean isProfileId(long id) { return id >= Profile.MIN_ID; }

    public interface ContactsColumns { String DISPLAY_NAME = "display_name", HAS_PHONE_NUMBER = "has_phone_number", IN_VISIBLE_GROUP = "in_visible_group",
        IS_USER_PROFILE = "is_user_profile", LOOKUP_KEY = "lookup", NAME_RAW_CONTACT_ID = "name_raw_contact_id", PHOTO_ID = "photo_id",
        PHOTO_FILE_ID = "photo_file_id", PHOTO_URI = "photo_uri", PHOTO_THUMBNAIL_URI = "photo_thumb_uri", CONTACT_LAST_UPDATED_TIMESTAMP = "contact_last_updated_timestamp", IN_DEFAULT_DIRECTORY = "in_default_directory"; }
    public interface ContactOptionsColumns { String TIMES_CONTACTED = "times_contacted", LAST_TIME_CONTACTED = "last_time_contacted", STARRED = "starred", PINNED = "pinned",
        CUSTOM_RINGTONE = "custom_ringtone", SEND_TO_VOICEMAIL = "send_to_voicemail"; }
    public interface ContactStatusColumns { String CONTACT_PRESENCE = "contact_presence", CONTACT_CHAT_CAPABILITY = "contact_chat_capability", CONTACT_STATUS = "contact_status",
        CONTACT_STATUS_TIMESTAMP = "contact_status_ts", CONTACT_STATUS_RES_PACKAGE = "contact_status_res_package", CONTACT_STATUS_LABEL = "contact_status_label", CONTACT_STATUS_ICON = "contact_status_icon"; }
    public interface ContactNameColumns { String DISPLAY_NAME_SOURCE = "display_name_source", DISPLAY_NAME_PRIMARY = "display_name", DISPLAY_NAME_ALTERNATIVE = "display_name_alt",
        PHONETIC_NAME_STYLE = "phonetic_name_style", PHONETIC_NAME = "phonetic_name", SORT_KEY_PRIMARY = "sort_key", SORT_KEY_ALTERNATIVE = "sort_key_alt"; }
    public interface ContactCounts { String EXTRA_ADDRESS_BOOK_INDEX = "android.provider.extra.ADDRESS_BOOK_INDEX", EXTRA_ADDRESS_BOOK_INDEX_TITLES = "android.provider.extra.ADDRESS_BOOK_INDEX_TITLES",
        EXTRA_ADDRESS_BOOK_INDEX_COUNTS = "android.provider.extra.ADDRESS_BOOK_INDEX_COUNTS"; }
    public interface DisplayNameSources { int UNDEFINED = 0, EMAIL = 10, PHONE = 20, ORGANIZATION = 30, NICKNAME = 35, STRUCTURED_PHONETIC_NAME = 37, STRUCTURED_NAME = 40; }
    public interface FullNameStyle { int UNDEFINED = 0, WESTERN = 1, CJK = 2, CHINESE = 3, JAPANESE = 4, KOREAN = 5; }
    public interface PhoneticNameStyle { int UNDEFINED = 0, PINYIN = 3, JAPANESE = 4, KOREAN = 5; }
    public interface SyncColumns { String ACCOUNT_NAME = "account_name", ACCOUNT_TYPE = "account_type", SOURCE_ID = "sourceid", VERSION = "version", DIRTY = "dirty"; }
    public interface BaseSyncColumns { String SYNC1 = "sync1", SYNC2 = "sync2", SYNC3 = "sync3", SYNC4 = "sync4"; }
    public interface RawContactsColumns { String CONTACT_ID = "contact_id", DATA_SET = "data_set", AGGREGATION_MODE = "aggregation_mode", DELETED = "deleted",
        RAW_CONTACT_IS_READ_ONLY = "raw_contact_is_read_only", RAW_CONTACT_IS_USER_PROFILE = "raw_contact_is_user_profile", ACCOUNT_TYPE_AND_DATA_SET = "account_type_and_data_set", METADATA_DIRTY = "metadata_dirty"; }
    public interface DataColumns { String MIMETYPE = "mimetype", RAW_CONTACT_ID = "raw_contact_id", IS_PRIMARY = "is_primary", IS_SUPER_PRIMARY = "is_super_primary",
        IS_READ_ONLY = "is_read_only", DATA_VERSION = "data_version", DATA1 = "data1", DATA2 = "data2", DATA3 = "data3", DATA4 = "data4", DATA5 = "data5", DATA6 = "data6",
        DATA7 = "data7", DATA8 = "data8", DATA9 = "data9", DATA10 = "data10", DATA11 = "data11", DATA12 = "data12", DATA13 = "data13", DATA14 = "data14", DATA15 = "data15",
        SYNC1 = "data_sync1", SYNC2 = "data_sync2", SYNC3 = "data_sync3", SYNC4 = "data_sync4", HASH_ID = "hash_id"; }
    public interface DataColumnsWithJoins extends BaseColumns, DataColumns, StatusColumns, RawContactsColumns, ContactsColumns, ContactNameColumns, ContactOptionsColumns, ContactStatusColumns {}
    public interface StatusColumns { String PRESENCE = "mode", CHAT_CAPABILITY = "chat_capability", STATUS = "status", STATUS_TIMESTAMP = "status_ts",
        STATUS_RES_PACKAGE = "status_res_package", STATUS_LABEL = "status_label", STATUS_ICON = "status_icon";
        int OFFLINE = 0, INVISIBLE = 1, AWAY = 2, IDLE = 3, DO_NOT_DISTURB = 4, AVAILABLE = 5;
        int CAPABILITY_HAS_VIDEO = 1, CAPABILITY_HAS_VOICE = 2, CAPABILITY_HAS_CAMERA = 4; }
    public interface PhoneLookupColumns { String NUMBER = "number", TYPE = "type", LABEL = "label", NORMALIZED_NUMBER = "normalized_number", CONTACT_ID = "contact_id", DATA_ID = "data_id"; }
    public interface GroupsColumns { String TITLE = "title", NOTES = "notes", SYSTEM_ID = "system_id", SUMMARY_COUNT = "summ_count", GROUP_VISIBLE = "group_visible",
        DELETED = "deleted", SHOULD_SYNC = "should_sync", AUTO_ADD = "auto_add", FAVORITES = "favorites", GROUP_IS_READ_ONLY = "group_is_read_only", DATA_SET = "data_set", ACCOUNT_TYPE_AND_DATA_SET = "account_type_and_data_set", TITLE_RES = "title_res", RES_PACKAGE = "res_package"; }

    public static class Contacts implements BaseColumns, ContactsColumns, ContactOptionsColumns, ContactNameColumns, ContactStatusColumns {
        public static final Uri CONTENT_URI = u("contacts"), CONTENT_LOOKUP_URI = u("contacts/lookup"), CONTENT_VCARD_URI = u("contacts/as_vcard"),
            CONTENT_MULTI_VCARD_URI = u("contacts/as_multi_vcard"), CONTENT_FILTER_URI = u("contacts/filter"), CONTENT_STREQUENT_URI = u("contacts/strequent"),
            CONTENT_FREQUENT_URI = u("contacts/frequent"), CONTENT_STREQUENT_FILTER_URI = u("contacts/strequent/filter"), CONTENT_GROUP_URI = u("contacts/group"),
            ENTERPRISE_CONTENT_FILTER_URI = u("contacts/filter_enterprise"), CORP_CONTENT_URI = u("contacts_corp");
        public static final String CONTENT_TYPE = "vnd.android.cursor.dir/contact", CONTENT_ITEM_TYPE = "vnd.android.cursor.item/contact", CONTENT_VCARD_TYPE = "text/x-vcard", QUERY_PARAMETER_VCARD_NO_PHOTO = "no_photo";
        protected Contacts() {}
        public static Uri getLookupUri(android.content.ContentResolver resolver, Uri contactUri) { return null; }
        public static Uri getLookupUri(long contactId, String lookupKey) { return lookupKey == null ? null : Uri.withAppendedPath(Uri.withAppendedPath(CONTENT_LOOKUP_URI, lookupKey), String.valueOf(contactId)); }
        public static Uri lookupContact(android.content.ContentResolver resolver, Uri lookupUri) { return null; }
        public static void markAsContacted(android.content.ContentResolver resolver, long contactId) {}
        public static boolean isEnterpriseContactId(long contactId) { return false; }
        public static java.io.InputStream openContactPhotoInputStream(android.content.ContentResolver cr, Uri contactUri, boolean preferHighres) { return null; }
        public static java.io.InputStream openContactPhotoInputStream(android.content.ContentResolver cr, Uri contactUri) { return null; }
        public static final class Data implements BaseColumns, DataColumns { public static final String CONTENT_DIRECTORY = "data"; private Data() {} }
        public static final class Photo implements BaseColumns, DataColumnsWithJoins { public static final String CONTENT_DIRECTORY = "photo", DISPLAY_PHOTO = "display_photo", PHOTO_FILE_ID = "data14", PHOTO = "data15"; private Photo() {} }
        public static final class Entity implements BaseColumns, ContactsColumns, ContactNameColumns, RawContactsColumns, BaseSyncColumns, SyncColumns, DataColumns, StatusColumns, ContactOptionsColumns, ContactStatusColumns {
            public static final String CONTENT_DIRECTORY = "entities", RAW_CONTACT_ID = "raw_contact_id", DATA_ID = "data_id"; private Entity() {} }
        public static final class AggregationSuggestions implements BaseColumns, ContactsColumns, ContactOptionsColumns, ContactStatusColumns { public static final String CONTENT_DIRECTORY = "suggestions"; private AggregationSuggestions() {} }
    }
    public static final class RawContacts implements BaseColumns, RawContactsColumns, ContactOptionsColumns, ContactNameColumns, SyncColumns {
        public static final Uri CONTENT_URI = u("raw_contacts");
        public static final String CONTENT_TYPE = "vnd.android.cursor.dir/raw_contact", CONTENT_ITEM_TYPE = "vnd.android.cursor.item/raw_contact";
        public static final int AGGREGATION_MODE_DEFAULT = 0, AGGREGATION_MODE_IMMEDIATE = 1, AGGREGATION_MODE_SUSPENDED = 2, AGGREGATION_MODE_DISABLED = 3;
        private RawContacts() {}
        public static Uri getContactLookupUri(android.content.ContentResolver resolver, Uri rawContactUri) { return null; }
        public static final class Data implements BaseColumns, DataColumns { public static final String CONTENT_DIRECTORY = "data"; private Data() {} }
        public static final class Entity implements BaseColumns, DataColumns { public static final String CONTENT_DIRECTORY = "entity", DATA_ID = "data_id"; private Entity() {} }
        public static final class DisplayPhoto { public static final String CONTENT_DIRECTORY = "display_photo"; private DisplayPhoto() {} }
    }
    public static final class Data implements DataColumnsWithJoins {
        public static final Uri CONTENT_URI = u("data"), ENTERPRISE_CONTENT_URI = u("data_enterprise");
        public static final String CONTENT_TYPE = "vnd.android.cursor.dir/data", VISIBLE_CONTACTS_ONLY = "visible_contacts_only";
        private Data() {}
        public static Uri getContactLookupUri(android.content.ContentResolver resolver, Uri dataUri) { return null; }
    }
    public static final class RawContactsEntity implements BaseColumns, DataColumns, RawContactsColumns {
        public static final Uri CONTENT_URI = u("raw_contact_entities"), PROFILE_CONTENT_URI = u("profile/raw_contact_entities");
        public static final String CONTENT_TYPE = "vnd.android.cursor.dir/raw_contact_entity", DATA_ID = "data_id"; private RawContactsEntity() {}
    }
    public static final class PhoneLookup implements BaseColumns, PhoneLookupColumns, ContactsColumns, ContactOptionsColumns, ContactNameColumns {
        public static final Uri CONTENT_FILTER_URI = u("phone_lookup"), ENTERPRISE_CONTENT_FILTER_URI = u("phone_lookup_enterprise");
        public static final String CONTENT_TYPE = "vnd.android.cursor.dir/phone_lookup", QUERY_PARAMETER_SIP_ADDRESS = "sip"; private PhoneLookup() {}
    }
    public static final class Groups implements BaseColumns, GroupsColumns, SyncColumns {
        public static final Uri CONTENT_URI = u("groups"), CONTENT_SUMMARY_URI = u("groups_summary");
        public static final String CONTENT_TYPE = "vnd.android.cursor.dir/group", CONTENT_ITEM_TYPE = "vnd.android.cursor.item/group"; private Groups() {}
    }
    public static final class AggregationExceptions implements BaseColumns {
        public static final Uri CONTENT_URI = u("aggregation_exceptions");
        public static final String CONTENT_TYPE = "vnd.android.cursor.dir/aggregation_exception", CONTENT_ITEM_TYPE = "vnd.android.cursor.item/aggregation_exception",
            TYPE = "type", RAW_CONTACT_ID1 = "raw_contact_id1", RAW_CONTACT_ID2 = "raw_contact_id2";
        public static final int TYPE_AUTOMATIC = 0, TYPE_KEEP_TOGETHER = 1, TYPE_KEEP_SEPARATE = 2; private AggregationExceptions() {}
    }
    public static final class Settings implements SyncColumns {
        public static final Uri CONTENT_URI = u("settings");
        public static final String CONTENT_TYPE = "vnd.android.cursor.dir/setting", CONTENT_ITEM_TYPE = "vnd.android.cursor.item/setting",
            DATA_SET = "data_set", SHOULD_SYNC = "should_sync", UNGROUPED_VISIBLE = "ungrouped_visible", ANY_UNSYNCED = "any_unsynced", UNGROUPED_COUNT = "summ_count", UNGROUPED_WITH_PHONES = "summ_phones";
        public static final String ACTION_SET_DEFAULT_ACCOUNT = "android.provider.action.SET_DEFAULT_ACCOUNT"; private Settings() {}
    }
    public static final class Profile implements BaseColumns, ContactsColumns, ContactOptionsColumns, ContactNameColumns, ContactStatusColumns {
        public static final Uri CONTENT_URI = u("profile"), CONTENT_VCARD_URI = u("profile/as_vcard"), CONTENT_RAW_CONTACTS_URI = u("profile/raw_contacts");
        public static final long MIN_ID = Long.MAX_VALUE - Integer.MAX_VALUE; private Profile() {}
    }
    public static final class Directory implements BaseColumns {
        public static final Uri CONTENT_URI = u("directories"), ENTERPRISE_CONTENT_URI = u("directories_enterprise");
        public static final String CONTENT_TYPE = "vnd.android.cursor.dir/contact_directories", CONTENT_ITEM_TYPE = "vnd.android.cursor.item/contact_directory",
            PACKAGE_NAME = "packageName", TYPE_RESOURCE_ID = "typeResourceId", DISPLAY_NAME = "displayName", DIRECTORY_AUTHORITY = "authority", ACCOUNT_TYPE = "accountType", ACCOUNT_NAME = "accountName",
            EXPORT_SUPPORT = "exportSupport", SHORTCUT_SUPPORT = "shortcutSupport", PHOTO_SUPPORT = "photoSupport", CALLER_PACKAGE_PARAM_KEY = "callerPackage";
        public static final long DEFAULT = 0, LOCAL_INVISIBLE = 1, ENTERPRISE_DEFAULT = 1000000000, ENTERPRISE_LOCAL_INVISIBLE = 1000000001;
        private Directory() {}
        public static boolean isRemoteDirectoryId(long id) { return id != DEFAULT && id != LOCAL_INVISIBLE && id != ENTERPRISE_DEFAULT && id != ENTERPRISE_LOCAL_INVISIBLE; }
        public static boolean isEnterpriseDirectoryId(long id) { return id >= ENTERPRISE_DEFAULT; }
        public static void notifyDirectoryChange(android.content.ContentResolver resolver) {}
    }
    public static final class SearchSnippets { public static final String SNIPPET = "snippet", DEFERRED_SNIPPETING_KEY = "deferred_snippeting"; private SearchSnippets() {} }
    public static final class ProviderStatus { public static final Uri CONTENT_URI = u("provider_status"); public static final String CONTENT_TYPE = "vnd.android.cursor.dir/provider_status", STATUS = "status", DATABASE_CREATION_TIMESTAMP = "database_creation_timestamp";
        public static final int STATUS_NORMAL = 0, STATUS_BUSY = 1, STATUS_EMPTY = 2; private ProviderStatus() {} }
    public static final class DeletedContacts { public static final Uri CONTENT_URI = u("deleted_contacts"); public static final String CONTACT_ID = "contact_id", CONTACT_DELETED_TIMESTAMP = "contact_deleted_timestamp"; private DeletedContacts() {} }
    public static final class PinnedPositions { public static final int UNPINNED = 0, DEMOTED = -1; private PinnedPositions() {} public static void undemote(android.content.ContentResolver cr, long contactId) {} public static void pin(android.content.ContentResolver cr, long contactId, int position) {} }
    public static final class QuickContact {
        public static final int MODE_SMALL = 1, MODE_MEDIUM = 2, MODE_LARGE = 3;
        public static final String ACTION_QUICK_CONTACT = "android.provider.action.QUICK_CONTACT", EXTRA_PRIORITIZED_MIMETYPE = "android.provider.extra.PRIORITIZED_MIMETYPE", EXTRA_EXCLUDE_MIMES = "android.provider.extra.EXCLUDE_MIMES", EXTRA_MODE = "android.provider.extra.MODE";
        private QuickContact() {}
        public static void showQuickContact(android.content.Context context, android.view.View target, Uri lookupUri, int mode, String[] excludeMimes) {}
        public static void showQuickContact(android.content.Context context, android.graphics.Rect target, Uri lookupUri, int mode, String[] excludeMimes) {}
        public static void showQuickContact(android.content.Context context, android.view.View target, Uri lookupUri, String[] excludeMimes, String prioritizedMimeType) {}
        public static void showQuickContact(android.content.Context context, android.graphics.Rect target, Uri lookupUri, String[] excludeMimes, String prioritizedMimeType) {}
    }
    public static final class DisplayPhoto { public static final Uri CONTENT_URI = u("display_photo"), CONTENT_MAX_DIMENSIONS_URI = u("photo_dimensions"); public static final String DISPLAY_MAX_DIM = "display_max_dim", THUMBNAIL_MAX_DIM = "thumbnail_max_dim"; private DisplayPhoto() {} }

    public static final class Intents {
        public static final String ATTACH_IMAGE = "com.android.contacts.action.ATTACH_IMAGE", INVITE_CONTACT = "com.android.contacts.action.INVITE_CONTACT",
            SHOW_OR_CREATE_CONTACT = "com.android.contacts.action.SHOW_OR_CREATE_CONTACT", SEARCH_SUGGESTION_CLICKED = "android.provider.Contacts.SEARCH_SUGGESTION_CLICKED",
            SEARCH_SUGGESTION_CREATE_CONTACT_CLICKED = "android.provider.Contacts.SEARCH_SUGGESTION_CREATE_CONTACT_CLICKED", SEARCH_SUGGESTION_DIAL_NUMBER_CLICKED = "android.provider.Contacts.SEARCH_SUGGESTION_DIAL_NUMBER_CLICKED",
            EXTRA_FORCE_CREATE = "com.android.contacts.action.FORCE_CREATE", EXTRA_CREATE_DESCRIPTION = "com.android.contacts.action.CREATE_DESCRIPTION",
            ACTION_VOICE_SEND_MESSAGE_TO_CONTACTS = "android.provider.action.VOICE_SEND_MESSAGE_TO_CONTACTS", EXTRA_RECIPIENT_CONTACT_URI = "android.provider.extra.RECIPIENT_CONTACT_URI",
            EXTRA_RECIPIENT_CONTACT_CHAT_ID = "android.provider.extra.RECIPIENT_CONTACT_CHAT_ID", EXTRA_RECIPIENT_CONTACT_NAME = "android.provider.extra.RECIPIENT_CONTACT_NAME";
        private Intents() {}
        public static final class Insert {
            public static final String ACTION = "android.intent.action.INSERT", FULL_MODE = "full_mode", NAME = "name", PHONETIC_NAME = "phonetic_name", COMPANY = "company", JOB_TITLE = "job_title",
                NOTES = "notes", PHONE = "phone", PHONE_TYPE = "phone_type", PHONE_ISPRIMARY = "phone_isprimary", SECONDARY_PHONE = "secondary_phone", SECONDARY_PHONE_TYPE = "secondary_phone_type",
                TERTIARY_PHONE = "tertiary_phone", TERTIARY_PHONE_TYPE = "tertiary_phone_type", EMAIL = "email", EMAIL_TYPE = "email_type", EMAIL_ISPRIMARY = "email_isprimary",
                SECONDARY_EMAIL = "secondary_email", SECONDARY_EMAIL_TYPE = "secondary_email_type", TERTIARY_EMAIL = "tertiary_email", TERTIARY_EMAIL_TYPE = "tertiary_email_type",
                POSTAL = "postal", POSTAL_TYPE = "postal_type", POSTAL_ISPRIMARY = "postal_isprimary", IM_HANDLE = "im_handle", IM_PROTOCOL = "im_protocol", IM_ISPRIMARY = "im_isprimary",
                DATA = "data", EXTRA_ACCOUNT = "android.provider.extra.ACCOUNT", EXTRA_DATA_SET = "android.provider.extra.DATA_SET";
            private Insert() {}
        }
    }

    public static final class CommonDataKinds {
        private CommonDataKinds() {}
        public interface BaseTypes { int TYPE_CUSTOM = 0; }
        public interface CommonColumns extends BaseTypes { String DATA = "data1", TYPE = "data2", LABEL = "data3"; }
        public static final class StructuredName implements DataColumnsWithJoins {
            public static final String CONTENT_ITEM_TYPE = "vnd.android.cursor.item/name", DISPLAY_NAME = "data1", GIVEN_NAME = "data2", FAMILY_NAME = "data3", PREFIX = "data4",
                MIDDLE_NAME = "data5", SUFFIX = "data6", PHONETIC_GIVEN_NAME = "data7", PHONETIC_MIDDLE_NAME = "data8", PHONETIC_FAMILY_NAME = "data9", FULL_NAME_STYLE = "data10", PHONETIC_NAME_STYLE = "data11";
            private StructuredName() {}
        }
        public static final class Nickname implements DataColumnsWithJoins, CommonColumns {
            public static final String CONTENT_ITEM_TYPE = "vnd.android.cursor.item/nickname", NAME = "data1";
            public static final int TYPE_DEFAULT = 1, TYPE_OTHER_NAME = 2, TYPE_MAIDEN_NAME = 3, TYPE_SHORT_NAME = 4, TYPE_INITIALS = 5, TYPE_MAINDEN_NAME = 3; private Nickname() {}
        }
        public static final class Phone implements DataColumnsWithJoins, CommonColumns {
            public static final Uri CONTENT_URI = u("data/phones"), CONTENT_FILTER_URI = u("data/phones/filter"), ENTERPRISE_CONTENT_URI = u("data/phones_enterprise"), ENTERPRISE_CONTENT_FILTER_URI = u("data/phones/filter_enterprise");
            public static final String CONTENT_ITEM_TYPE = "vnd.android.cursor.item/phone_v2", CONTENT_TYPE = "vnd.android.cursor.dir/phone_v2", NUMBER = "data1", NORMALIZED_NUMBER = "data4", SEARCH_PHONE_NUMBER_KEY = "search_phone_number", SEARCH_DISPLAY_NAME_KEY = "search_display_name";
            public static final int TYPE_HOME = 1, TYPE_MOBILE = 2, TYPE_WORK = 3, TYPE_FAX_WORK = 4, TYPE_FAX_HOME = 5, TYPE_PAGER = 6, TYPE_OTHER = 7, TYPE_CALLBACK = 8, TYPE_CAR = 9,
                TYPE_COMPANY_MAIN = 10, TYPE_ISDN = 11, TYPE_MAIN = 12, TYPE_OTHER_FAX = 13, TYPE_RADIO = 14, TYPE_TELEX = 15, TYPE_TTY_TDD = 16, TYPE_WORK_MOBILE = 17, TYPE_WORK_PAGER = 18, TYPE_ASSISTANT = 19, TYPE_MMS = 20;
            private Phone() {}
            private static final String[] LABELS = {"Custom", "Home", "Mobile", "Work", "Work Fax", "Home Fax", "Pager", "Other", "Callback", "Car", "Company Main", "ISDN", "Main", "Other Fax", "Radio", "Telex", "TTY TDD", "Work Mobile", "Work Pager", "Assistant", "MMS"};
            public static int getTypeLabelResource(int type) { return 0; }
            public static CharSequence getTypeLabel(android.content.res.Resources res, int type, CharSequence label) { return type == TYPE_CUSTOM && label != null && label.length() > 0 ? label : type >= 0 && type < LABELS.length ? LABELS[type] : "Other"; }
        }
        public static final class Email implements DataColumnsWithJoins, CommonColumns {
            public static final Uri CONTENT_URI = u("data/emails"), CONTENT_LOOKUP_URI = u("data/emails/lookup"), CONTENT_FILTER_URI = u("data/emails/filter"), ENTERPRISE_CONTENT_LOOKUP_URI = u("data/emails/lookup_enterprise"), ENTERPRISE_CONTENT_FILTER_URI = u("data/emails/filter_enterprise");
            public static final String CONTENT_ITEM_TYPE = "vnd.android.cursor.item/email_v2", CONTENT_TYPE = "vnd.android.cursor.dir/email_v2", ADDRESS = "data1", DISPLAY_NAME = "data4";
            public static final int TYPE_HOME = 1, TYPE_WORK = 2, TYPE_OTHER = 3, TYPE_MOBILE = 4;
            private Email() {}
            private static final String[] LABELS = {"Custom", "Home", "Work", "Other", "Mobile"};
            public static int getTypeLabelResource(int type) { return 0; }
            public static CharSequence getTypeLabel(android.content.res.Resources res, int type, CharSequence label) { return type == TYPE_CUSTOM && label != null && label.length() > 0 ? label : type >= 0 && type < LABELS.length ? LABELS[type] : "Other"; }
        }
        public static final class StructuredPostal implements DataColumnsWithJoins, CommonColumns {
            public static final Uri CONTENT_URI = u("data/postals");
            public static final String CONTENT_ITEM_TYPE = "vnd.android.cursor.item/postal-address_v2", CONTENT_TYPE = "vnd.android.cursor.dir/postal-address_v2", FORMATTED_ADDRESS = "data1",
                STREET = "data4", POBOX = "data5", NEIGHBORHOOD = "data6", CITY = "data7", REGION = "data8", POSTCODE = "data9", COUNTRY = "data10";
            public static final int TYPE_HOME = 1, TYPE_WORK = 2, TYPE_OTHER = 3;
            private StructuredPostal() {}
            public static int getTypeLabelResource(int type) { return 0; }
            public static CharSequence getTypeLabel(android.content.res.Resources res, int type, CharSequence label) { return type == TYPE_CUSTOM && label != null && label.length() > 0 ? label : type == TYPE_HOME ? "Home" : type == TYPE_WORK ? "Work" : "Other"; }
        }
        public static final class Im implements DataColumnsWithJoins, CommonColumns {
            public static final String CONTENT_ITEM_TYPE = "vnd.android.cursor.item/im", PROTOCOL = "data5", CUSTOM_PROTOCOL = "data6";
            public static final int TYPE_HOME = 1, TYPE_WORK = 2, TYPE_OTHER = 3, PROTOCOL_CUSTOM = -1, PROTOCOL_AIM = 0, PROTOCOL_MSN = 1, PROTOCOL_YAHOO = 2, PROTOCOL_SKYPE = 3, PROTOCOL_QQ = 4, PROTOCOL_GOOGLE_TALK = 5, PROTOCOL_ICQ = 6, PROTOCOL_JABBER = 7, PROTOCOL_NETMEETING = 8;
            private Im() {}
            public static int getTypeLabelResource(int type) { return 0; }
            public static int getProtocolLabelResource(int type) { return 0; }
            public static CharSequence getTypeLabel(android.content.res.Resources res, int type, CharSequence label) { return label != null ? label : "Other"; }
            public static CharSequence getProtocolLabel(android.content.res.Resources res, int type, CharSequence label) { return label != null ? label : "Chat"; }
        }
        public static final class Organization implements DataColumnsWithJoins, CommonColumns {
            public static final String CONTENT_ITEM_TYPE = "vnd.android.cursor.item/organization", COMPANY = "data1", TITLE = "data4", DEPARTMENT = "data5", JOB_DESCRIPTION = "data6",
                SYMBOL = "data7", PHONETIC_NAME = "data8", OFFICE_LOCATION = "data9", PHONETIC_NAME_STYLE = "data10";
            public static final int TYPE_WORK = 1, TYPE_OTHER = 2; private Organization() {}
            public static int getTypeLabelResource(int type) { return 0; }
            public static CharSequence getTypeLabel(android.content.res.Resources res, int type, CharSequence label) { return label != null ? label : type == TYPE_WORK ? "Work" : "Other"; }
        }
        public static final class Relation implements DataColumnsWithJoins, CommonColumns {
            public static final String CONTENT_ITEM_TYPE = "vnd.android.cursor.item/relation", NAME = "data1";
            public static final int TYPE_ASSISTANT = 1, TYPE_BROTHER = 2, TYPE_CHILD = 3, TYPE_DOMESTIC_PARTNER = 4, TYPE_FATHER = 5, TYPE_FRIEND = 6, TYPE_MANAGER = 7, TYPE_MOTHER = 8,
                TYPE_PARENT = 9, TYPE_PARTNER = 10, TYPE_REFERRED_BY = 11, TYPE_RELATIVE = 12, TYPE_SISTER = 13, TYPE_SPOUSE = 14; private Relation() {}
            public static int getTypeLabelResource(int type) { return 0; }
            public static CharSequence getTypeLabel(android.content.res.Resources res, int type, CharSequence label) { return label != null ? label : "Relative"; }
        }
        public static final class Event implements DataColumnsWithJoins, CommonColumns {
            public static final String CONTENT_ITEM_TYPE = "vnd.android.cursor.item/contact_event", START_DATE = "data1";
            public static final int TYPE_ANNIVERSARY = 1, TYPE_OTHER = 2, TYPE_BIRTHDAY = 3; private Event() {}
            public static int getTypeResource(Integer type) { return 0; }
            public static CharSequence getTypeLabel(android.content.res.Resources res, int type, CharSequence label) { return label != null ? label : type == TYPE_BIRTHDAY ? "Birthday" : type == TYPE_ANNIVERSARY ? "Anniversary" : "Other"; }
        }
        public static final class Photo implements DataColumnsWithJoins {
            public static final String CONTENT_ITEM_TYPE = "vnd.android.cursor.item/photo", PHOTO_FILE_ID = "data14", PHOTO = "data15"; private Photo() {}
        }
        public static final class Note implements DataColumnsWithJoins { public static final String CONTENT_ITEM_TYPE = "vnd.android.cursor.item/note", NOTE = "data1"; private Note() {} }
        public static final class GroupMembership implements DataColumnsWithJoins {
            public static final String CONTENT_ITEM_TYPE = "vnd.android.cursor.item/group_membership", GROUP_ROW_ID = "data1", GROUP_SOURCE_ID = "group_sourceid"; private GroupMembership() {}
        }
        public static final class Website implements DataColumnsWithJoins, CommonColumns {
            public static final String CONTENT_ITEM_TYPE = "vnd.android.cursor.item/website", URL = "data1";
            public static final int TYPE_HOMEPAGE = 1, TYPE_BLOG = 2, TYPE_PROFILE = 3, TYPE_HOME = 4, TYPE_WORK = 5, TYPE_FTP = 6, TYPE_OTHER = 7; private Website() {}
        }
        public static final class SipAddress implements DataColumnsWithJoins, CommonColumns {
            public static final String CONTENT_ITEM_TYPE = "vnd.android.cursor.item/sip_address", SIP_ADDRESS = "data1";
            public static final int TYPE_HOME = 1, TYPE_WORK = 2, TYPE_OTHER = 3; private SipAddress() {}
            public static int getTypeLabelResource(int type) { return 0; }
            public static CharSequence getTypeLabel(android.content.res.Resources res, int type, CharSequence label) { return label != null ? label : "Other"; }
        }
        public static final class Identity implements DataColumnsWithJoins { public static final String CONTENT_ITEM_TYPE = "vnd.android.cursor.item/identity", IDENTITY = "data1", NAMESPACE = "data2"; private Identity() {} }
        public static final class Callable implements DataColumnsWithJoins, CommonColumns {
            public static final Uri CONTENT_URI = u("data/callables"), CONTENT_FILTER_URI = u("data/callables/filter"), ENTERPRISE_CONTENT_FILTER_URI = u("data/callables/filter_enterprise"); private Callable() {}
        }
        public static final class Contactables implements DataColumnsWithJoins, CommonColumns {
            public static final Uri CONTENT_URI = u("data/contactables"), CONTENT_FILTER_URI = u("data/contactables/filter");
            public static final String VISIBLE_CONTACTS_ONLY = "visible_contacts_only"; private Contactables() {}
        }
    }
}
