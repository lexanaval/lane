package p000;

import android.view.autofill.AutofillId;

/* JADX INFO: renamed from: nh */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0501nh implements gg0 {

    /* JADX INFO: renamed from: a */
    public final ViewTreeObserverOnGlobalLayoutListenerC0429lj f23810a;

    /* JADX INFO: renamed from: b */
    public final kg0 f23811b;

    /* JADX INFO: renamed from: c */
    public final AutofillId f23812c;

    public C0501nh(ViewTreeObserverOnGlobalLayoutListenerC0429lj viewTreeObserverOnGlobalLayoutListenerC0429lj, kg0 kg0Var) {
        this.f23810a = viewTreeObserverOnGlobalLayoutListenerC0429lj;
        this.f23811b = kg0Var;
        viewTreeObserverOnGlobalLayoutListenerC0429lj.setImportantForAutofill(1);
        AutofillId autofillId = viewTreeObserverOnGlobalLayoutListenerC0429lj.getAutofillId();
        if (autofillId == null) {
            throw ov6.m8177e("Required value was null.");
        }
        this.f23812c = autofillId;
    }
}
