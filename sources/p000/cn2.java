package p000;

import android.os.Handler;
import android.text.InputFilter;
import android.text.Selection;
import android.text.Spannable;
import android.widget.TextView;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class cn2 extends sm2 implements Runnable {

    /* JADX INFO: renamed from: i */
    public final WeakReference f4668i;

    /* JADX INFO: renamed from: j */
    public final WeakReference f4669j;

    public cn2(C0297hy c0297hy, dn2 dn2Var) {
        this.f4668i = new WeakReference(c0297hy);
        this.f4669j = new WeakReference(dn2Var);
    }

    @Override // p000.sm2
    /* JADX INFO: renamed from: b */
    public final void mo1821b() {
        Handler handler;
        TextView textView = (TextView) this.f4668i.get();
        if (textView == null || (handler = textView.getHandler()) == null) {
            return;
        }
        handler.post(this);
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        InputFilter[] filters;
        int length;
        TextView textView = (TextView) this.f4668i.get();
        InputFilter inputFilter = (InputFilter) this.f4669j.get();
        if (inputFilter == null || textView == null || (filters = textView.getFilters()) == null) {
            return;
        }
        for (InputFilter inputFilter2 : filters) {
            if (inputFilter2 == inputFilter) {
                if (textView.isAttachedToWindow()) {
                    CharSequence text = textView.getText();
                    vm2 vm2VarM11068a = vm2.m11068a();
                    if (text == null) {
                        length = 0;
                    } else {
                        vm2VarM11068a.getClass();
                        length = text.length();
                    }
                    CharSequence charSequenceM11074g = vm2VarM11068a.m11074g(0, length, 0, text);
                    if (text != charSequenceM11074g) {
                        int selectionStart = Selection.getSelectionStart(charSequenceM11074g);
                        int selectionEnd = Selection.getSelectionEnd(charSequenceM11074g);
                        textView.setText(charSequenceM11074g);
                        if (charSequenceM11074g instanceof Spannable) {
                            Spannable spannable = (Spannable) charSequenceM11074g;
                            if (selectionStart < 0) {
                                if (selectionEnd >= 0) {
                                    Selection.setSelection(spannable, selectionEnd);
                                    return;
                                }
                                return;
                            } else if (selectionEnd >= 0) {
                                Selection.setSelection(spannable, selectionStart, selectionEnd);
                                return;
                            } else {
                                Selection.setSelection(spannable, selectionStart);
                                return;
                            }
                        }
                        return;
                    }
                    return;
                }
                return;
            }
        }
    }
}
