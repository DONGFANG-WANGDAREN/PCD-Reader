package p008b2;

import android.app.Activity;
import android.app.AlertDialog;
import android.app.Dialog;
import android.app.DialogFragment;
import android.content.DialogInterface;
import android.os.Bundle;
import p021e2.s;

/* JADX INFO: loaded from: classes.dex */
public class b extends DialogFragment {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Dialog f4331k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public DialogInterface.OnCancelListener f4332l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public AlertDialog f4333m;

    @Override // android.app.DialogFragment, android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        DialogInterface.OnCancelListener onCancelListener = this.f4332l;
        if (onCancelListener != null) {
            onCancelListener.onCancel(dialogInterface);
        }
    }

    @Override // android.app.DialogFragment
    public final Dialog onCreateDialog(Bundle bundle) {
        Dialog dialog = this.f4331k;
        if (dialog != null) {
            return dialog;
        }
        setShowsDialog(false);
        if (this.f4333m == null) {
            Activity activity = getActivity();
            s.d(activity);
            this.f4333m = new AlertDialog.Builder(activity).create();
        }
        return this.f4333m;
    }
}
