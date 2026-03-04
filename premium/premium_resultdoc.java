package br.com.daviorze.isenhas.premium;

public class premium_resultdoc extends AppCompatActivity {
    application Application;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Application = (application) this.getApplication();
    }
    /*Update item when user enable/disable favorite*/
    public void updateItem() {
        JSONObject config = application.readConfigFile(getApplicationContext());
        boolean extreme = isExtremeMode();
        JSONObject record = new JSONObject();
        JSONObject element = getSelectedPassword();

        String myName = element.getString("name");
        if(extreme){
            myName = Application.extremeEncrypt(myName);
        }
        record.put("name",myName);
        String myPassword = element.getString("password");
        if(extreme){
            myPassword = Application.extremeEncrypt(myPassword);
        }
        record.put("password",myPassword);
        if (!element.isNull("old")) {
            String old = element.getString("old");
            if(extreme){
                old = Application.extremeEncrypt(old);
            }
            record.put("old", old);
        }
        if (!element.isNull("observation")) {
            String old = element.getString("observation");
            if(extreme){
                old = Application.extremeEncrypt(old);
            }
            record.put("observation", old);
        }
        if (isFavorite) {
            record.put("favorite", "ok");
        }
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