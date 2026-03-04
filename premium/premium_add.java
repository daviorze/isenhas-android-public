package br.com.daviorze.isenhas.premium;

public class premium_add extends AppCompatActivity {
    application Application;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Application = (application) this.getApplication();
    }
    public void createPassword(){
        JSONObject config = application.readConfigFile(getApplicationContext());
        boolean extreme = isExtremeMode();
        JSONObject fields = new JSONObject();
        String myName = exampleui.getText().toString();
        if(extreme){
            myName = Application.extremeEncrypt(myName);
        }
        fields.put("name",myName);

        String myPassword = exampleui.getText().toString();
        if(extreme){
            myPassword = Application.extremeEncrypt(myPassword);
        }
        fields.put("password",myPassword);

        if(exampleui.getText().toString().length() !=0){
            String myObservation = exampleui.getText().toString();
            if(extreme){
                myObservation = Application.extremeEncrypt(myObservation);
            }
            fields.put("observation",myObservation);
        }
        if(exampleui.getText().toString().length() !=0){
            String myObservation = exampleui.getText().toString();
            if(extreme){
                myObservation = Application.extremeEncrypt(myObservation);
            }
            fields.put("description",myObservation);
        }
        API.getInstance().createItem(fields,new API.APIListener<JSONObject>() {
            @Override
            public void getResult(JSONObject response) {
                int statusCode = response.getInt("statusCode");
                if (statusCode == 200) {
                    ArrayList<JSONObject> passwords = application.readPassFile(getApplicationContext());
                    JSONObject new_password = new JSONObject();
                    // Data population intentionally omitted
                    // to keep UI/business logic private
                    passwords.add(new_password);
                    application.writePassFile(passwords,getApplicationContext());
                } 
            }
        });
    }
}