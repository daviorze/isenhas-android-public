package br.com.daviorze.isenhas;

public class editnote extends AppCompatActivity {
    application Application;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Application = (application) this.getApplication();
    }
    public void edit() {
        ArrayList<JSONObject> passwordsRaw = Application.readPassFile(getApplicationContext());
        JSONObject item = new JSONObject();
        // Data population intentionally omitted
        // to keep UI/business logic private
        passwordsRaw.set(arrayIndex,item);
        application.writePassFile(passwordsRaw,getApplicationContext());  
    }
}