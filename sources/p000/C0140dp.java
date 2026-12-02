package p000;

import android.content.SharedPreferences;
import android.os.Bundle;
import com.skiy.lane.MainActivity;
import java.util.LinkedHashMap;

/* JADX INFO: renamed from: dp */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0140dp {

    /* JADX INFO: renamed from: a */
    public final MainActivity f6471a;

    /* JADX INFO: renamed from: b */
    public final SharedPreferences f6472b;

    /* JADX INFO: renamed from: c */
    public final C0086c9 f6473c;

    public C0140dp(MainActivity mainActivity) {
        this.f6471a = mainActivity;
        this.f6472b = mainActivity.getSharedPreferences("lane_push", 0);
        final C0863x8 c0863x8 = new C0863x8((byte) 2);
        final fr2 fr2Var = new fr2((byte) 2);
        final ig1 ig1Var = mainActivity.f17809q;
        ig1Var.getClass();
        final String str = "activity_rq#" + mainActivity.f17808p.getAndIncrement();
        LinkedHashMap linkedHashMap = ig1Var.f14513c;
        qn4 qn4Var = mainActivity.f16181i;
        if (qn4Var.f29073h.compareTo(en4.f8026l) >= 0) {
            StringBuilder sb = new StringBuilder("LifecycleOwner ");
            sb.append(mainActivity);
            en4 en4Var = qn4Var.f29073h;
            sb.append(" is attempting to register while current state is ");
            sb.append(en4Var);
            sb.append(". LifecycleOwners must call register before they are STARTED.");
            throw new IllegalStateException(sb.toString().toString());
        }
        ig1Var.m5059d(str);
        C0050b9 c0050b9 = (C0050b9) linkedHashMap.get(str);
        c0050b9 = c0050b9 == null ? new C0050b9(qn4Var) : c0050b9;
        jn4 jn4Var = new jn4() { // from class: z8
            @Override // p000.jn4
            /* JADX INFO: renamed from: i */
            public final void mo1224i(mn4 mn4Var, dn4 dn4Var) {
                dn4 dn4Var2 = dn4.ON_START;
                ig1 ig1Var2 = ig1Var;
                String str2 = str;
                if (dn4Var2 != dn4Var) {
                    if (dn4.ON_STOP == dn4Var) {
                        ig1Var2.f14515e.remove(str2);
                        return;
                    } else {
                        if (dn4.ON_DESTROY == dn4Var) {
                            ig1Var2.m5060e(str2);
                            return;
                        }
                        return;
                    }
                }
                LinkedHashMap linkedHashMap2 = ig1Var2.f14515e;
                Bundle bundle = ig1Var2.f14517g;
                LinkedHashMap linkedHashMap3 = ig1Var2.f14516f;
                fr2 fr2Var2 = fr2Var;
                C0863x8 c0863x9 = c0863x8;
                linkedHashMap2.put(str2, new C0010a9(fr2Var2, c0863x9));
                if (linkedHashMap3.containsKey(str2)) {
                    Object obj = linkedHashMap3.get(str2);
                    linkedHashMap3.remove(str2);
                    fr2Var2.mo2117g(obj);
                }
                C0752u8 c0752u8 = (C0752u8) jo7.m5818y(bundle, str2, C0752u8.class);
                if (c0752u8 != null) {
                    bundle.remove(str2);
                    fr2Var2.mo2117g(c0863x9.m11980R(c0752u8.f35265j, c0752u8.f35264i));
                }
            }
        };
        c0050b9.f2287a.m8800a(jn4Var);
        c0050b9.f2288b.add(jn4Var);
        linkedHashMap.put(str, c0050b9);
        this.f6473c = new C0086c9(ig1Var, str, c0863x8, (byte) 0);
    }
}
