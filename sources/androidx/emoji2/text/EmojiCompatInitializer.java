package androidx.emoji2.text;

import android.content.Context;
import androidx.lifecycle.ProcessLifecycleInitializer;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import p000.C0356jl;
import p000.mn4;
import p000.my3;
import p000.oa1;
import p000.qn4;
import p000.vm2;
import p000.w03;
import p000.wm2;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public class EmojiCompatInitializer implements my3 {
    @Override // p000.my3
    /* JADX INFO: renamed from: a */
    public final List mo499a() {
        return Collections.singletonList(ProcessLifecycleInitializer.class);
    }

    @Override // p000.my3
    /* JADX INFO: renamed from: b */
    public final Object mo500b(Context context) {
        Object objM7920s;
        w03 w03Var = new w03(new C0356jl(context, (byte) 1));
        w03Var.f37895b = true;
        if (vm2.f37268k == null) {
            synchronized (vm2.f37267j) {
                if (vm2.f37268k == null) {
                    vm2.f37268k = new vm2(w03Var);
                }
            }
        }
        oa1 oa1VarM7881A = oa1.m7881A(context);
        oa1VarM7881A.getClass();
        synchronized (oa1.f25074n) {
            objM7920s = ((HashMap) oa1VarM7881A.f25076j).get(ProcessLifecycleInitializer.class);
            if (objM7920s == null) {
                objM7920s = oa1VarM7881A.m7920s(ProcessLifecycleInitializer.class, new HashSet());
            }
        }
        qn4 qn4VarMo1185g = ((mn4) objM7920s).mo1185g();
        qn4VarMo1185g.m8800a(new wm2(this, qn4VarMo1185g));
        return Boolean.TRUE;
    }
}
