package br.com.daviorze.isenhas;

public final class deviceid {

    private static final String FILE_NAME = "example";
    private static final String KEY_DEVICE_ID = "example";

    private deviceid() {}
    // Unique deviceID to use in API requests
    // Every device have it's own session token
    public static String get(Context context) {
        MasterKey masterKey = new MasterKey.Builder(context).setKeyScheme(MasterKey.KeyScheme.AES256_GCM).build();
        EncryptedSharedPreferences prefs = (EncryptedSharedPreferences) EncryptedSharedPreferences.create(context,FILE_NAME,masterKey,EncryptedSharedPreferences.PrefKeyEncryptionScheme.AES256_SIV,EncryptedSharedPreferences.PrefValueEncryptionScheme.AES256_GCM);
        String existing = prefs.getString(KEY_DEVICE_ID, null);
        if (existing != null) {
            return existing;
        }
        String newId = UUID.randomUUID().toString();
        prefs.edit().putString(KEY_DEVICE_ID, newId).apply();
        return newId;
    }
}