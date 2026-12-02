package p000;

import android.text.Editable;
import android.text.Selection;
import android.text.Spannable;
import android.text.TextWatcher;
import android.widget.EditText;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class nn2 implements TextWatcher {

    /* JADX INFO: renamed from: i */
    public final AbstractC0591px f24089i;

    /* JADX INFO: renamed from: j */
    public mn2 f24090j;

    /* JADX INFO: renamed from: k */
    public boolean f24091k = true;

    public nn2(AbstractC0591px abstractC0591px) {
        this.f24089i = abstractC0591px;
    }

    /* JADX INFO: renamed from: a */
    public static void m7675a(EditText editText, int i) {
        int length;
        if (i == 1 && editText != null && editText.isAttachedToWindow()) {
            Editable editableText = editText.getEditableText();
            int selectionStart = Selection.getSelectionStart(editableText);
            int selectionEnd = Selection.getSelectionEnd(editableText);
            vm2 vm2VarM11068a = vm2.m11068a();
            if (editableText == null) {
                length = 0;
            } else {
                vm2VarM11068a.getClass();
                length = editableText.length();
            }
            vm2VarM11068a.m11074g(0, length, 0, editableText);
            if (selectionStart < 0) {
                if (selectionEnd >= 0) {
                    Selection.setSelection(editableText, selectionEnd);
                }
            } else if (selectionEnd >= 0) {
                Selection.setSelection(editableText, selectionStart, selectionEnd);
            } else {
                Selection.setSelection(editableText, selectionStart);
            }
        }
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) throws Throwable {
        AbstractC0591px abstractC0591px = this.f24089i;
        if (!abstractC0591px.isInEditMode() && this.f24091k && vm2.m11069d() && i2 <= i3 && (charSequence instanceof Spannable)) {
            int iM11071c = vm2.m11068a().m11071c();
            if (iM11071c != 0) {
                if (iM11071c == 1) {
                    vm2.m11068a().m11074g(i, i3 + i, 0, (Spannable) charSequence);
                    return;
                } else if (iM11071c != 3) {
                    return;
                }
            }
            vm2 vm2VarM11068a = vm2.m11068a();
            mn2 mn2Var = this.f24090j;
            if (mn2Var == null) {
                mn2Var = new mn2(abstractC0591px);
                this.f24090j = mn2Var;
            }
            vm2VarM11068a.m11075h(mn2Var);
        }
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
