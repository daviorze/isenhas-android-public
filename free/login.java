package br.com.daviorze.isenhas;

public class login extends AppCompatActivity {
    application Application;
    BiometricPrompt biometricPrompt;
    BiometricPrompt.PromptInfo promptInfo;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.login);
        Application = (application) this.getApplication();
        executor = ContextCompat.getMainExecutor(this);

        biometricPrompt = new BiometricPrompt(login.this, executor, new BiometricPrompt.AuthenticationCallback() {
            @Override
            public void onAuthenticationError(int errorCode,
                                              @NonNull CharSequence errString) {
                super.onAuthenticationError(errorCode, errString);
                //failed
            }
            @Override
            public void onAuthenticationSucceeded(
                    @NonNull BiometricPrompt.AuthenticationResult result) {
                super.onAuthenticationSucceeded(result);
                //success
            }

            @Override
            public void onAuthenticationFailed() {
                super.onAuthenticationFailed();
                //failed
            }
        });
    }
    public void openBiometry(){
        BiometricManager biometricManager = BiometricManager.from(this);
        switch (biometricManager.canAuthenticate(BIOMETRIC_STRONG | DEVICE_CREDENTIAL | BIOMETRIC_WEAK )) {
            case BiometricManager.BIOMETRIC_SUCCESS:
                promptInfo = new BiometricPrompt.PromptInfo.Builder()
                        .setTitle("example")
                        .setSubtitle("example")
                        .setNegativeButtonText("example")
                        .build();
                biometricPrompt.authenticate(promptInfo);
                break;
        }
    }
    public void next(View view) {
        JSONObject configFile = application.readConfigFile(getApplicationContext());
        String masterkey = configFile.getString("masterkey");
        boolean isValid = application.verifyPassword(
                unique.getText().toString(),
                masterkey
        );
        if (isValid) {
            //success
        } else {
            //wrong Access password
        }
    }
}