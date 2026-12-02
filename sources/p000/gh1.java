package p000;

import java.io.IOException;
import java.net.URISyntaxException;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class gh1 implements s83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f11101i;

    public /* synthetic */ gh1(byte b) {
        this.f11101i = b;
    }

    @Override // p000.s83
    /* JADX INFO: renamed from: f */
    public final Object mo1164f(Object obj, Object obj2, Boolean bool, Object obj3, Object obj4, Object obj5, k93 k93Var, Integer num) throws URISyntaxException, ri0, IOException {
        int i;
        int i2;
        int i3;
        switch (this.f11101i) {
            case 0:
                ob5 ob5Var = (ob5) obj;
                String str = (String) obj2;
                boolean zBooleanValue = bool.booleanValue();
                in1 in1Var = (in1) obj3;
                n83 n83Var = (n83) obj4;
                w73 w73Var = (w73) obj5;
                int iIntValue = num.intValue();
                if ((iIntValue & 6) == 0) {
                    i = iIntValue | (k93Var.m6070f(ob5Var) ? 4 : 2);
                } else {
                    i = iIntValue;
                }
                if ((iIntValue & 48) == 0) {
                    i |= k93Var.m6070f(str) ? 32 : 16;
                }
                if ((iIntValue & 384) == 0) {
                    i |= k93Var.m6072g(zBooleanValue) ? 256 : 128;
                }
                if ((iIntValue & 3072) == 0) {
                    i |= k93Var.m6070f(in1Var) ? 2048 : 1024;
                }
                if ((iIntValue & 24576) == 0) {
                    i |= k93Var.m6074h(n83Var) ? 16384 : 8192;
                }
                if ((iIntValue & 196608) == 0) {
                    i |= k93Var.m6074h(w73Var) ? 131072 : 65536;
                }
                if (k93Var.m6053T(i & 1, (i & 599187) != 599186)) {
                    mn1.m7248c(str, zBooleanValue, in1Var, ob5Var, n83Var, w73Var, k93Var, ((i >> 3) & 1022) | ((i << 9) & 7168) | (i & 57344) | (i & 458752));
                } else {
                    k93Var.m6056W();
                }
                break;
            case 1:
                ob5 ob5Var2 = (ob5) obj;
                boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
                boolean zBooleanValue3 = bool.booleanValue();
                boolean zBooleanValue4 = ((Boolean) obj3).booleanValue();
                float fFloatValue = ((Float) obj4).floatValue();
                w73 w73Var2 = (w73) obj5;
                int iIntValue2 = num.intValue();
                ob5Var2.getClass();
                w73Var2.getClass();
                if ((iIntValue2 & 6) == 0) {
                    i2 = iIntValue2 | (k93Var.m6070f(ob5Var2) ? 4 : 2);
                } else {
                    i2 = iIntValue2;
                }
                if ((iIntValue2 & 48) == 0) {
                    i2 |= k93Var.m6072g(zBooleanValue2) ? 32 : 16;
                }
                if ((iIntValue2 & 384) == 0) {
                    i2 |= k93Var.m6072g(zBooleanValue3) ? 256 : 128;
                }
                if ((iIntValue2 & 3072) == 0) {
                    i2 |= k93Var.m6072g(zBooleanValue4) ? 2048 : 1024;
                }
                if ((iIntValue2 & 24576) == 0) {
                    i2 |= k93Var.m6064c(fFloatValue) ? 16384 : 8192;
                }
                if ((iIntValue2 & 196608) == 0) {
                    i2 |= k93Var.m6074h(w73Var2) ? 131072 : 65536;
                }
                if (k93Var.m6053T(i2 & 1, (i2 & 599187) != 599186)) {
                    qw6.m8995a(ob5Var2, zBooleanValue2, zBooleanValue3, zBooleanValue4, fFloatValue, w73Var2, k93Var, i2 & 524286);
                } else {
                    k93Var.m6056W();
                }
                break;
            default:
                ob5 ob5Var3 = (ob5) obj;
                boolean zBooleanValue5 = ((Boolean) obj2).booleanValue();
                boolean zBooleanValue6 = bool.booleanValue();
                boolean zBooleanValue7 = ((Boolean) obj3).booleanValue();
                float fFloatValue2 = ((Float) obj4).floatValue();
                w73 w73Var3 = (w73) obj5;
                int iIntValue3 = num.intValue();
                ob5Var3.getClass();
                w73Var3.getClass();
                if ((iIntValue3 & 6) == 0) {
                    i3 = iIntValue3 | (k93Var.m6070f(ob5Var3) ? 4 : 2);
                } else {
                    i3 = iIntValue3;
                }
                if ((iIntValue3 & 48) == 0) {
                    i3 |= k93Var.m6072g(zBooleanValue5) ? 32 : 16;
                }
                if ((iIntValue3 & 384) == 0) {
                    i3 |= k93Var.m6072g(zBooleanValue6) ? 256 : 128;
                }
                if ((iIntValue3 & 3072) == 0) {
                    i3 |= k93Var.m6072g(zBooleanValue7) ? 2048 : 1024;
                }
                if ((iIntValue3 & 24576) == 0) {
                    i3 |= k93Var.m6064c(fFloatValue2) ? 16384 : 8192;
                }
                if ((iIntValue3 & 196608) == 0) {
                    i3 |= k93Var.m6074h(w73Var3) ? 131072 : 65536;
                }
                if (k93Var.m6053T(i3 & 1, (i3 & 599187) != 599186)) {
                    qw6.m8995a(ob5Var3, zBooleanValue5, zBooleanValue6, zBooleanValue7, fFloatValue2, w73Var3, k93Var, i3 & 524286);
                } else {
                    k93Var.m6056W();
                }
                break;
        }
        return dc9.f5870a;
    }
}
