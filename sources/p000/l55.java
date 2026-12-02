package p000;

import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public interface l55 {
    /* JADX INFO: renamed from: p */
    static up4 m6537p(fl7 fl7Var) {
        js3 js3VarListIterator = fl7Var.listIterator(0);
        while (js3VarListIterator.hasNext()) {
            if (((s45) js3VarListIterator.next()).f31565b == null) {
                return AbstractC0021ak.m350s(new UnsupportedOperationException());
            }
        }
        return AbstractC0021ak.m351t(fl7Var);
    }

    /* JADX INFO: renamed from: b */
    default m55 mo6538b(q55 q55Var, o55 o55Var) {
        Object obj = q55.f28377c;
        m55 m55Var = q55Var.f28380b;
        if (m55Var != null) {
            return m55Var;
        }
        Bundle bundle = new Bundle();
        bundle.putBoolean("androidx.media3.session.CALLBACK_NOT_IMPLEMENTED", true);
        x58 x58Var = x58.f39774b;
        xb6 xb6Var = xb6.f40067b;
        x58 x58Var2 = x58.f39774b;
        x58Var2.getClass();
        xb6 xb6Var2 = xb6.f40067b;
        xb6Var2.getClass();
        m55 m55Var2 = new m55(true, x58Var2, xb6Var2, null, null, bundle);
        q55Var.f28380b = m55Var2;
        return m55Var2;
    }
}
