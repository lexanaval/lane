package p000;

import android.content.Context;
import android.content.MutableContextWrapper;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class kc3 extends MutableContextWrapper {

    /* JADX INFO: renamed from: a */
    public final Context f17593a;

    public kc3(kg1 kg1Var) {
        super(kg1Var);
        this.f17593a = kg1Var.getApplicationContext();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final Object getSystemService(String str) {
        str.getClass();
        return str.equals("credential") ? this.f17593a.getSystemService(str) : super.getSystemService(str);
    }
}
