package br.com.daviorze.isenhas;

public class change_master_key extends AppCompatActivity {
   
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }
    public void createMasterKey(){
        String passwordHash = application.createPasswordHash(getUIPassword());
        JSONObject configFile = application.readConfigFile(getApplicationContext());
        configFile.put("masterkey",passwordHash);
        application.writeConfigFile(configFile,getApplicationContext());
    }
}