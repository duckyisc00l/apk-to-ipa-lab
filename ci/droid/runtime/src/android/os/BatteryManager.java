package android.os;

public class BatteryManager {
    public static final String EXTRA_LEVEL = "level", EXTRA_SCALE = "scale", EXTRA_STATUS = "status", EXTRA_PLUGGED = "plugged", EXTRA_TEMPERATURE = "temperature", EXTRA_VOLTAGE = "voltage", EXTRA_HEALTH = "health", EXTRA_PRESENT = "present", EXTRA_TECHNOLOGY = "technology";
    public static final int BATTERY_STATUS_UNKNOWN = 1, BATTERY_STATUS_CHARGING = 2, BATTERY_STATUS_DISCHARGING = 3, BATTERY_STATUS_NOT_CHARGING = 4, BATTERY_STATUS_FULL = 5;
    public static final int BATTERY_PLUGGED_AC = 1, BATTERY_PLUGGED_USB = 2, BATTERY_PLUGGED_WIRELESS = 4;
    public static final int BATTERY_PROPERTY_CAPACITY = 4, BATTERY_PROPERTY_CHARGE_COUNTER = 1, BATTERY_PROPERTY_CURRENT_NOW = 2, BATTERY_PROPERTY_STATUS = 6;
    public int getIntProperty(int id) { return id == BATTERY_PROPERTY_CAPACITY ? 80 : id == BATTERY_PROPERTY_STATUS ? BATTERY_STATUS_DISCHARGING : 0; }
    public long getLongProperty(int id) { return getIntProperty(id); }
    public boolean isCharging() { return false; }
    /** time left until full: Android answers -1 when it can't tell, as here (iPhone doesn't give apps a charging estimate) */
    public long computeChargeTimeRemaining() { return -1; }
}
