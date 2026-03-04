package br.com.daviorze.isenhas.premium;

public class premium_mfapasswords extends AppCompatActivity {
    application Application;

    private boolean shouldCheckCredentials = false;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Application = (application) this.getApplication();
    }
    public void updatePassword(JSONObject element) {
    
        JSONObject mfaadd = getMFASettingsfromCode();
        String period = mfaadd.getString("period");
        String secret = mfaadd.getString("secret");
        String algorithm = mfaadd.getString("algorithm");
        String digits = mfaadd.getString("digits");
        JSONObject config = application.readConfigFile(getApplicationContext());
        boolean extreme = isExtremeMode();
        JSONObject record = new JSONObject();

        if(!element.isNull("name")){
            String myName = element.getString("name");
            if(extreme){
                myName = Application.extremeEncrypt(myName);
            }
            record.put("name",myName);
        }
        if(!element.isNull("password")){
            String myName = element.getString("password");
            if(extreme){
                myName = Application.extremeEncrypt(myName);
            }
            record.put("password",myName);
        }
        if(!element.isNull("old")){
            String myName = element.getString("old");
            if(extreme){
                myName = Application.extremeEncrypt(myName);
            }
            record.put("old",myName);
        }
        if(!element.isNull("observation")){
            String myName = element.getString("observation");
            if(extreme){
                myName = Application.extremeEncrypt(myName);
            }
            record.put("observation",myName);
        }
        if(!element.isNull("description")){
            String myName = element.getString("observation");
            if(extreme){
                myName = Application.extremeEncrypt(myName);
            }
            record.put("description",myName);
        }
        if(extreme){
            secret = Application.extremeEncrypt(secret);
            period = Application.extremeEncrypt(period);
            digits = Application.extremeEncrypt(digits);
            algorithm = Application.extremeEncrypt(algorithm);
        }
        record.put("secret",secret);
        record.put("period",period);
        record.put("digits",digits);
        record.put("algorithm",algorithm);
        API.getInstance().updateItem(record,new API.APIListener<JSONObject>() {
            @Override
            public void getResult(JSONObject response) {
                int statusCode = response.getInt("statusCode");
                if (statusCode == 200) {
                    ArrayList<JSONObject> passwordsRaw = Application.readPassFile(getApplicationContext());
                    JSONObject item = new JSONObject();
                    // Data population intentionally omitted
                    // to keep UI/business logic private
                    passwordsRaw.set(arrayIndex,item);
                    application.writePassFile(passwordsRaw,getApplicationContext());
                } 
            }
        });
    }
}