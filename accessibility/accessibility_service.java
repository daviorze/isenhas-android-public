package br.com.daviorze.isenhas.accessibility;

public class accessibility_service extends AccessibilityService {

    private AccessibilityNodeInfo passwordNode;
    private AccessibilityNodeInfo usernameNode;

    private WindowManager windowManager;
    private FrameLayout overlayLayout;

    @Override
    public void onInterrupt() {
        removeOverlay();
    }
    @Override
    public void onDestroy() {
        super.onDestroy();
        removeOverlay();
    }
    @Override
    public void onAccessibilityEvent(AccessibilityEvent event) {

        if (event == null || event.getSource() == null) return;

        AccessibilityNodeInfo source = event.getSource();

        detectPasswordField(source);
        detectUsernameField(source);

        if (event.getEventType() == AccessibilityEvent.TYPE_VIEW_FOCUSED
                || event.getEventType() == AccessibilityEvent.TYPE_VIEW_CLICKED) {

            AccessibilityNodeInfo node = event.getSource();
            if (node == null) return;

            if ("android.widget.EditText".contentEquals(node.getClassName())) {
                showAutofillOverlay(node.getPackageName());
            }
        }
    }
    /*Overlay UI (Audit-safe example)*/
    private void showAutofillOverlay(CharSequence packageName) {

        removeOverlay();

        windowManager = (WindowManager) getSystemService(WINDOW_SERVICE);
        overlayLayout = new FrameLayout(this);

        WindowManager.LayoutParams params = new WindowManager.LayoutParams();
        params.type = WindowManager.LayoutParams.TYPE_ACCESSIBILITY_OVERLAY;
        params.format = PixelFormat.TRANSLUCENT;
        params.flags |= WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE;
        params.width = WindowManager.LayoutParams.WRAP_CONTENT;
        params.height = WindowManager.LayoutParams.WRAP_CONTENT;
        params.gravity = Gravity.TOP;

        LayoutInflater.from(this).inflate(R.layout.accessibility_button, overlayLayout);

        Button button = overlayLayout.findViewById(R.id.isenhasbutton);
        button.setOnClickListener(v -> {
            removeOverlay();

            Intent intent = new Intent(getBaseContext(), autofill_login.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
            intent.putExtra("accessibility", true);
            intent.putExtra("package", packageName);
            startActivity(intent);
        });

        windowManager.addView(overlayLayout, params);
    }

    private void removeOverlay() {
        if (windowManager != null && overlayLayout != null) {
            windowManager.removeView(overlayLayout);
            windowManager = null;
            overlayLayout = null;
        }
    }

    /* -------------------------------
       Node detection (Audit relevant)
       ------------------------------- */

    private void detectPasswordField(AccessibilityNodeInfo node) {
        if (node == null) return;

        if (node.isPassword()) {
            passwordNode = node;
            return;
        }

        for (int i = 0; i < node.getChildCount(); i++) {
            detectPasswordField(node.getChild(i));
        }
    }

    private void detectUsernameField(AccessibilityNodeInfo node) {
        if (node == null) return;

        if (node.getClassName() != null
                && "android.widget.EditText".contentEquals(node.getClassName())
                && !node.isPassword()) {
            usernameNode = node;
            return;
        }

        for (int i = 0; i < node.getChildCount(); i++) {
            detectUsernameField(node.getChild(i));
        }
    }
}