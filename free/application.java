package br.com.daviorze.isenhas;

public class application extends Application {
    private static final int IV_LENGTH = 12;
    private static final int TAG_LENGTH = 16;
    private static final int KEY_BYTES = 32;
    private static final String CHARSET = "ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";
    private static final int SALT_LENGTH = 16; 
    private static final int HASH_LENGTH = 256;
    private static final int ITERATIONS = 150000;
    /*Access key derivation*/
    public static byte[] generateSalt() {
        SecureRandom random = new SecureRandom();
        byte[] salt = new byte[SALT_LENGTH];
        random.nextBytes(salt);
        return salt;
    }
    public static byte[] hashPassword(char[] password, byte[] salt) throws Exception {
        SecretKeyFactory factory = SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256");
        KeySpec spec = new PBEKeySpec(password, salt, ITERATIONS, HASH_LENGTH);
        return factory.generateSecret(spec).getEncoded();
    }
    public static String createPasswordHash(String password) throws Exception {
        byte[] salt = generateSalt();
        byte[] hash = hashPassword(password.toCharArray(), salt);

        String saltBase64 = Base64.encodeToString(salt, Base64.NO_WRAP);
        String hashBase64 = Base64.encodeToString(hash, Base64.NO_WRAP);

        return saltBase64 + ":" + hashBase64;
    }
    public static boolean verifyPassword(String password, String storedValue) throws Exception {
        String[] parts = storedValue.split(":");
        byte[] salt = Base64.decode(parts[0], Base64.NO_WRAP);
        byte[] storedHash = Base64.decode(parts[1], Base64.NO_WRAP);

        byte[] inputHash = hashPassword(password.toCharArray(), salt);

        return MessageDigest.isEqual(storedHash, inputHash);
    }
    /*Encrypted configuration file*/
    public static void writeConfigFile(JSONObject config,Context context){
        try {
            MasterKey mainKey = new MasterKey.Builder(context).setKeyScheme(MasterKey.KeyScheme.AES256_GCM).build();
            String fileToWrite = "example.txt";
            File f = new File(context.getFilesDir(), fileToWrite);
            EncryptedFile encryptedFile = new EncryptedFile.Builder(context,f,mainKey,EncryptedFile.FileEncryptionScheme.AES256_GCM_HKDF_4KB).build();
            String value = config.toString();
            byte[] fileContent = value.getBytes(StandardCharsets.UTF_8);
            try {
                OutputStream outputStream = encryptedFile.openFileOutput();
                outputStream.write(fileContent);
                outputStream.flush();
                outputStream.close();
            } catch (Exception e){
                if(f.delete()) {
                    OutputStream outputStream = encryptedFile.openFileOutput();
                    outputStream.write(fileContent);
                    outputStream.flush();
                    outputStream.close();
                }
            }
        } catch (Exception e){
            e.printStackTrace();
        }
    }
    public static JSONObject readConfigFile(Context context){
        try {
            MasterKey mainKey = new MasterKey.Builder(context).setKeyScheme(MasterKey.KeyScheme.AES256_GCM).build();
            String fileToRead = "example.txt";
            EncryptedFile encryptedFile = new EncryptedFile.Builder(context,new File(context.getFilesDir(), fileToRead),mainKey,EncryptedFile.FileEncryptionScheme.AES256_GCM_HKDF_4KB).build();
            InputStream inputStream = encryptedFile.openFileInput();
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            int nextByte = inputStream.read();
            while (nextByte != -1) {
                byteArrayOutputStream.write(nextByte);
                nextByte = inputStream.read();
            }
            byte[] plaintext = byteArrayOutputStream.toByteArray();
            String response = new String(plaintext, StandardCharsets.UTF_8);
            JSONObject inter = new JSONObject(response);
            return inter;
        } catch (Exception e) {
            e.printStackTrace();
            return new JSONObject();
        }
    }
    /*Encrypted items file*/
    public static void writePassFile(ArrayList<JSONObject> passwords,Context context){
        try {
            JSONArray newone = new JSONArray(passwords);
            MasterKey mainKey = new MasterKey.Builder(context).setKeyScheme(MasterKey.KeyScheme.AES256_GCM).build();
            String fileToWrite = "example.txt";
            File f = new File(context.getFilesDir(), fileToWrite);
            EncryptedFile encryptedFile = new EncryptedFile.Builder(context,f,mainKey,EncryptedFile.FileEncryptionScheme.AES256_GCM_HKDF_4KB).build();
            String value = newone.toString();
            byte[] fileContent = value.getBytes(StandardCharsets.UTF_8);
            try {
                OutputStream outputStream = encryptedFile.openFileOutput();
                outputStream.write(fileContent);
                outputStream.flush();
                outputStream.close();
            } catch (Exception e){
                if(f.delete()) {
                    OutputStream outputStream = encryptedFile.openFileOutput();
                    outputStream.write(fileContent);
                    outputStream.flush();
                    outputStream.close();
                }
            }
        } catch (Exception e){
            e.printStackTrace();
        }
    }
    /*Encrypted vaults file*/
    public void writeVaultsFile(ArrayList<JSONObject> passwords){
        try {
            JSONArray arrayInput = arrayListToJsonArray(passwords);
            Context context = getApplicationContext();
            MasterKey mainKey = new MasterKey.Builder(context).setKeyScheme(MasterKey.KeyScheme.AES256_GCM).build();
            String fileToWrite = "example.txt";
            File f = new File(getFilesDir(), fileToWrite);
            EncryptedFile encryptedFile = new EncryptedFile.Builder(context,f,mainKey,EncryptedFile.FileEncryptionScheme.AES256_GCM_HKDF_4KB).build();
            String value = arrayInput.toString();
            byte[] fileContent = value.getBytes(StandardCharsets.UTF_8);
            try {
                OutputStream outputStream = encryptedFile.openFileOutput();
                outputStream.write(fileContent);
                outputStream.flush();
                outputStream.close();
            } catch (Exception e){
                if(f.delete()) {
                    OutputStream outputStream = encryptedFile.openFileOutput();
                    outputStream.write(fileContent);
                    outputStream.flush();
                    outputStream.close();
                }
            }
        } catch (Exception e){
            e.printStackTrace();
        }
    }
    public static JSONArray arrayListToJsonArray(ArrayList<JSONObject> jsonObjectList) {
        return new JSONArray(jsonObjectList); // Directly create JSONArray from ArrayList
    }
    public void writeFoldersFile(ArrayList<JSONObject> passwords){
        try {
            JSONArray hey = new JSONArray(passwords);
            Context context = getApplicationContext();
            MasterKey mainKey = new MasterKey.Builder(context).setKeyScheme(MasterKey.KeyScheme.AES256_GCM).build();
            String fileToWrite = "example.txt";
            File f = new File(getFilesDir(), fileToWrite);
            EncryptedFile encryptedFile = new EncryptedFile.Builder(context,f,mainKey,EncryptedFile.FileEncryptionScheme.AES256_GCM_HKDF_4KB).build();
            String value = hey.toString();
            byte[] fileContent = value.getBytes(StandardCharsets.UTF_8);
            try {
                OutputStream outputStream = encryptedFile.openFileOutput();
                outputStream.write(fileContent);
                outputStream.flush();
                outputStream.close();
            } catch (Exception e){
                if(f.delete()) {
                    OutputStream outputStream = encryptedFile.openFileOutput();
                    outputStream.write(fileContent);
                    outputStream.flush();
                    outputStream.close();
                }
            }
        } catch (Exception e){
            e.printStackTrace();
        }
    }
    public static ArrayList<JSONObject> readPassFile(Context context){
        try {
            MasterKey mainKey = new MasterKey.Builder(context).setKeyScheme(MasterKey.KeyScheme.AES256_GCM).build();
            String fileToRead = "example.txt";
            EncryptedFile encryptedFile = new EncryptedFile.Builder(context,new File(context.getFilesDir(), fileToRead),mainKey,EncryptedFile.FileEncryptionScheme.AES256_GCM_HKDF_4KB).build();
            InputStream inputStream = encryptedFile.openFileInput();
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            int nextByte = inputStream.read();
            while (nextByte != -1) {
                byteArrayOutputStream.write(nextByte);
                nextByte = inputStream.read();
            }
            byte[] plaintext = byteArrayOutputStream.toByteArray();
            String response = new String(plaintext, StandardCharsets.UTF_8);
            ArrayList<JSONObject> finalR = new ArrayList<>();
            JSONArray res = new JSONArray(response);
            for(int i=0;i<res.length();i++){
                finalR.add(res.getJSONObject(i));
            }
            return finalR;
        } catch (Exception e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }
    public ArrayList<JSONObject> readVaultsFile(){
        try {
            Context context = getApplicationContext();
            MasterKey mainKey = new MasterKey.Builder(context).setKeyScheme(MasterKey.KeyScheme.AES256_GCM).build();
            String fileToRead = "example.txt";
            EncryptedFile encryptedFile = new EncryptedFile.Builder(context,new File(getFilesDir(), fileToRead),mainKey,EncryptedFile.FileEncryptionScheme.AES256_GCM_HKDF_4KB).build();
            InputStream inputStream = encryptedFile.openFileInput();
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            int nextByte = inputStream.read();
            while (nextByte != -1) {
                byteArrayOutputStream.write(nextByte);
                nextByte = inputStream.read();
            }
            byte[] plaintext = byteArrayOutputStream.toByteArray();
            String response = new String(plaintext, StandardCharsets.UTF_8);
            ArrayList<JSONObject> finalResponse = new ArrayList<>();
            JSONArray inter = new JSONArray(response);
            for (int i = 0; i < inter.length(); i++) {
                JSONObject jsonObject = inter.getJSONObject(i); // Get each JSONObject
                finalResponse.add(jsonObject); // Add to ArrayList
            }
            return finalResponse;
        } catch (Exception e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }
    public ArrayList<JSONObject> readFoldersFile(){
        try {
            Context context = getApplicationContext();
            MasterKey mainKey = new MasterKey.Builder(context).setKeyScheme(MasterKey.KeyScheme.AES256_GCM).build();
            String fileToRead = "example.txt";
            EncryptedFile encryptedFile = new EncryptedFile.Builder(context,new File(getFilesDir(), fileToRead),mainKey,EncryptedFile.FileEncryptionScheme.AES256_GCM_HKDF_4KB).build();
            InputStream inputStream = encryptedFile.openFileInput();
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            int nextByte = inputStream.read();
            while (nextByte != -1) {
                byteArrayOutputStream.write(nextByte);
                nextByte = inputStream.read();
            }
            byte[] plaintext = byteArrayOutputStream.toByteArray();
            String response = new String(plaintext, StandardCharsets.UTF_8);
            JSONArray inter = new JSONArray(response);
            ArrayList<JSONObject> finalResponse = new ArrayList<>();
            for (int i = 0; i < inter.length(); i++) {
                JSONObject jsonObject = inter.getJSONObject(i); // Get each JSONObject
                finalResponse.add(jsonObject); // Add to ArrayList
            }
            return finalResponse;
        } catch (Exception e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }
    public String sha256(String input) {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            byte[] hashedBytes = md.digest(input.getBytes());

            StringBuilder output = new StringBuilder(hashedBytes.length);

            for (int i = 0; i < hashedBytes.length; i++) {
                String hex = Integer.toHexString(0xFF & hashedBytes[i]);
                if (hex.length() == 1)
                    hex = "0" + hex;
                output.append(hex);
            }

            return output.toString();

        } catch (NoSuchAlgorithmException e) {
            e.printStackTrace();
        }

        return null;
    }
    public static byte[] hexToBytes(String str) {
        if (str==null) {
            return null;
        }
        else if (str.length() < 2) {
            return null;
        }
        else {
            int len = str.length() / 2;
            byte[] buffer = new byte[len];
            for (int i=0; i<len; i++) {
                buffer[i] = (byte) Integer.parseInt(str.substring(i*2,i*2+2),16);
            }
            return buffer;
        }
    }
    /*Extreme privacy encryption (Zero knowledge)*/
    public String extremeEncrypt(String message) {
        try {
            JSONObject config = readConfigFile(getApplicationContext());
            SecretKey key = keyFromReadable(config.getString("recoverykey"));
            byte[] nonce = new byte[12];
            new SecureRandom().nextBytes(nonce);
            Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
            GCMParameterSpec spec = new GCMParameterSpec(128, nonce);
            cipher.init(Cipher.ENCRYPT_MODE, key, spec);
            byte[] ciphertextWithTag = cipher.doFinal(message.getBytes(StandardCharsets.UTF_8));
            byte[] result = new byte[nonce.length + ciphertextWithTag.length];
            System.arraycopy(nonce, 0, result, 0, nonce.length);
            System.arraycopy(ciphertextWithTag, 0, result, nonce.length, ciphertextWithTag.length);
            String b64 = Base64.encodeToString(result, Base64.NO_WRAP);
            return b64;
        } catch (Exception e) {
            return null;
        }
    }
    public SecretKey keyFromReadable(String readableKey) {
        if (readableKey == null) throw new IllegalArgumentException("readableKey == null");
        String cleaned = readableKey.replace("-", "").replace(" ", "").toUpperCase();
        byte[] temp = new byte[cleaned.length()];
        int pos = 0;
        for (char c : cleaned.toCharArray()) {
            int idx = CHARSET.indexOf(c);
            if (idx >= 0) {
                temp[pos++] = (byte) idx;
            } else {
                throw new IllegalArgumentException("readableKey contém caracteres inválidos: " + c);
            }
        }
        byte[] keyBytes = new byte[KEY_BYTES];
        if (pos >= KEY_BYTES) {
            System.arraycopy(temp, 0, keyBytes, 0, KEY_BYTES);
        } else {
            System.arraycopy(temp, 0, keyBytes, 0, pos);
            Arrays.fill(keyBytes, pos, KEY_BYTES, (byte) 0);
        }
        return new SecretKeySpec(keyBytes, "AES");
    }
    public String extremeDecrypt(String encryptedBase64) {
        try {
            JSONObject config = readConfigFile(getApplicationContext());
            SecretKey key = keyFromReadable(config.getString("recoverykey"));
            byte[] decoded = Base64.decode(encryptedBase64, Base64.NO_WRAP);
            if (decoded.length < IV_LENGTH + TAG_LENGTH) {
                throw new IllegalArgumentException("Payload inválido: muito curto");
            }
            byte[] iv = Arrays.copyOfRange(decoded, 0, IV_LENGTH);
            byte[] cipherText = Arrays.copyOfRange(decoded, IV_LENGTH, decoded.length - TAG_LENGTH);
            byte[] tag = Arrays.copyOfRange(decoded, decoded.length - TAG_LENGTH, decoded.length);
            byte[] cipherWithTag = new byte[cipherText.length + tag.length];
            System.arraycopy(cipherText, 0, cipherWithTag, 0, cipherText.length);
            System.arraycopy(tag, 0, cipherWithTag, cipherText.length, tag.length);
            Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
            GCMParameterSpec spec = new GCMParameterSpec(TAG_LENGTH * 8, iv); // 128 bits
            cipher.init(Cipher.DECRYPT_MODE, key, spec);
            byte[] plainBytes = cipher.doFinal(cipherWithTag);
            return new String(plainBytes, StandardCharsets.UTF_8);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}