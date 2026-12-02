package p000;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class hh1 implements p83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f12799i;

    public /* synthetic */ hh1(byte b) {
        this.f12799i = b;
    }

    @Override // p000.p83
    /* JADX INFO: renamed from: p */
    public final Object mo359p(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        byte b = this.f12799i;
        dc9 dc9Var = dc9.f5870a;
        switch (b) {
            case 0:
                is8 is8Var = (is8) obj;
                vr8 vr8Var = (vr8) obj2;
                w73 w73Var = (w73) obj3;
                k93 k93Var = (k93) obj4;
                int iIntValue = ((Integer) obj5).intValue();
                int i = (iIntValue & 6) == 0 ? ((iIntValue & 8) == 0 ? k93Var.m6070f(is8Var) : k93Var.m6074h(is8Var) ? 4 : 2) | iIntValue : iIntValue;
                if ((iIntValue & 48) == 0) {
                    i |= (iIntValue & 64) == 0 ? k93Var.m6070f(vr8Var) : k93Var.m6074h(vr8Var) ? 32 : 16;
                }
                if ((iIntValue & 384) == 0) {
                    i |= k93Var.m6074h(w73Var) ? 256 : 128;
                }
                if (!k93Var.m6053T(i & 1, (i & 1171) != 1170)) {
                    k93Var.m6056W();
                } else {
                    r22.m9141c(is8Var, vr8Var, w73Var, k93Var, i & 1022);
                }
                break;
            case 1:
                is8 is8Var2 = (is8) obj;
                vr8 vr8Var2 = (vr8) obj2;
                w73 w73Var2 = (w73) obj3;
                k93 k93Var2 = (k93) obj4;
                int iIntValue2 = ((Integer) obj5).intValue();
                int i2 = (iIntValue2 & 6) == 0 ? ((iIntValue2 & 8) == 0 ? k93Var2.m6070f(is8Var2) : k93Var2.m6074h(is8Var2) ? 4 : 2) | iIntValue2 : iIntValue2;
                if ((iIntValue2 & 48) == 0) {
                    i2 |= (iIntValue2 & 64) == 0 ? k93Var2.m6070f(vr8Var2) : k93Var2.m6074h(vr8Var2) ? 32 : 16;
                }
                if ((iIntValue2 & 384) == 0) {
                    i2 |= k93Var2.m6074h(w73Var2) ? 256 : 128;
                }
                if (!k93Var2.m6053T(i2 & 1, (i2 & 1171) != 1170)) {
                    k93Var2.m6056W();
                } else {
                    r22.m9141c(is8Var2, vr8Var2, w73Var2, k93Var2, i2 & 1022);
                }
                break;
            default:
                boolean zBooleanValue = ((Boolean) obj3).booleanValue();
                long j = ((dx8) obj5).f6870a;
                String string = ((CharSequence) obj4).subSequence(dx8.m2614g(j), dx8.m2613f(j)).toString();
                Intent intentPutExtra = new Intent().setAction("android.intent.action.PROCESS_TEXT").setType("text/plain").putExtra("android.intent.extra.PROCESS_TEXT_READONLY", zBooleanValue);
                ActivityInfo activityInfo = ((ResolveInfo) obj2).activityInfo;
                Intent className = intentPutExtra.setClassName(activityInfo.packageName, activityInfo.name);
                className.putExtra("android.intent.extra.PROCESS_TEXT", string);
                ((Context) obj).startActivity(className);
                break;
        }
        return dc9Var;
    }
}
