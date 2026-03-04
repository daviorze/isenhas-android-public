package br.com.daviorze.isenhas.premium;


public class premium_editdoc extends AppCompatActivity {
    application Application;
    
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Application = (application) this.getApplication();
    }
    
    public void updateDoc() {
        JSONObject config = application.readConfigFile(getApplicationContext());
        boolean extreme = isExtremeMode();
        JSONObject record = new JSONObject();
        JSONObject element = getSelectedItem();

        String myName = uiexample.getText().toString();
        if(extreme){
            myName = Application.extremeEncrypt(myName);
        }
        record.put("name",myName);
        String myPassword = uiexample.getText().toString();
        if(extreme){
            myPassword = Application.extremeEncrypt(myPassword);
        }
        record.put("password",myPassword);
        if (!uiexample.getText().toString().equals(element.getString("password"))) {
            String old = element.getString("password");
            if(extreme){
                old = Application.extremeEncrypt(old);
            }
            record.put("old", old);
        } else {
            if (!element.isNull("old")) {
                String old = element.getString("password");
                if(extreme){
                    old = Application.extremeEncrypt(old);
                }
                record.put("old", old);
            }
        }
        if(uiexample.getText().toString().length() !=0){
            String old = uiexample.getText().toString();
            if(extreme){
                old = Application.extremeEncrypt(old);
            }
            String obs = old;
            record.put("observation",obs);
        }
        if(uiexample.getText().toString().length() !=0){
            String old = uiexample.getText().toString();
            if(extreme){
                old = Application.extremeEncrypt(old);
            }
            String obs = old;
            record.put("description",obs);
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