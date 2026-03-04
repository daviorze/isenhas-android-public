package br.com.daviorze.isenhas;

public class confirm_master_key extends AppCompatActivity {
    application Application;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Application = (application) this.getApplication();
    }
    public void next(View view) {
=       JSONObject configFile = application.readConfigFile(getApplicationContext());
        String masterkey = configFile.getString("masterkey");
        boolean isValid = application.verifyPassword(unique.getText().toString(),masterkey);
        if (isValid) {
            //success
        } else {
            //invalid key
        }
    }
}