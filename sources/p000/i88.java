package p000;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class i88 {

    /* JADX INFO: renamed from: a */
    public final yk6 f14071a;

    /* JADX INFO: renamed from: b */
    public final C0036aw f14072b;

    /* JADX INFO: renamed from: c */
    public final Context f14073c;

    /* JADX INFO: renamed from: d */
    public final String f14074d;

    /* JADX INFO: renamed from: e */
    public final rp8 f14075e;

    /* JADX INFO: renamed from: f */
    public final Set f14076f;

    public i88(Context context, String str, Set set, yk6 yk6Var, C0036aw c0036aw) {
        set.getClass();
        my6 my6Var = new my6((Object) context, (Object) str, (byte) 18);
        this.f14071a = yk6Var;
        this.f14072b = c0036aw;
        this.f14073c = context;
        this.f14074d = str;
        this.f14075e = new rp8(my6Var);
        this.f14076f = set == k88.f17427a ? null : xb1.m12044X0(set);
    }

    /* JADX WARN: Code duplicated, block: B:36:0x008e  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: a */
    public final Object m4915a(Object obj, pn1 pn1Var) throws Throwable {
        h88 h88Var;
        if (pn1Var instanceof h88) {
            h88Var = (h88) pn1Var;
            int i = h88Var.f12380n;
            if ((i & Integer.MIN_VALUE) != 0) {
                h88Var.f12380n = i - Integer.MIN_VALUE;
            } else {
                h88Var = new h88(this, pn1Var);
            }
        } else {
            h88Var = new h88(this, pn1Var);
        }
        Object objMo5o = h88Var.f12378l;
        int i2 = h88Var.f12380n;
        boolean z = true;
        if (i2 == 0) {
            yy4.m12769w(objMo5o);
            h88Var.f12380n = 1;
            objMo5o = this.f14071a.mo5o(obj, h88Var);
            ap1 ap1Var = ap1.f1423i;
            if (objMo5o == ap1Var) {
                return ap1Var;
            }
        } else {
            if (i2 != 1) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            yy4.m12769w(objMo5o);
        }
        if (!((Boolean) objMo5o).booleanValue()) {
            return Boolean.FALSE;
        }
        rp8 rp8Var = this.f14075e;
        Set set = this.f14076f;
        if (set == null) {
            Map<String, ?> all = ((SharedPreferences) rp8Var.getValue()).getAll();
            all.getClass();
            if (all.isEmpty()) {
                z = false;
            }
        } else {
            Set set2 = set;
            SharedPreferences sharedPreferences = (SharedPreferences) rp8Var.getValue();
            if ((set2 instanceof Collection) && set2.isEmpty()) {
                z = false;
            } else {
                Iterator it = set2.iterator();
                while (it.hasNext()) {
                    if (sharedPreferences.contains((String) it.next())) {
                    }
                }
                z = false;
            }
        }
        return Boolean.valueOf(z);
    }
}
