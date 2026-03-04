@RequiresApi(api = Build.VERSION_CODES.O)
public class autofillservice extends AutofillService {

    @Override
    public void onFillRequest(@NonNull FillRequest request,
                              @NonNull CancellationSignal cancellationSignal,
                              @NonNull FillCallback callback) {

        // Public audit implementation.
        // Demonstrates AutofillService integration without exposing
        // internal field detection or matching logic.

        try {

            List<FillContext> contexts = request.getFillContexts();
            AssistStructure structure =
                    contexts.get(contexts.size() - 1).getStructure();

            AssistStructure.ViewNode root =
                    structure.getWindowNodeAt(0).getRootViewNode();

            if (root == null) {
                callback.onSuccess(null);
                return;
            }

            RemoteViews presentation =
                    new RemoteViews(getPackageName(), R.layout.autofillrow);

            presentation.setTextViewText(R.id.text, "iSenhas");

            Intent intent = new Intent(this, autofill_login.class);

            IntentSender sender =
                    PendingIntent.getActivity(
                            this,
                            1001,
                            intent,
                            PendingIntent.FLAG_MUTABLE
                    ).getIntentSender();

            FillResponse response =
                    new FillResponse.Builder()
                            .setAuthentication(
                                    new AutofillId[]{root.getAutofillId()},
                                    sender,
                                    presentation
                            )
                            .build();

            callback.onSuccess(response);

        } catch (Exception e) {
            callback.onSuccess(null);
        }
    }

    @Override
    public void onSaveRequest(@NonNull SaveRequest request,
                              @NonNull SaveCallback callback) {

        // No automatic credential saving performed
        // in public audit version.

        callback.onSuccess();
    }
}