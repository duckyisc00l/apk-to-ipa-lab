package android.database;
public final class DefaultDatabaseErrorHandler implements DatabaseErrorHandler {
    public void onCorruption(android.database.sqlite.SQLiteDatabase db) { lab.droid.Droid.log("droid: database corrupt " + db.getPath()); }
}
