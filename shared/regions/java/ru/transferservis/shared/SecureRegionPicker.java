package ru.transferservis.shared;

import android.content.Context;
import android.view.Window;
import android.view.WindowManager;
import androidx.appcompat.app.AlertDialog;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;
import java.util.function.IntConsumer;

public final class SecureRegionPicker {
    private SecureRegionPicker() {}

    public static AlertDialog show(Context context, int title, String[] choices, IntConsumer select) {
        AlertDialog dialog = new MaterialAlertDialogBuilder(context)
                .setTitle(title)
                .setItems(choices, (ignored, index) -> select.accept(index))
                .setNegativeButton(android.R.string.cancel, null)
                .create();
        Window window = dialog.getWindow();
        if (window == null) return null;
        window.addFlags(WindowManager.LayoutParams.FLAG_SECURE);
        window.getDecorView().setFilterTouchesWhenObscured(true);
        dialog.show();
        return dialog;
    }
}
