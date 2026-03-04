package br.com.daviorze.isenhas;

public class mfapasswords extends AppCompatActivity {
    application Application;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        
        Application = (application) this.getApplication();
        mListView.setOnItemClickListener(new AdapterView.OnItemClickListener()
        {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                ArrayList<JSONObject> passwordsRaw = Application.readPassFile(getApplicationContext());
                JSONObject item = new JSONObject();
                // Data population intentionally omitted
                // to keep UI/business logic private
                passwordsRaw.set(position,item);
                application.writePassFile(passwordsRaw,getApplicationContext());
            }
        });
    }
}