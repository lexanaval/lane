package p000;

import android.text.Editable;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class zm2 extends Editable.Factory {

    /* JADX INFO: renamed from: a */
    public static final Object f43584a = new Object();

    /* JADX INFO: renamed from: b */
    public static volatile zm2 f43585b;

    /* JADX INFO: renamed from: c */
    public static Class f43586c;

    @Override // android.text.Editable.Factory
    public final Editable newEditable(CharSequence charSequence) {
        Class cls = f43586c;
        return cls != null ? new if8(cls, charSequence) : super.newEditable(charSequence);
    }
}
