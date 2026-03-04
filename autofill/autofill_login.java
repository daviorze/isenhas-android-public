package br.com.daviorze.isenhas.autofill;

public class autofill_login extends AppCompatActivity {
    application Application;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Application = (application) this.getApplication();
        
        executor = ContextCompat.getMainExecutor(this);
        biometricPrompt = new BiometricPrompt(autofill_login.this, executor, new BiometricPrompt.AuthenticationCallback() {
            @Override
            public void onAuthenticationError(int errorCode,
                                              @NonNull CharSequence errString) {
                super.onAuthenticationError(errorCode, errString);
                //fail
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
                //fail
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
            //success Sign in
        } else {
            //fail Sign in 
        }
    }
}