package br.com.daviorze.isenhas.premium;

public class premium_list extends AppCompatActivity {
    application Application;
    JSONArray passwords = new JSONArray();
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Application = (application) this.getApplication();
    }
    private class organize extends AsyncTask<Void, Void, Void> {
        @Override
        protected Void doInBackground(Void... d) {
            JSONObject config = application.readConfigFile(getApplicationContext());
            boolean extreme = isExtremeMode();
            passwords = new JSONArray();
            for (int i = 0; i < myrecords.length(); i++) {
                JSONObject fields = myrecords.getJSONObject(i);
                JSONObject element = new JSONObject();
                if (!fields.isNull("observation")) {
                    if (fields.getString("observation").length() > 0) {
                        String myValue = fields.getString("observation");
                        if(extreme){
                            myValue = Application.extremeDecrypt(myValue);
                        }
                        element.put("observation", myValue);
                    }
                }
                if (!fields.isNull("description")) {
                    if (fields.getString("description").length() > 0) {
                        String myValue = fields.getString("description");
                        if(extreme){
                            myValue = Application.extremeDecrypt(myValue);
                        }
                        element.put("description", myValue);
                    }
                }
                if (!fields.isNull("secret")) {
                    if (fields.getString("secret").length() > 0) {
                        String myValue = fields.getString("secret");
                        if(extreme){
                            myValue = Application.extremeDecrypt(myValue);
                        }
                        element.put("secret", myValue);
                    }
                }
                if (!fields.isNull("digits")) {
                    if (fields.getString("digits").length() > 0) {
                        String myValue = fields.getString("digits");
                        if(extreme){
                            myValue = Application.extremeDecrypt(myValue);
                        }
                        element.put("digits", myValue);
                    }
                }
                if (!fields.isNull("period")) {
                    if (fields.getString("period").length() > 0) {
                        String myValue = fields.getString("period");
                        if(extreme){
                            myValue = Application.extremeDecrypt(myValue);
                        }
                        element.put("period", myValue);
                    }
                }
                if (!fields.isNull("algorithm")) {
                    if (fields.getString("algorithm").length() > 0) {
                        String myValue = fields.getString("algorithm");
                        if(extreme){
                            myValue = Application.extremeDecrypt(myValue);
                        }
                        element.put("algorithm", myValue);
                    }
                }
                String myName = fields.getString("name");
                if(extreme){
                    myName = Application.extremeDecrypt(myName);
                }
                element.put("name", myName);
                if (!fields.isNull("password")) {
                    String myValue = fields.getString("password");
                    if(extreme){
                        myValue = Application.extremeDecrypt(myValue);
                    }
                    element.put("password", myValue);
                }
                if (!fields.isNull("old")) {
                    if (fields.getString("old").length() != 0) {
                        String myValue = fields.getString("old");
                        if(extreme){
                            myValue = Application.extremeDecrypt(myValue);
                        }
                        element.put("old", myValue);
                    }
                }
                passwords.add(element);
            }
            application.writePassFile(passwords,getApplicationContext());
        }
    }
}