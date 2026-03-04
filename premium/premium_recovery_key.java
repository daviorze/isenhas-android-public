package br.com.daviorze.isenhas.premium;

public class premium_recovery_key extends AppCompatActivity {
    application Application;
    
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Application = (application) this.getApplication();
    }
    public void updatePassword(int interation,ArrayList<JSONObject> passwords,boolean extremePrivacy){
        JSONObject mypassword = passwords.get(interation);
        
        if(extremePrivacy){
            mypassword = encryptPassword(mypassword); //Zero knowledge enabled
        } else {
            mypassword = decryptPassword(mypassword); //Zero knowledge disabled
        }
        API.getInstance().updateItem(mypassword,new API.APIListener<JSONObject>() {
            @Override
            public void getResult(JSONObject response) {
                int statusCode = response.getInt("statusCode");
                if(statusCode == 200) {
                    //Success
                    //go to next password if exist
                }
            }
        });
    }
    public JSONObject encryptPassword(JSONObject element){
        JSONObject postRecrod = new JSONObject();
        JSONObject config = application.readConfigFile(getApplicationContext());
        String myName = element.getString("name");
        String name = Application.extremeEncrypt(myName);
        postRecrod.put("name",name);
        if (!element.isNull("observation")) {
            String observation = element.getString("observation");
            postRecrod.put("observation", Application.extremeEncrypt(observation));
        }
        if (!element.isNull("description")) {
            String observation = element.getString("description");
            postRecrod.put("description", Application.extremeEncrypt(observation));
        }
        if (!element.isNull("password")) {
            String observation = element.getString("password");
            postRecrod.put("password", Application.extremeEncrypt(observation));
        }
        if (!element.isNull("old")) {
            String observation = element.getString("old");
            postRecrod.put("old", Application.extremeEncrypt(observation));
        }
        if (!element.isNull("secret")) {
            String observation = element.getString("secret");
            postRecrod.put("secret", Application.extremeEncrypt(observation));
        }
        if (!element.isNull("period")) {
            String observation = element.getString("period");
            postRecrod.put("period", Application.extremeEncrypt(observation));
        }
        if (!element.isNull("algorithm")) {
            String observation = element.getString("algorithm");
            postRecrod.put("algorithm", Application.extremeEncrypt(observation));
        }
        if (!element.isNull("digits")) {
            String observation = element.getString("digits");
            postRecrod.put("digits", Application.extremeEncrypt(observation));
        }
        if (!element.isNull("userHandle")) {
            String observation = element.getString("userHandle");
            postRecrod.put("userHandle", Application.extremeEncrypt(observation));
        }
        if (!element.isNull("recordIdentifier")) {
            String observation = element.getString("recordIdentifier");
            postRecrod.put("recordIdentifier", Application.extremeEncrypt(observation));
        }
        if (!element.isNull("credentialID")) {
            String observation = element.getString("credentialID");
            postRecrod.put("credentialID", Application.extremeEncrypt(observation));
        }
        return postRecrod;
    }
    public JSONObject decryptPassword(JSONObject element){
        JSONObject postRecrod = new JSONObject();
        JSONObject config = application.readConfigFile(getApplicationContext());
        String myName = element.getString("name");
        myName = Application.extremeDecrypt(myName);
        postRecrod.put("name",myName);
        if (!element.isNull("observation")) {
            String observation = element.getString("observation");
            observation = Application.extremeDecrypt(observation);
            postRecrod.put("observation", observation);
        }
        if (!element.isNull("description")) {
            String observation = element.getString("description");
            observation = Application.extremeDecrypt(observation);
            postRecrod.put("description", observation);
        }
        if (!element.isNull("password")) {
            String observation = element.getString("password");
            observation = Application.extremeDecrypt(observation);
            postRecrod.put("password", observation);
        }
        if (!element.isNull("old")) {
            String observation = element.getString("old");
            observation = Application.extremeDecrypt(observation);
            postRecrod.put("old", observation);
        }
        if (!element.isNull("secret")) {
            String observation = element.getString("secret");
            observation = Application.extremeDecrypt(observation);
            postRecrod.put("secret", observation);
        }
        if (!element.isNull("period")) {
            String observation = element.getString("period");
            observation = Application.extremeDecrypt(observation);
            postRecrod.put("period", observation);
        }
        if (!element.isNull("algorithm")) {
            String observation = element.getString("algorithm");
            observation = Application.extremeDecrypt(observation);
            postRecrod.put("algorithm", observation);
        }
        if (!element.isNull("digits")) {
            String observation = element.getString("digits");
            observation = Application.extremeDecrypt(observation);
            postRecrod.put("digits", observation);
        }
        if (!element.isNull("userHandle")) {
            String observation = element.getString("userHandle");
            observation = Application.extremeDecrypt(observation);
            postRecrod.put("userHandle", observation);
        }
        if (!element.isNull("recordIdentifier")) {
            String observation = element.getString("recordIdentifier");
            observation = Application.extremeDecrypt(observation);
            postRecrod.put("recordIdentifier", observation);
        }
        if (!element.isNull("credentialID")) {
            String observation = element.getString("credentialID");
            observation = Application.extremeDecrypt(observation);
            postRecrod.put("credentialID",observation);
        }
        return postRecrod;
    }
}