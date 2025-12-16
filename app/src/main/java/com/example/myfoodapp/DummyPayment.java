import android.content.Context;
import android.widget.Toast;
import androidx.appcompat.app.AlertDialog;

public class DummyPayment {

    // Call this method whenever you want to trigger dummy payment
    public static void showPaymentDialog(Context context, double amount, Runnable onSuccess) {
        AlertDialog.Builder builder = new AlertDialog.Builder(context);
        builder.setTitle("UPI Payment")
                .setMessage("Proceed to pay ₹" + String.format("%.2f", amount) + " via UPI?")
                .setPositiveButton("Pay", (dialog, which) -> {
                    Toast.makeText(context, "✅ Payment Successful!", Toast.LENGTH_LONG).show();
                    if (onSuccess != null) {
                        onSuccess.run(); // callback after success
                    }
                })
                .setNegativeButton("Cancel", (dialog, which) ->
                        Toast.makeText(context, "❌ Payment Cancelled", Toast.LENGTH_LONG).show()
                )
                .setCancelable(false)
                .show();
    }
}
